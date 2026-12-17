package com.bouncetales.effects;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.bouncetales.render.ScreenTransform;
import com.bouncetales.render.SpriteDrawer;

import java.util.Random;

/**
 * Sistema de particulas del original ({@code o.java}).
 *
 * <p>Cada emisor es un pool de capacidad fija con su gravedad, rozamiento, modo de
 * actualizacion, lista de sprites de animacion, vida maxima y {@code depth} de dibujo. Las
 * coordenadas se guardan en 16.16 de mundo con Y hacia arriba, exactamente como en el
 * original, y la velocidad usa las mismas unidades internas ({@code d}, {@code e} de
 * {@code o.java}): el desplazamiento por milisegundo es {@code (v * dt) >> 4}.
 *
 * <p>Emisores portados (todos los de {@code n.java} lineas 2567-2584):
 * <ul>
 *   <li>{@link #egg} ({@code f160f}): estrellas al recoger un huevo, modo 3 (sprites ciclicos).</li>
 *   <li>{@link #enemy} ({@code f161g}): explosion al pisar un enemigo, modo 4.</li>
 *   <li>{@link #victory} ({@code f155a}): explosion al ganar el nivel, modo 4 con sesgo de sprite.</li>
 *   <li>{@link #tube} ({@code f159e}): chorro al salir disparado de un tubo, modo 2.</li>
 *   <li>{@link #splash} ({@code f156b}): salpicaduras al cruzar la superficie del agua, modo 0.</li>
 *   <li>{@link #bubbles} ({@code f157c}): burbujas que suben dentro del agua, modo 1.</li>
 *   <li>{@link #dust} ({@code f158d}): destellos que deja la bola normal al moverse, modo 6.</li>
 *   <li>{@link #current} ({@code f171i}): estelas de las corrientes invisibles, modo 7.</li>
 * </ul>
 */
public final class ParticleSystem {

    /** Tabla {@code n.f151b} (amplitud +-360): mismo algoritmo que {@code n.m30a()}. */
    public static final short[] SINE = buildSine();

    private final Random random = new Random();

    /** {@code f171i}: estelas de corriente (depth 15, se dibujan al fondo). */
    public final Emitter current;
    /** {@code f157c}: burbujas de agua (suben hasta la superficie). */
    public final Emitter bubbles;
    /** {@code f156b}: salpicadura al entrar/salir del agua. */
    public final Emitter splash;
    /** {@code f159e}: disparo del tubo. */
    public final Emitter tube;
    /** {@code f160f}: estrellas al recoger un huevo. */
    public final Emitter egg;
    /** {@code f161g}: particulas al matar un enemigo. */
    public final Emitter enemy;
    /** {@code f155a}: explosion de victoria. */
    public final Emitter victory;
    /** {@code f158d}: polvo/destellos de la bola. */
    public final Emitter dust;

    /** Emisores ordenados por {@code depth} descendente (fondo primero), como el arbol original. */
    private final Emitter[] ordered;

    public ParticleSystem() {
        current = new Emitter(150, 0, 0, 7, new int[]{437, 432}, 2000, 15, false);
        bubbles = new Emitter(150, 80, 0, 1, new int[]{536}, 4000, 7, false);
        splash = new Emitter(20, -200, 0, 0, new int[]{526, 516, 531, 521}, 800, 7, false);
        tube = new Emitter(10, 0, 30, 2, new int[]{390, 420}, 800, -1, false);
        egg = new Emitter(50, 0, 85, 3, new int[]{420, 426}, 540, -2, false);
        enemy = new Emitter(50, 0, 35, 4, new int[]{414, 396, 420}, 1840, -3, false);
        victory = new Emitter(20, 0, 35, 4, new int[]{420, 426, 402, 408}, 1840, -4, true);
        dust = new Emitter(10, 0, 0, 6, new int[]{420, 426}, 1000, -5, false);
        ordered = new Emitter[]{current, bubbles, splash, tube, egg, enemy, victory, dust};
    }

    /** Emisores ordenados de mayor a menor {@code depth} para intercalarlos con las entidades. */
    public Emitter[] emitters() {
        return ordered;
    }

