# Bounce Tales (J2ME) — análisis técnico y plan de port a LibGDX

Documento de ingeniería inversa sobre el JAR descompilado (`bounce_tales_es.jar`, paquete `defpackage`).
Todo lo que aparece marcado como **verificado** se comprobó ejecutando los scripts de `tools/` contra los
recursos reales; lo marcado como **hipótesis** sigue pendiente de confirmar.

---

## 0. Inventario rápido

| Elemento | Dónde |
|---|---|
| Punto de entrada MIDlet | `sources/defpackage/RMIDlet.java` |
| Motor: bucle, entrada, render, audio, RMS, gestor de recursos | `p.java` |
| Mundo: estados, carga de nivel, partículas, progreso | `n.java` |
| Entidad base: transform 16.16, árbol, z-sort, colisión | `k.java` |
| Bola / física / colisiones | `c.java` |
| Matriz 2D 16.16 | `d.java` |
| VM de triggers (bytecode) | `g.java` |
| Polígonos con triángulos | `q.java` |
| Tubería/salida | `l.java` |
| Decorados, rampas, palancas, coleccionables, enemigos | `s.java`, `i.java`, `e.java`, `a.java`, `m.java` |
| Fuentes/UI | `h.java`, `f.java`, `b.java`, `r.java` (idiomas) |
| Índice de recursos | `resources/a` (1806 B) |
| Blob de chunks | `resources/b` (8759 B) |
| PNGs | `resources/*.png` (46) |
| Niveles empaquetados | `resources/bf` … `resources/bu` |
| Herramientas | `tools/bounce_levels.py`, `tools/export_sprites.py`, … |

---

## 1. Arranque y flujo del juego

### 1.1 `RMIDlet`

```java
protected void startApp() {
    if (p.f271a != null) p.h(3);      // reanudar
    else { p.f271a = this; p.h(1); }  // primera vez
}
protected void pauseApp() { p.h(2); notifyPaused(); }
protected void destroyApp(boolean z) { p.a(); }
```

El MIDlet no hace nada por sí mismo: delega el ciclo de vida en `p.h(int)`.
`p.f271a` guarda la instancia del MIDlet porque `p` la necesita para `getResourceAsStream`
y `Display.getDisplay(...)`.

### 1.2 `p.h(int)` (línea 1406)

| Argumento | Significado | Efecto |
|---|---|---|
| 1 | arrancar | `a = new p(); new Thread(a).start();` |
| 2 / 4 | pausar | guarda estado de música (`f235e=true`, `f236f=true`), silencia y deja el hilo esperando en `f231b.wait()` |
| 3 / 5 | reanudar | `f235e=false; f231b.notifyAll()` |

El juego es **un solo hilo propio** (`p.run`), no usa `GameCanvas` de forma bloqueante.

### 1.3 Hilo principal `p.run()` (línea 1435)

Orden real de arranque:

1. `f233a = new int[20]` — **cola de eventos** de entrada (20 huecos), `e` = número de eventos.
2. `f234b = new int[40]` / `f272f = new int[20]` — colas de peticiones de recursos y de "teclas pendientes".
3. `Display.getDisplay(f271a).setCurrent(this)` + `setFullScreenMode(true)`.
4. `j()` — detecta tamaño de pantalla; si cambia, reenvía evento `i(2)` (resize).
5. `f255a = new j[]{a}` — un único *loader* (`p` implementa la interfaz `j`).
6. `f232a = new n()` — crea el mundo/estado.
7. `i(1)` — encola "empezar".
8. `h()` — precarga bloqueante de recursos (índice `a`, fuentes, etc.).
9. Bucle infinito:
   - `f238a = currentTimeMillis()`
   - volcar la cola de eventos en `f232a.m38c(evento)` (`n.m38c`)
   - `if (m70d())` → `i()`: **streaming** de recursos pendientes (carga incremental, con `System.gc()` entre pasos) y luego `h()`
   - `k()` → **update** del mundo
   - `j(1)` / `j(2)` → **render**
10. Salir del bucle ⇒ `p.a()` (flush RMS y `destroyApp`/`notifyDestroyed`).

La lógica de **tiempo** está en `p.k()` (línea 1610):

```java
f241a = (now - f240b) / f242i;     // f242i = nº de subpasos (1 por defecto)
if (f241a > f239h) f241a = f239h;  // clamp (500 ms)
```

