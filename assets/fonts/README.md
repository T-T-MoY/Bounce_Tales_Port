# Fuentes

La interfaz usa dos familias redondeadas (licencia SIL Open Font License 1.1),
rasterizadas con FreeType a 64 px y filtros lineales por
`com.bouncetales.render.FontManager`:

| Fichero | Uso |
| --- | --- |
| `Fredoka-Bold.ttf` | Titulos de pantalla (con contorno y sombra horneados) |
| `Fredoka-SemiBold.ttf` | Etiquetas, botones, pistas de teclado (con contorno) |
| `Fredoka-Medium.ttf` | Reserva de la familia Fredoka |
| `Nunito-Bold.ttf` | Texto enfatizado sobre pergamino y datos |
| `Nunito-SemiBold.ttf` | Texto general (y pantallas de herramientas como el visor) |
| `Nunito-ExtraBold.ttf` | Reserva de la familia Nunito |

Origen de las fuentes variables:

- Fredoka: https://github.com/google/fonts/tree/main/ofl/fredoka (variante `wght`, `wdth` 100)
- Nunito: https://github.com/google/fonts/tree/main/ofl/nunito (variante `wght`)

Licencias: `OFL-Fredoka.txt` y `OFL-Nunito.txt` en esta misma carpeta.

`Roboto-Regular.ttf` (Apache License 2.0) se conserva como respaldo historico:
`FontManager` lo usa solo si falta alguno de los TTF nuevos y, si tampoco esta,
cae a la fuente por defecto de libGDX registrandolo como error en consola.

Para cambiar de tipografia basta con dejar otro `.ttf` en esta carpeta y actualizar las
constantes de `FontManager` (`TITLE_FONT_FILE`, `DISPLAY_FONT_FILE`, etc.).