    /** Avanza todas las particulas {@code deltaMs} milisegundos. */
    public void update(int deltaMs) {
        if (deltaMs <= 0) {
            return;
        }
        for (Emitter e : ordered) {
            e.update(deltaMs);
        }
    }

    /** Vacia todos los emisores (al reiniciar el nivel, {@code n.java:2313-2321}). */
    public void clear() {
        for (Emitter e : ordered) {
            e.count = 0;
        }
    }

    // --------------------------------------------------------------- emisiones

    /** {@code f160f.a(8, worldX, worldY, 540, 0, 540, 0)}: recoger un huevo. */
    public void eggCollected(float worldX, float worldY) {
        egg.emitRadial(8, toFixed(worldX), toFixed(worldY), 540, 540, 0);
    }

    /**
     * {@code f161g.a(10, worldX, worldY + HEIGHT/2, 370, 0, 920, 230)}: matar un enemigo.
     * El segundo parametro ya debe incluir la mitad de la altura del enemigo.
     */
    public void enemyKilled(float worldX, float worldYPlusHalfHeight) {
        enemy.emitRadial(10, toFixed(worldX), toFixed(worldYPlusHalfHeight), 370, 920, 230);
    }

    /** {@code f155a.a(20, worldX, worldY, 740, 0, 1840, 230)}: ganar el nivel. */
    public void levelWon(float worldX, float worldY) {
        victory.emitRadial(20, toFixed(worldX), toFixed(worldY), 740, 1840, 230);
    }

    /** {@code f159e.a(10, mouthX, mouthY, ..., dirX, dirY, ...)}: disparo del tubo. */
    public void tubeFired(float worldX, float worldY, float dirX, float dirY) {
        tube.emitDirected(10, toFixed(worldX), toFixed(worldY),
                Math.round(dirX * 65536f), Math.round(dirY * 65536f));
    }

    /**
     * {@code i.a(int,float,int,c)}: salpicadura al cruzar la superficie del agua.
     *
     * @param worldX   posicion X de la bola
     * @param surfaceY Y de mundo de la superficie del agua
     * @param ballVy   velocidad vertical de la bola en px/s
     */
    public void waterSplash(float worldX, float surfaceY, float ballVy) {
        float f = Math.max(-230f, Math.min(230f, ballVy));
        int abs = (int) Math.abs(f);
        int count = (abs * 6) / 230;
        if (count <= 0) {
            return;
        }
        int speed = (abs * 500) / 230;
        int speedVar = speed >> 2;
        int life = (abs * 800) / 230;
        int lifeVar = life / 6;
        int fx = toFixed(worldX);
        int fy = toFixed(surfaceY);
        splash.emitAngular(count, fx, fy, speed, speedVar, 325, 30, life, lifeVar);
        splash.emitAngular(count, fx, fy, speed, speedVar, 35, 30, life, lifeVar);
    }

    /**
     * {@code f157c.b(count, ballX, ballY, 10px, ..., 4000, 666)}: burbujas de agua.
     * Suben hasta {@code surfaceY} (limite {@code f157c.f226b}).
     */
    public void waterBubbles(float worldX, float worldY, int count, float surfaceY) {
        if (count <= 0) {
            return;
        }
        bubbles.limitY = toFixed(surfaceY);
        bubbles.maxVy = 60000;
        bubbles.emitDisk(count, toFixed(worldX), toFixed(worldY),
                Math.round(10f * 65536f), 4000, 666);
    }

    /**
     * {@code f171i.a(1, x0, y0, x1, y1, speed, speed/8, angle, 0, 2000, 333)}: una estela
     * de corriente en un punto aleatorio del rectangulo indicado.
     */
    public void currentStreak(float x0, float y0, float x1, float y1,
                              int speed, int speedVar, int angleBase) {
        current.emitRect(1, toFixed(x0), toFixed(y0), toFixed(x1), toFixed(y1),
                speed, speedVar, angleBase, 0, 2000, 333);
    }

    /**
     * {@code i.java:327-338} (agua visible): cada 150 ms nace una burbuja en el fondo, en
     * una X aleatoria de la caja, que sube hasta {@code surfaceY}.
     */
    public void waterBottomBubble(float leftX, float bottomY, float rightX, float surfaceY) {
        bubbles.limitY = toFixed(surfaceY);
        bubbles.maxVy = 60000;
        bubbles.emitRect(1, toFixed(leftX), toFixed(bottomY), toFixed(rightX),
                toFixed(bottomY), 0, 0, 0, 0, 4000, 666);
    }