`p.f241a` es el **delta en ms** que consume toda la simulación (`c.java` lo usa como `dt/1000`).
Con `f242i > 1` el update se repite N veces con delta/N (sub-stepping fijo opcional).

### 1.4 Estados del mundo (`n.j`)

| `j` | Estado | Qué dibuja |
|---|---|---|
| 2 | splash/logo | relleno de color + un sprite centrado durante `f192q[·]` ms |
| 3 | menú / selección de nivel | fondo con scroll y sprites de UI |
| 4 | partida | mundo, fondo con parallax (`f137j`…`f143p`), HUD y partículas |

Transiciones: `j=2` al entrar a un nivel (`n.b(req,..)` con `req==1`), `j=3` al volver al menú
(`m38c`), `j=4` cuando termina de cargar (`case 6/15` del loader, línea 1739-1756).

### 1.5 Carga de recursos

- **Síncrona**: `p.m57e()` lee `resources/a` completo (índice + objetos + precarga) al arrancar.
- **Asíncrona / incremental**: `n.b(int peticion, int estado)` devuelve el siguiente estado
  (`0` = terminado). `p.i()` la llama una vez por frame mientras `m70d()` sea cierto.
  Cada paso del loader descarga una petición `p.e(id)` y avanza un contador.
- **Caché**: `p.f256a[id]` (objeto cargado), `p.f257a[id]` (marcado como usado).
- **Liberación**: `p.f(id)` marca para descarga; `p.mo61a` libera imágenes/texturas asociadas.

Esto explica los "tirones": el juego inserta `System.gc()` entre pasos.

### 1.6 Render

`k.a(k raiz, Graphics, DirectGraphics)` (línea 630):

1. Calcula la matriz de **cámara** `f104j` a partir de `k.f101f` (posición suavizada) y de `k.f103g`.
2. Recorre el **árbol de entidades** (hijo → hermano) acumulando transformaciones.
3. **Culling** por rectángulo contra la pantalla (`k.b(x0,y0,x1,y1,...)`); si `m & 128` (bit *skipBranch*)
   no desciende.
4. Guarda los visibles en `f108a` y los **ordena por `f92b`** (= `depth = (m & 31) - 16`) con un
   insertion/quick-sort propio.
5. Dibuja en orden con `entidad.a(g, dg, matrizCamara)`.

Las entidades con sprite delegan en `p.a(x, y, spriteId)` (ver §3).

### 1.7 Cámara (`k.b(boolean)`, línea 584)

Muelle amortiguado con subpaso fijo de **15 ms**:

```
objetivo = posicionBola + offset(-pantallaAlto/5) + velocidadBola*128
if (|Δ| < 5 px) Δ = 0                 // 327680 en 16.16
while (acumulado >= 15 ms):
    camara += vel*15
    vel    += (15*p * Δ) >> 14        // p = 90  (rigidez)
    vel    -= (15*q * vel) >> 14      // q = 140 (amortiguación)
```

Ese `offset` vertical (`-alto/5`) es lo que hace que la bola quede en el tercio inferior de la pantalla.

---

## 2. Formato binario

### 2.1 Índice `resources/a` (verificado, exacto 1806 B)

```
u16  nFicheros
nFicheros x { readUTF nombre, s32 offset, s32 longitud }   // offset = -1 => fichero completo
u16  nObjetos
nObjetos  x { u8 tipoLoader, u8 nRefs, s16 chunk, nRefs x s16 chunkImagen }
u16  nPares
nPares    x { s16 idLoader, s16 chunk }
```

- 110 ficheros, 55 objetos, 1 par de precarga.
- `tipoLoader` observados: **2** = banco de sprites (28 objetos), **3** = audio/MIDI (8),
  **5** = datos/UI (3, apuntan a `be`), **8** = nivel (16: los 15 niveles + `bu`).
- `offset >= 0` ⇒ el "fichero" es un trozo de `b` (chunk). `offset = -1` ⇒ fichero suelto (`*.png`, `*.mid`).

Objetos relevantes:

| Objeto | Chunk | Contenido |
|---|---|---|
| 0 | `b` | banco de sprites de la bola (`c.png`, sprites 53/54) |
| 1..38 | `b` | bancos de sprites (46 PNG en total) |
| **39..53** | **`bf`…`bt`** | **los 15 niveles jugables** |
| 54 | `bu` | banco de 18 polígonos de la tubería/salida (lo usa `l.java`) |
| par de precarga (loader 6) | `bv` | lista de sprites a precargar (26 B) |

