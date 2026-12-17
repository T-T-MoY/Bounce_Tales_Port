package com.bouncetales.render;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.utils.Disposable;

/**
 * Fuentes de la interfaz generadas con FreeType.
 *
 * <p>El menu usa una pareja redondeada y cartoon que encaja con el logo original:
 * <ul>
 *   <li><b>Fredoka</b> (SemiBold / Bold) para titulos, etiquetas y botones.</li>
 *   <li><b>Nunito</b> (SemiBold / Bold) para textos de pergamino, instrucciones y datos.</li>
 * </ul>
 * Las variantes "outlined" llevan el contorno oscuro y la sombra horneados en el propio
 * glifo, que queda mucho mas limpio que dibujar ocho copias desplazadas.
 *
 * <p>Se rasteriza a {@value #GENERATED_SIZE} px y se dibuja con {@link #BASE_SCALE}
 * (~0,23), de modo que ocupa el mismo espacio logico que el {@code BitmapFont()} por
 * defecto (arial-15) pero conserva resolucion de sobra cuando el viewport amplia el
 * lienzo. Los filtros {@link Texture.TextureFilter#Linear} evitan el aspecto pixelado.
 *
 * <p>La pantalla es duena de las fuentes devueltas: {@link UiFont#dispose()} libera tambien
 * la textura del atlas. No se comparten entre pantallas porque {@code BounceTalesGame}
 * libera la pantalla anterior al cambiar.
 */
public final class FontManager {

    /** Texto general sobre pergamino (Nunito SemiBold). */
    public static final String UI_FONT_FILE = "fonts/Nunito-SemiBold.ttf";
    /** Texto enfatizado sobre pergamino (Nunito Bold). */
    public static final String UI_BOLD_FONT_FILE = "fonts/Nunito-Bold.ttf";
    /** Etiquetas, botones y avisos sobre fondos oscuros (Fredoka SemiBold + contorno). */
    public static final String DISPLAY_FONT_FILE = "fonts/Fredoka-SemiBold.ttf";
    /** Titulos de pantalla (Fredoka Bold + contorno). */
    public static final String TITLE_FONT_FILE = "fonts/Fredoka-Bold.ttf";
    /** Respaldo historico si faltan las fuentes nuevas. */
    public static final String LEGACY_FONT_FILE = "fonts/Roboto-Regular.ttf";

    /** Tamano con el que se rasteriza la fuente (px de la textura). */
    public static final int GENERATED_SIZE = 64;

    /**
     * Factor que convierte las escalas pensadas para el {@code BitmapFont()} por defecto
     * (arial-15) a esta fuente de 64 px: {@code 15 / 64}.
     */
    public static final float BASE_SCALE = 15f / GENERATED_SIZE;

    /** Color del contorno horneado: marron muy oscuro, casi tinta. */
    private static final Color OUTLINE_COLOR = new Color(0.055f, 0.026f, 0.011f, 1f);

    /**
     * ASCII imprimible mas los caracteres en espanol que pueden aparecer en la interfaz.
     * Se escriben con escapes para no depender de la codificacion del fichero fuente.
     */
    private static final String CHARS = FreeTypeFontGenerator.DEFAULT_CHARS
            + "\u00e1\u00e9\u00ed\u00f3\u00fa"      // a e i o u con tilde
            + "\u00c1\u00c9\u00cd\u00d3\u00da"      // mayusculas con tilde
            + "\u00f1\u00d1\u00fc\u00dc"            // enie y dieresis
            + "\u00bf\u00a1\u00ba\u00aa"            // signos de apertura y ordinales
            + "\u2022\u2014"                        // bullet, raya
            + "\u00b7\u2026\u201c\u201d";           // punto medio, puntos suspensivos, comillas

    private FontManager() {
    }

    /**
     * Fuente general de la interfaz (Nunito SemiBold sin contorno). La usan las pantallas
     * de herramientas como el visor de sprites.
     */
    public static UiFont createUiFont() {
        return generate(UI_FONT_FILE, 0f, 0, 0f, "UI");
    }