    /**
     * {@code f158d.b(count, ballX, ballY, 10px, ..., 1000, 166)}: destellos de la bola.
     */
    public void ballDust(float worldX, float worldY, int count) {
        if (count <= 0) {
            return;
        }
        dust.emitDisk(count, toFixed(worldX), toFixed(worldY),
                Math.round(10f * 65536f), 1000, 166);
    }

    private static int toFixed(float worldPixels) {
        return Math.round(worldPixels * 65536f);
    }

    private static short[] buildSine() {
        short[] table = new short[360];
        int velocity = 20520;
        int position = 0;
        for (int i = 0; i < table.length; i++) {
            int sample = position / 57;
            velocity -= sample;
            position += velocity / 57;
            table[i] = (short) sample;
        }
        return table;
    }

    // --------------------------------------------------------------- emisor

    /** Equivalente a una instancia de {@code o.java}. */
    public final class Emitter {

        private final int capacity;
        private final int accelY;
        private final int drag;
        private final int mode;
        private final int[] spriteIds;
        private final int maxLife;
        private final int depth;
        /** {@code equals(n.f155a)} en {@code o.java}: sesgo de sprites de la victoria. */
        private final boolean victoryBias;

        private final int[] life;
        private final int[] x;
        private final int[] y;
        private final int[] vx;
        private final int[] vy;
        private final byte[] spriteIndex;
        /** Solo modo 4: temporizador antes de cambiar de giro. */
        private final short[] rotTimer;
        private final byte[] rotState;

        private int count;

        /** {@code f226b}: techo de las burbujas (modo 1). */
        private int limitY;
        /** {@code f227c}: velocidad vertical maxima de las burbujas (modo 1). */
        private int maxVy;
        /** {@code f225a} del original (ultimo indice usado); aqui {@code count - 1}. */
        private int lastIndex = -1;

        Emitter(int capacity, int accelY, int drag, int mode, int[] spriteIds,
                int maxLife, int depth, boolean victoryBias) {
            this.capacity = capacity;
            this.accelY = accelY;
            this.drag = drag;
            this.mode = mode;
            this.spriteIds = spriteIds;
            this.maxLife = maxLife;
            this.depth = depth;
            this.victoryBias = victoryBias;
            this.life = new int[capacity];
            this.x = new int[capacity];
            this.y = new int[capacity];
            this.vx = new int[capacity];
            this.vy = new int[capacity];
            this.spriteIndex = new byte[capacity];
            if (mode == 4) {
                this.rotTimer = new short[capacity];
                this.rotState = new byte[capacity];
            } else {
                this.rotTimer = null;
                this.rotState = null;
            }
        }

        public int depth() {
            return depth;
        }

        public boolean isEmpty() {
            return count == 0;
        }

        public int count() {
            return count;
        }

        /** {@code a(count, x, y, speed, _, life, lifeVar)}: explosion radial equiespaciada. */
        private void emitRadial(int n, int fx, int fy, int speed, int lifeBase, int lifeVar) {
            n = clampCount(n);
            for (int i = 0; i < n; i++) {
                int angle = (i * 360) / n;
                int angle2 = (angle + 90) % 360;
                int idx = count++;
                life[idx] = lifeVar != 0
                        ? lifeBase + (random.nextInt() % lifeVar) : lifeBase;
                x[idx] = fx;
                y[idx] = fy;
                vx[idx] = (int) ((long) speed * SINE[angle]);
                vy[idx] = (int) ((long) speed * SINE[angle2]);
                spriteIndex[idx] = (byte) pickRadialSprite(i);
            }
            lastIndex = count - 1;
        }