**Orden real de los niveles** (`n.v`, línea 2554):

```
v = { 39,40,41,42,51,43,44,45,46,52,47,48,49,50,53, 54 }
     bf bg bh bi br bj bk bl bm bs bn bo bp bq bt | bu
```

Es decir, el nivel 5 que juega el usuario (`v[4]`) es `br`, no `bj`. **No asumas orden alfabético.**

### 2.2 Contenedor de nivel (verificado en los 16 ficheros)

```
0..7    cabecera del recurso (no usada por el juego)
s16 @8  nº de objetos declarados      // k.m25a(bArr, 8) -> new k[n]
s16 @12 nº de triggers
u8  @14 primer tag
```

Cada registro:

```
[u8 tag][u16 longitud BE][payload de `longitud` bytes]
```

Termina cuando `tag == 0x7F`. `longitud` incluye **solo** el payload (sin tag ni longitud).

### 2.3 Tags → clases (verificado en `n.g()`, línea 2116)

| tag | clase | significado |
|---|---|---|
| 4 | `q` | polígono con triángulos y color |
| 5, 7, 0…3, 16+ | `k` | objeto base (transform + flags), sin comportamiento |
| 6 | `g` | trigger + bytecode |
| 8 | `c(true)` | **bola del jugador** (una sola; `f201a`) |
| 9 | `s` | lista de sprites decorativos |
| 10 | `i` | rampa / viga |
| 11 | `l` | tubería / salida |
| 12 | `e` | plataforma de rebote / ventilador |
| 13 | `a` | coleccionable |
| 14 | `c(false)` | bola decorativa (rueda, rodamiento) |
| 15 | `m` | enemigo |

### 2.4 Registro base `k.a(byte[], int)` (línea 401)

```
s16 enlacePadre      // índice en el array del nivel, -1 = ninguno
s16 enlaceHijo
u8  flags
    (flags & 7) == 7 : 6 x s32  -> matriz 16.16 completa (a,b,c,d,e,f)
    si no:
        (flags & 1) : s16 x, s16 y            // se hace <<16
        (flags & 2) : s32 rotación (16.16 rad)
        (flags & 4) : s32 escalaX, s32 escalaY
s32 m
    depth      = (m & 31) - 16     // orden de dibujo
    bit 32     = sólido (colisiona)
    bit 128    = no descender por la rama del árbol
    bit 256    = varios (usado por la bola y rampas)
```

En `n.g()` (línea 2232) `k.a(k[])` reconstruye el árbol padre/hijo y calcula matrices absolutas.

### 2.5 Payloads por entidad

**`q` polígono** (verificado con autocomprobación de bytes):

```
u16 (nv - 1)
u16 nTriangulos*3
u8[4] color ARGB
u8  bitsPorDelta
s16 baseX + (nv-1) deltas empaquetados (little-endian bit stream, signo)
s16 baseY + (nv-1) deltas empaquetados
u8  bitsPorIndice + nTriangulos indices empaquetados
s16 idTrigger
```
El último vértice se cierra con el primero; las coordenadas son 16.16.

**`g` trigger / script**:

```
s16 minX, s16 maxY, s16 maxX, s16 minY   // caja (¡maxY antes que maxX!)
u8  estado inicial
u8  modoA
u8  modoB
s16 idObjetoFiltro
u8  nProgramas
nProgramas x { u8 longitud, bytes }      // bytecode, opcodes 0..32 (g.java)
```

**`s` decorado**:

```
u8 nSprites
si nSprites > 0:
    u8 bits
    s16 baseX, s16 baseY
    nSprites x deltas X (bitpacked, base = baseX)
    nSprites x deltas Y
    nSprites x u16 spriteId (bitpacked a 16 bits)
```

**`i` rampa** (16 B): `s16 x0, x1, x2, y` + `s8 p0..p3` + `u8` (sin usar) + `u8[3]` color.

**`l` tubería**: `s16 objetoDestino`, `s8 potencia`.
**`e` pad**: `u16 sprite`, `s8 fuerza`.
**`m` enemigo**: `s16 x0, y0, x1, y1` (recorrido) + `u8 tipo`.
**`a` (13), `c` (8/14)**: solo registro base.

### 2.6 Punto fijo y bitpacking