    /** Texto enfatizado sobre pergamino (Nunito Bold sin contorno). */
    public static UiFont createUiBoldFont() {
        return generate(UI_BOLD_FONT_FILE, 0f, 0, 0f, "UI bold");
    }

    /**
     * Etiquetas y botones (Fredoka SemiBold con contorno oscuro y sombra suave). El relleno
     * se tinta con {@code BitmapFont#setColor}; el contorno queda oscuro.
     */
    public static UiFont createDisplayFont() {
        return generate(DISPLAY_FONT_FILE, 2.1f, 2, 0.45f, "display");
    }

    /**
     * Titulos de pantalla (Fredoka Bold con contorno y sombra algo mas marcados).
     */
    public static UiFont createTitleFont() {
        return generate(TITLE_FONT_FILE, 2.9f, 3, 0.5f, "title");
    }

    private static UiFont generate(String fontFile, float borderWidth, int shadowOffsetY,
                                   float shadowAlpha, String label) {
        String chosen = fontFile;
        if (!Gdx.files.internal(chosen).exists()) {
            Gdx.app.error("Font", "falta assets/" + chosen + " (" + label
                    + "); se intenta con " + LEGACY_FONT_FILE);
            chosen = LEGACY_FONT_FILE;
        }
        if (!Gdx.files.internal(chosen).exists()) {
            Gdx.app.error("Font", "falta assets/" + chosen
                    + "; se usa la fuente por defecto de libGDX");
            return new UiFont(new BitmapFont(), 1f);
        }
        FreeTypeFontGenerator generator = null;
        try {
            generator = new FreeTypeFontGenerator(Gdx.files.internal(chosen));
            FreeTypeFontGenerator.FreeTypeFontParameter parameter =
                    new FreeTypeFontGenerator.FreeTypeFontParameter();
            parameter.size = GENERATED_SIZE;
            parameter.magFilter = Texture.TextureFilter.Linear;
            parameter.minFilter = Texture.TextureFilter.Linear;
            parameter.characters = CHARS;
            parameter.color = Color.WHITE;
            parameter.kerning = true;
            if (borderWidth > 0f) {
                parameter.borderWidth = borderWidth;
                parameter.borderColor = OUTLINE_COLOR;
                parameter.borderStraight = false;
            }
            if (shadowOffsetY != 0) {
                parameter.shadowOffsetX = 0;
                parameter.shadowOffsetY = shadowOffsetY;
                parameter.shadowColor = new Color(0f, 0f, 0f, shadowAlpha);
            }

            BitmapFont font = generator.generateFont(parameter);
            // Sin snapping a pixeles enteros: el viewport ya amplia el lienzo logico.
            font.setUseIntegerPositions(false);

            Gdx.app.log("Font", chosen + " [" + label + "] @" + GENERATED_SIZE + " px, escala base "
                    + BASE_SCALE + ", atlas " + font.getRegion().getTexture().getWidth()
                    + "x" + font.getRegion().getTexture().getHeight());
            return new UiFont(font, BASE_SCALE);
        } catch (RuntimeException e) {
            Gdx.app.error("Font", "no se pudo generar " + chosen + " [" + label
                    + "]; se usa la fuente por defecto de libGDX", e);
            return new UiFont(new BitmapFont(), 1f);
        } finally {
            if (generator != null) {
                generator.dispose();
            }
        }
    }

    /** Fuente generada y el factor de escala que esperan las pantallas. */
    public static final class UiFont implements Disposable {

        public final BitmapFont font;
        /** Multiplicador para las escalas antiguas (pensadas para arial-15). */
        public final float baseScale;

        UiFont(BitmapFont font, float baseScale) {
            this.font = font;
            this.baseScale = baseScale;
        }

        @Override
        public void dispose() {
            font.dispose();
        }
    }
}