        /**
         * {@code a(count, x, y, speed, speedVar, angleBase, angleVar, life, lifeVar)}:
         * abanico angular.
         */
        private void emitAngular(int n, int fx, int fy, int speed, int speedVar,
                                 int angleBase, int angleVar, int lifeBase, int lifeVar) {
            n = clampCount(n);
            for (int i = 0; i < n; i++) {
                int rawAngle = angleBase + (random.nextInt() % ((angleVar / 2) + 1));
                int a1 = rawAngle - (rawAngle >= 360 ? 360 : 0);
                int a2 = a1 + (a1 < 0 ? 360 : 0);
                int a90 = a2 + 90 >= 360 ? a2 - 270 : a2 + 90;
                int s = speedVar != 0 ? speed + (random.nextInt() % speedVar) : speed;
                int idx = count++;
                life[idx] = lifeVar != 0
                        ? lifeBase + (random.nextInt() % lifeVar) : lifeBase;
                x[idx] = fx;
                y[idx] = fy;
                vx[idx] = (int) ((long) s * SINE[a2 % 360]);
                vy[idx] = (int) ((long) s * SINE[a90 % 360]);
                spriteIndex[idx] = (byte) pickAngularSprite(a2, angleBase);
            }
            lastIndex = count - 1;
        }

        /**
         * {@code a(count, x, y, _, _, dirX, dirY, ...)}: disparo con direccion en 16.16
         * (tubo lanzador). Velocidad y vida fijas 800 +- 200.
         */
        private void emitDirected(int n, int fx, int fy, int dirX, int dirY) {
            n = clampCount(n);
            // o.java:159: la velocidad se sortea una sola vez para todo el disparo; la vida
            // y el desvio de direccion se sortean por particula.
            int speed = 800 + (random.nextInt() % 200);
            for (int i = 0; i < n; i++) {
                int l = 800 + (random.nextInt() % 200);
                int idx = count++;
                life[idx] = l;
                x[idx] = fx;
                y[idx] = fy;
                int dx = dirX + ((random.nextInt() % 30) << 10);
                int dy = dirY + ((random.nextInt() % 30) << 10);
                vx[idx] = (int) (((long) speed * dx) >> 8);
                vy[idx] = (int) (((long) speed * dy) >> 8);
                spriteIndex[idx] = (byte) Math.abs(random.nextInt() % spriteIds.length);
            }
            lastIndex = count - 1;
        }

        /**
         * {@code b(count, x, y, radius, ..., life, lifeVar)}: dispersion uniforme dentro de
         * un circulo de radio {@code radius} en 16.16. Igual que el original, cada punto
         * llama a la emision angular de 1 particula.
         */
        private void emitDisk(int n, int fx, int fy, int radiusFixed, int lifeBase, int lifeVar) {
            if (radiusFixed <= 0) {
                emitAngular(n, fx, fy, 0, 0, 0, 0, lifeBase, lifeVar);
                return;
            }
            int diameter = radiusFixed * 2 + 1;
            long radiusSq = (long) radiusFixed * radiusFixed;
            for (int i = 0; i < n; i++) {
                int ox;
                int oy;
                do {
                    ox = random.nextInt() % diameter;
                    oy = random.nextInt() % diameter;
                } while ((long) ox * ox + (long) oy * oy > radiusSq);
                emitAngular(1, fx + ox, fy + oy, 0, 0, 0, 0, lifeBase, lifeVar);
            }
        }

        /** {@code a(count, x0, y0, x1, y1, speed, speedVar, angle, angleVar, life, lifeVar)}. */
        private void emitRect(int n, int x0, int y0, int x1, int y1, int speed, int speedVar,
                              int angleBase, int angleVar, int lifeBase, int lifeVar) {
            for (int i = 0; i < n; i++) {
                int px = x0 + Math.abs(random.nextInt() % ((x1 - x0) + 1));
                int py = y0 + Math.abs(random.nextInt() % ((y1 - y0) + 1));
                emitAngular(1, px, py, speed, speedVar, angleBase, angleVar, lifeBase, lifeVar);
            }
        }

        private int clampCount(int n) {
            if (count + n > capacity) {
                n = capacity - count;
            }
            return Math.max(0, n);
        }

        private int pickRadialSprite(int emissionIndex) {
            if (mode == 3) {
                return emissionIndex % spriteIds.length;
            }
            if (mode == 4 && victoryBias) {
                int idx = Math.abs(random.nextInt() % spriteIds.length);
                if (idx > 1) {
                    idx = Math.abs(random.nextInt() % spriteIds.length);
                }
                return idx;
            }
            return Math.abs(random.nextInt() % spriteIds.length);
        }