- Posiciones/velocidades internas: **16.16** (`<<16`), matrices 16.16.
- `k.a(int[] out, n, base, datos, off, bits)` lee deltas en *bit stream* LSB-first, con signo
  en complemento a dos de `bits` bits, y suma `base` ⇒ resultado `(delta+base) << 16`.
- `k.a(short[] ...)` idéntico pero sin desplazamiento (para índices y sprites).

### 2.7 Verificación empírica

Los 16 ficheros parsean con **0 errores y 0 bytes sobrantes**; la suma de bytes consumidos por
registro coincide exactamente con la longitud declarada. Ese es el criterio de aceptación del parser:

```text
consumidos == longitud declarada        (por registro)
posición final == tamaño del fichero    (por nivel)
```

### 2.8 Conversor a JSON

```bash
python tools/bounce_levels.py index                # índice completo
python tools/bounce_levels.py dump bf              # resumen legible del nivel
python tools/bounce_levels.py json bf out/levels   # out/levels/bf.json
```

El JSON tiene esta forma:

```json
{
  "source": "bf",
  "header": { "object_count": 101, "trigger_count": 6, "raw_0_8": [...] },
  "objects": [
    { "index": 0, "tag": 4, "class": "q", "kind": "polygon",
      "link_parent": -1, "link_child": -1,
      "transform": { "flags": 1, "x": 0, "y": 0 },
      "flags_m": 288, "depth": 0, "solid": true, "skip_branch": false,
      "polygon": { "vertices": [[x,y],...], "triangles": [[a,b,c],...],
                   "color_argb": [...], "vertex_bits": 6, "trigger_id": -1 } }
  ],
  "errors": [], "trailing_bytes": 0
}
```

`errors` vacío + `trailing_bytes: 0` ⇒ conversión válida.

---

## 3. Sprites, PNG y animaciones

### 3.1 Banco de sprites (loader tipo 2) — `p.mo60a`, línea 961

```
u8  imageCount              // nº de PNG del objeto
s16 firstImageId            // id global de la primera imagen
s16 prefabCount             // sprites compuestos
s16 prefabDataSize          // bytes del bloque de prefabs
s16 descriptorCount         // descriptores de 7 bytes
prefabCount   x { s16 spriteId, s16 offsetEnPrefabs }     // offset += 4 al cargar
prefabDataSize bytes
descriptorCount x { s16 spriteId, 7 bytes }
```

El runtime construye un blob en memoria:

```
[s16 firstImageId][s16 firstImageId + imageCount][prefabData...]
```

de ahí el `+4` que se suma a todos los offsets. El par `[primerId, ultimoId]` sirve para
liberar después las imágenes y descriptores de ese banco (`p.mo61a`, línea 1058).

### 3.2 Descriptor de sprite (7 bytes)

```
u8 w, u8 h
s8 offX, s8 offY        // pivote: se dibuja en (x - offX, y - offY)
u8 srcX, u8 srcY        // esquina en el PNG
u8 imageIndex           // id de imagen GLOBAL
```

Los ids de sprite de **0 a 325** caben en la tabla fija `f264a` (326 × 7 = 2282 bytes).
Por eso `spriteId >= 326` significa "prefab".

**Ejemplo verificado** (objeto 0 → `c.png`):

| id | tamaño | origen | src | png |
|---|---|---|---|---|
| 54 | 36×34 | (18,17) | (0,0) | `c.png` |
| 53 | 33×33 | (16,16) | (36,0) | `c.png` |

### 3.3 Imagen global → PNG

`p.a(DIS, nombre, len, tipo, chunk, indice)` (línea 1025):

```java
int idImagen = firstImageId(banco) + indiceEnRefs;
f263a[idImagen] = Image.createImage("/" + nombre);   // p.ej. "/c" -> c.png
```

El objeto declara en `refs[]` los ficheros de imagen **en orden**; el índice dentro del array es el
offset respecto a `firstImageId`. En total hay **46 imágenes** (0..45) y 46 PNG, todos mapeados
(`out/sprites.json → images`).

### 3.4 Prefabs (sprites ≥ 326) — `p.a(x,y,id)`, línea 1165

Primer byte = `flags`:

| `flags & 3` | tipo | layout |
|---|---|---|
| 0 | **simple** | 6 valores `(w,h,offX,offY,srcX,srcY)` + `u16 imageIndex` |
| 1 | **compuesto** | 4 valores `(w,h,offX,offY)` + `u16 n` + `n × (dx,dy,spriteId)` |
| 2 / 3 | **animación** | `u8 0`, `u8 n`, `n × u16 spriteId` |

`flags & 4` ⇒ los valores son `s16` en vez de `s8` (`wide = 2`).

El compuesto dibuja cada hijo recursivamente en `(x + dx, y + dy)`; un hijo puede ser a su vez otro
prefab (resolución recursiva, límite natural por anidamiento del fichero).

Ejemplo real (prefab 448, `ball` compuesta de 3 capas):

```json
{ "type": "compound", "wide": 2,
  "box": { "w": 27, "h": 21, "ox": 13, "oy": 14 },
  "parts": [ { "dx": 0, "dy": 0, "sprite": 349 },
             { "dx": 0, "dy": 0, "sprite": 379 },
             { "dx": 0, "dy": -3, "sprite": 346 } ] }
```

### 3.5 Animación — dos mecanismos distintos

1. **Frames consecutivos de descriptores.**
   El bloque de descriptores define ids **consecutivos** que son los fotogramas de una misma animación:
   p. ej. el banco del objeto 21 define 56..60 y el objeto 8 define 113..114, 116..126 y 130..143.
   La entidad simplemente **suma 1 al id** por frame. El juego usa este patrón para la bola
   (`f9a[31 - grados/11.25]`: 32 frames de rotación) y para las caras.

2. **Prefabs de tipo animación (kind 2)** + `p.b(x, y, id, frame)`:

```java
// p.c(id, frame) lee el u16 en offset+3+frame*2  -> id del frame
p.b(width, height, 447, 0);                       // dibuja el frame 0
```

Ejemplos verificados: `447 → [448,449,450,451]`, `442 → [443,444]`,
`462 → [463,464]`, `465 → [466]`. El medidor de potencia de la bola usa exactamente esto
(`c.java` línea 1013-1025: `i31 = 462`, frames según carga; `i31 = 447` al cargar al máximo).

### 3.6 Qué dibuja cada entidad

| Entidad | Fuente del sprite |
|---|---|
| bola (`c`, tipo 0) | dibujo **procedimental** (`fillArc`, degradados, radios) + caras: `p.a(w,h,17)`, `p.a(w,h,28)`, sombra `20`, cuerpo `12` + frame de giro |
| bola tipo 1 | 32 frames de rotación (`f9a`, ids consecutivos) |
| bola tipo 2 | 6 gajos de color + `p.a(w,h,5)` |
| `s` decorado | lista de ids del payload |
| `e` pad | `u16 sprite` del payload |
| `a` coleccionable | ids de `n.f150e`… (tablas de `n`) |
| `m` enemigo | ids según `kind` |

### 3.7 Exportador de sprites

```bash
python tools/export_sprites.py            # out/sprites.json
```

Salida: 46 imágenes, 326 descriptores, 214 prefabs (simple/compound/animation), 46 animaciones
por frames consecutivos y 32 prefabs de animación. 21 prefabs tienen 2–16 bytes finales que el
código de dibujo no lee y quedan documentados en `trailing` (ver §6).

---

## 4. Estructura propuesta del port (LibGDX / Java)

### 4.1 Árbol de proyecto