        private int pickAngularSprite(int angle, int angleBase) {
            if (mode == 0) {
                // f156b: sprite segun el angulo (los cuatro sprites de salpicadura).
                if (angle >= 35 && angle <= 90) {
                    return 2;
                }
                if (angle < 35) {
                    return 3;
                }
                if (angle > 325) {
                    return 1;
                }
                return 0;
            }
            if (mode != 7) {
                return Math.abs(random.nextInt() % spriteIds.length);
            }
            return (angleBase == 0 || angleBase == 180) ? 0 : 1;
        }

        /** {@code o.a(Graphics, DirectGraphics, d)} sin dibujar: solo fisica y retirada. */
        private void update(int deltaMs) {
            int i = 0;
            while (i < count) {
                boolean dead = false;
                life[i] -= deltaMs;
                if (life[i] > 0) {
                    if (drag != 0) {
                        vx[i] -= (int) ((((long) vx[i] * drag) * deltaMs) >> 14);
                        vy[i] -= (int) ((((long) vy[i] * drag) * deltaMs) >> 14);
                    }
                    vy[i] += accelY * deltaMs;
                    if (mode == 1 && vy[i] > maxVy) {
                        vy[i] = maxVy;
                    } else if (mode == 4) {
                        rotTimer[i] = (short) (rotTimer[i] - deltaMs);
                        if (rotTimer[i] <= 0) {
                            rotTimer[i] = (short) (Math.abs(random.nextInt() % 200) + 300);
                            rotState[i] = (byte) (Math.abs(random.nextInt()) & 3);
                        }
                        int half = deltaMs / 2;
                        if (rotState[i] == 1) {
                            rotate(half, i);
                        } else if (rotState[i] == 2) {
                            rotate(359 - half, i);
                        }
                    } else if (mode == 5) {
                        rotate(deltaMs / 5, i);
                    }
                    x[i] += (int) (((long) vx[i] * deltaMs) >> 4);
                    y[i] += (int) (((long) vy[i] * deltaMs) >> 4);
                } else {
                    dead = true;
                }
                if (mode == 1 && y[i] >= limitY) {
                    dead = true;
                }
                if (dead) {
                    count--;
                    if (i != count) {
                        life[i] = life[count];
                        x[i] = x[count];
                        y[i] = y[count];
                        vx[i] = vx[count];
                        vy[i] = vy[count];
                        spriteIndex[i] = spriteIndex[count];
                        if (rotTimer != null) {
                            rotTimer[i] = rotTimer[count];
                            rotState[i] = rotState[count];
                        }
                    }
                    // No se incrementa i: la particula movida desde el final se procesa ahora.
                } else {
                    i++;
                }
            }
            lastIndex = count - 1;
        }

        /** {@code o.a(int i, int i2, int i3)}: rota el vector velocidad {@code i} grados. */
        private void rotate(int angle, int index) {
            int a = ((angle % 360) + 360) % 360;
            int s = SINE[a];
            int s2 = SINE[(a + 90) % 360];
            long px = vx[index];
            long py = vy[index];
            int gx = (int) ((px * s2 - py * s) / 360);
            int gy = (int) ((px * s + py * s2) / 360);
            vx[index] = gx;
            vy[index] = gy;
        }

        /** Dibuja las particulas activas con el fotograma invertido segun la vida restante. */
        public void draw(SpriteBatch batch, SpriteDrawer sprites, ScreenTransform transform) {
            for (int i = 0; i < count; i++) {
                int spriteId = spriteIds[spriteIndex[i] & 0xFF];
                int frames = sprites.frameCount(spriteId);
                int elapsed = (life[i] * frames) / maxLife;
                if (elapsed > frames - 1) {
                    elapsed = frames - 1;
                }
                if (elapsed < 0) {
                    elapsed = 0;
                }
                int frame = (frames - 1) - elapsed;
                float sx = transform.screenX(x[i] / 65536f);
                float sy = transform.screenY(y[i] / 65536f);
                sprites.drawFrame(batch, spriteId, frame, sx, sy);
            }
        }
    }
}