```
bounce-tales/
├─ settings.gradle / build.gradle / gradle.properties
├─ assets/
│  ├─ levels/            bf.json … bu.json      (salida de bounce_levels.py)
│  ├─ sprites/sprites.json                      (salida de export_sprites.py)
│  ├─ images/            c.png, d.png, … ap.png (46)
│  ├─ audio/             *.ogg (convertidos desde .mid)
│  └─ fonts/             fuente + .fnt
├─ core/src/main/java/com/bouncetales/
│  ├─ BounceTalesGame.java          // ApplicationAdapter, cambia de Screen
│  ├─ screens/
│  │   ├─ SplashScreen.java         // n.j == 2
│  │   ├─ MenuScreen.java           // n.j == 3  + selección de nivel
│  │   ├─ GameScreen.java           // n.j == 4  (update + render)
│  │   └─ HudRenderer.java
│  ├─ asset/
│  │   ├─ ResourceIndex.java        // resources/a
│  │   ├─ LevelLoader.java          // contenedor + tags -> entidades
│  │   ├─ SpriteBank.java           // loader tipo 2
│  │   ├─ SpriteDescriptor.java
│  │   ├─ Prefab.java               // Simple / Compound / Animation
│  │   ├─ Assets.java               // AssetManager + atlas
│  │   └─ AudioManager.java
│  ├─ world/
│  │   ├─ Level.java                // grafo de entidades + triggers
│  │   ├─ entity/ Entity.java, BallEntity, PolygonEntity, DecoEntity,
│  │   │          BeamEntity, TubeEntity, PadEntity, CollectibleEntity,
│  │   │          EnemyEntity, TriggerEntity
│  │   └─ script/ TriggerVM.java, Opcode.java
│  ├─ physics/
│  │   ├─ BallBody.java             // c.java
│  │   ├─ SegmentCollider.java      // c.c(...)  circulo-segmento
│  │   ├─ SegmentSolver.java        // c.a(...)  segmento-segmento
│  │   └─ CollisionWorld.java       // contacto más cercano (c.o)
│  ├─ render/
│  │   ├─ RenderTree.java           // k.a(raiz,...) + z-sort
│  │   ├─ CameraRig.java            // k.b(boolean) muelle
│  │   └─ SpriteDrawer.java         // p.a(x,y,id) + p.b(x,y,id,frame)
│  ├─ input/ InputRouter.java       // cola de 20 eventos -> acciones
│  ├─ save/ SaveManager.java        // RMS -> Preferences
│  └─ util/ Fixed.java, MathUtils2D.java
└─ lwjgl3/src/main/java/com/bouncetales/lwjgl3/Launcher.java
```

### 4.2 Mapeo desde el código original

| Original | Port |
|---|---|
| `RMIDlet` + `p.h()` | `BounceTalesGame` + `Lifecycle` (create/pause/resume/dispose) |
| `p.run` + `p.k()` | `GameScreen.render(delta)` con acumulador de paso fijo |
| `p.i()` + `n.b()` | `LevelLoader` con carga **síncrona** (AssetManager) — el streaming ya no hace falta |
| `p.f241a` | `delta` en segundos (clamp 0.5 s) |
| `n` (estados) | `GameScreen` / `MenuScreen` / `SplashScreen` |
| `n.g()` | `LevelLoader.load(json)` |
| `k` | `Entity` (matriz + enlaces + depth + flags) |
| `c` | `BallBody` + `CollisionWorld` |
| `q` | `PolygonEntity` (triángulos para render, segmentos para colisión) |
| `g` | `TriggerEntity` + `TriggerVM` |
| `d` | reemplazado por `Matrix3`/`Vector2` en coma flotante |
| `p.a(x,y,id)` | `SpriteDrawer.draw(...)` con `TextureRegion` |
| `p.f263a/f264a` | un `TextureAtlas` generado desde `sprites.json` |
| `r` (idiomas) | `I18NBundle` |
| RMS | `Preferences` |
| MIDI | OGG/MP3 (LibGDX no reproduce `.mid`) |

### 4.3 Pipeline de assets

```bash
python tools/bounce_levels.py json bf out/levels    # 16 niveles
python tools/export_sprites.py out/sprites.json     # atlas lógico
# opcional: empaquetar los 46 PNG en un .atlas con TexturePacker
```

Recomendación: **no** generar atlas con TexturePacker para la primera versión; cargar los 46 PNG
por separado usando `sprites.json` como tabla de regiones. Así se comparan píxeles uno a uno con el
original. El atlas llega cuando el render ya es fiel.

### 4.4 Fases de implementación

1. **F1 – Carga**: index + niveles + sprites; volcar un nivel a pantalla sin física.
2. **F2 – Render fiel**: árbol, z-sort, cámara con muelle, parallax de fondo. Comparar capturas.
3. **F3 – Bola**: gravedad, entrada, salto, colisión círculo-segmento y rebote (§5).
4. **F4 – Triggers**: VM de `g.java`, cajas de activación y efectos (puertas, plataformas, metas).
5. **F5 – Entidades**: pads, rampas, tuberías, coleccionables, enemigos.
6. **F6 – Meta-juego**: HUD, progreso/RMS, audio, menús, i18n.
7. **F7 – Pulido**: partículas (`o.java`), sacudidas, transiciones, 60 FPS estables.

### 4.5 Decisiones técnicas

- **Sistema de coordenadas**: el mundo del original tiene **Y hacia arriba** (la gravedad es
  `-400`); lo que está "hacia abajo" es la **pantalla**, porque `k.f103g.e = -43266` voltea la Y al
  proyectar. El port mantiene el mundo con Y arriba y convierte solo al dibujar
  (`screenY = -(wy - camY) * scale + H/2`), tal como hace `k.a(...)`. No inviertas el loader.
- **Coma flotante, no 16.16**: los valores son idénticos; usa `float` en píxeles y `delta` en
  segundos. Conserva la **secuencia de operaciones** de `c.java` (§5) porque el orden afecta al
  *feel*.
- **Sin Box2D**: la colisión es segmento-segmento y círculo-segmento sobre polígonos con
  triángulos; Box2D cambiaría el comportamiento. Implementa el solver original (son ~120 líneas).
- **Paso fijo**: reproduce `f242i = 1` con `delta` clampado a 0.5 s y, si hace falta estabilidad,
  acumulador a 240 Hz con interpolación de render.
- **Rendimiento**: dibuja con `SpriteBatch` en un solo lote, ordenado por `depth`, y agrupa por
  textura sólo si hace falta.

---

## 5. Física de la bola (`c.java`)

### 5.1 Estado

| Campo | Unidad | Significado |
|---|---|---|
| `c.c`, `c.f` | 16.16 px | posición (centro) |
| `b.c`, `b.f` | 16.16 px | posición del frame anterior |
| `f10a`, `f11b` | px/s | velocidad |
| `f13d`, `f14e` | impulso·masa | acumulador de fuerzas horizontales/verticales |
| `f15f`, `f16g` | impulso | patada instantánea (salto, pads) |
| `f4a[t]` | – | **masa/inercia** (1.0 / 1.4 / 0.5) |
| `j`, `k` | px/s | velocidad suavizada para el **balanceo visual** |
| `n` | rad | ángulo de giro acumulado |
| `q`, `f36r` | – | cos/sin del ángulo |
| `f36r`, `f35p` | rad/s | velocidad angular y temporizador de contacto |
| `f37d` | bool | "en el suelo" (contacto en el último frame) |
| `f34d` | 0..2 | tipo de bola (normal / mármol / rayada) |

### 5.2 Constantes (líneas 86-99)

```java
m  = -400.0f                          // gravedad px/s^2
b  = {0.6, 0.3, 0.6}                  // rebote       (tipo 0/1/2)
c  = {0.1, 0.1, 0.1}                  // fricción tangencial
d  = {cos(0.9599)} = 0.574           // umbral de "suelo" (~55°)
e  = {500, 350, 312.5}                // aceleración horizontal
f  = {280, 350, 150}                  // velocidad horizontal máxima
g  = {1.5, 2.5, 1.2}                  // divisor de aceleración
h  = {288, 255, 162.5}                // impulso de salto
f4a= {1.0, 1.4, 0.5}                  // masa
f3a= {20, 20, 20}                     // radio px
```

Velocidad máxima global: **999 px/s**.

### 5.3 Orden por frame (`c.d()`, línea 244)

1. `h()` / `super.d()` (actualiza transform del árbol).
2. Gravedad: `f14e += m * masa`.
3. Si hay input, `b()`/`c()` ya han acumulado en `f13d`.
4. Guarda posición previa (`f25h`, `f26i`) para el *balanceo*.
5. **Integra**:
   ```java
   dt = p.f241a * 0.001f;
   v += (fuerza / masa) * dt;          // + patadas / masa
   pos += v * dt;
   ```
6. Calcula velocidad angular a partir del desplazamiento tangencial y `radio`.
7. `f35p += dt`; si `> 0.25 s` ⇒ `f37d = false` (deja de considerarse en suelo).
8. Clamp de velocidad a 999.
9. Colisiones (`a(k)` recorre el árbol, `o()` resuelve el contacto más cercano).
10. Actualiza `j`, `k` (balanceo visual) y el temporizador de sacudida/parpadeo.

### 5.4 Entrada (`b()` / `c()`, líneas 173-199)

```java
if (vx > -(f[t] + bonus))  vx_acc -= (e[t] + bonus);        // si "super" (f37d)
else                       vx_acc -= (e[t] + bonus) / g[t]; // modulación fina
```

`bonus = 50` cuando el mundo tiene activo `n.f207d` y la bola es de tipo 0.
El impulso sólo se aplica si no se ha superado `f[t]` en ese eje.

### 5.5 Salto (`a(boolean)`, línea 201)

```java
if (f35p <= d[t] || !f37d) return;      // no está en suelo estable
f16g += z2 ? h[t] / 2 : h[t];           // z2 = "salto suave"/mantener
f37d = false;
```

Además genera sacudida visual de la bola (`b(0, -27/-53)`).

### 5.6 Rebote y fricción (`o()`, líneas 671-762)

Sea `n = (n1, n2)` la normal del contacto y `v` la velocidad:

```
Jn = b[t] * masa * (n · (0, -m))          // proporcional a la gravedad proyectada
Δv_par = (v · n) n
Δv_tan = v - Δv_par - c[t] * Δv_par       // fricción tangencial
v_nuevo = Δv_tan + Jn
```

Se aplica como impulso y se limita: si `|Δv| < |Jn|` se usa `Δv` (evita que la bola "salte" más
de lo que venía). Luego:

```java
j = j*(1-f33o) + Δv_x*f33o;   // suavizado del balanceo
k = k*(1-f33o) + Δv_y*f33o;
f37d = true;                  // en suelo
q, f36r = normal;             // eje de rodadura
pos = posContacto + n*radio;
```

### 5.7 Colisión círculo-segmento (`c(...)`, línea 764)

Con `d = P - A` y `u` el vector unitario del segmento (16.16):

```
t = (d · u) >> 16
if (t >= 0) return false                       // sólo interesa el lado "activo"
dist² = |d|² - r²
if (dist² <= 0)  -> penetración: proyecta sobre la normal y marca contacto
else:
    q = t² - dist²
    if (q < 0) return false
    s = -t - sqrt(q)                           // primera intersección
    if (s > ancho del segmento) return false
    z  = s / ancho                             // parámetro 0..1
    punto = A + u*s
```

`z` se usa para interpolar la normal (segmentos curvos = varios segmentos encadenados) y para
decidir si el contacto es un extremo.

### 5.8 Segmento-segmento (`a(...)`, línea 801)

Resuelve la intersección paramétrica de dos segmentos en 16.16, devolviendo `z` (posición relativa)
y el punto. Se usa para las **rampas** (`i`) y para que la bola no atraviese paredes finas.

### 5.9 Cámara

Ver §1.7. Constantes en `k.java`: `p = 90` (rigidez), `q = 140` (amortiguación), subpaso 15 ms,
deadzone 5 px, offset vertical `-alto/5`.

### 5.10 Lista de fidelidad

- [ ] gravedad 400 px/s², `dt` en segundos, clamp 0.5 s
- [ ] `masa` por tipo (1.0 / 1.4 / 0.5) dividiendo fuerzas, **no** la gravedad en sí
- [ ] rebote `b[t]` y fricción `c[t]` aplicados como en §5.6
- [ ] `f37d` con histéresis de 0.25 s
- [ ] radio 20 y origen del sprite en el centro
- [ ] clamp 999 px/s
- [ ] orden: integrar → colisionar → resolver (no al revés)

---

## 6. Pendientes / no verificado

1. **Bytes finales de 21 prefabs** (2, 4, 8 o 16 B). No los lee el camino de dibujo
   (`p.a`), pero `p.c(id, frame)` sí lee `offset+3+2*frame`, así que **no** pueden ser una lista de
   frames en esos prefabs. Se conservan en `trailing` dentro de `out/sprites.json`.
   Candidatos: metadatos de colisión/sombra por prefab.
2. **`i` (rampa)**: nombres de los 4 bytes `p0..p3` sin confirmar (¿rebote, fricción, ángulo, tipo?).
3. **VM de triggers (`g.java`)**: opcodes 0..32 identificados por efecto, pero faltan nombres
   simbólicos para varios.
4. **`e` (pad)**: `s8 fuerza` escala el impulso de forma no verificada.
5. **Audio**: los `.mid` hay que convertirlos; no hay mapeo canción↔nivel confirmado.

---

## 7. Reproducir todo

```bash
python tools/dump_index.py                      # índice de recursos
python tools/bounce_levels.py index
python tools/bounce_levels.py dump bf
python tools/bounce_levels.py json bf out/levels
python tools/export_sprites.py out/sprites.json
python tools/dump_sprites.py 0 8 21             # banco concreto
```

Requisitos: Python 3.13 en `C:\Program Files\Python313\python.exe`, sin dependencias externas.
