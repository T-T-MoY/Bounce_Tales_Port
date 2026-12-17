package com.bouncetales;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.bouncetales.asset.LevelCatalog;
import com.bouncetales.asset.SpriteBank;
import com.bouncetales.audio.SoundBank;
import com.bouncetales.render.FontManager;
import com.bouncetales.render.GraphicsSettings;
import com.bouncetales.render.ScreenTransform;
import com.bouncetales.render.SpriteDrawer;
import com.bouncetales.util.ScreenshotCapture;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Menu principal con el aspecto del original: fondo de madera con el logo de {@code t.png},
 * etiquetas doradas y flechas verdes sobre la opcion activa.
 *
 * <p>El original montaba este menu en {@code h.java} y los estados 17/22/10 de {@code n.java},
 * dibujando el prefab 332 centrado en 240x320 y dos bisagras metalicas a la izquierda. Este port
 * reutiliza ese mismo prefab ({@link SpriteBank}) en lugar de imitar la madera a mano, y conserva
 * todas las opciones del port: continuar, nueva partida, selector de niveles, instrucciones,
 * puntuaciones y configuracion, ademas de salir.
 *
 * <p>Las pantallas secundarias (niveles, instrucciones, puntuaciones y configuracion) usan el
 * pergamino del original (prefab 331) con titulo naranja y texto oscuro, como los dialogos del
 * juego.
 */
public final class MenuScreen implements Screen {

    private static final int SCREEN_WIDTH = GameScreen.SCREEN_WIDTH;
    private static final int SCREEN_HEIGHT = GameScreen.SCREEN_HEIGHT;

    private static final float MAIN_FIRST_BASELINE = 143f;
    private static final float MAIN_PITCH = 21f;

    private static final float LABEL_SCALE = 0.94f;
    private static final float TITLE_SCALE = 1.05f;
    private static final float BODY_SCALE = 0.86f;
    private static final float SMALL_SCALE = 0.72f;
    private static final float SOFTKEY_SCALE = 0.82f;

    private static final float CONFIG_FIRST_BASELINE = 84f;
    private static final float CONFIG_PITCH = 26f;

    private static final float SOFTKEY_BASELINE = 303f;

    private static final int ROW_CONTINUE = 1;
    private static final int ROW_NEW_GAME = 2;
    private static final int ROW_LEVELS = 3;
    private static final int ROW_INSTRUCTIONS = 4;
    private static final int ROW_SCORES = 5;
    private static final int ROW_CONFIG = 6;
    private static final int ROW_MUSIC = 7;
    private static final int ROW_FX = 8;
    private static final int ROW_SPRITES = 9;
    private static final int ROW_FULLSCREEN = 10;
    private static final int ROW_RESET = 11;
    private static final int ROW_EXIT = 12;
    private static final int ROW_BACK = 13;

    private static final Color WOOD = new Color(100 / 255f, 67 / 255f, 48 / 255f, 1f);
    private static final Color WOOD_DARK = new Color(55 / 255f, 25 / 255f, 9 / 255f, 1f);
    private static final Color WOOD_MID = new Color(85 / 255f, 39 / 255f, 15 / 255f, 1f);
    private static final Color FOOTER = new Color(45 / 255f, 20 / 255f, 7 / 255f, 1f);
    private static final Color CREAM = new Color(248 / 255f, 232 / 255f, 176 / 255f, 1f);
    private static final Color ORANGE = new Color(1f, 120 / 255f, 0f, 1f);
    private static final Color INK = new Color(0.07f, 0.045f, 0.02f, 1f);
    private static final Color BROWN_TEXT = new Color(0.42f, 0.28f, 0.14f, 1f);
    private static final Color DANGER = new Color(0.80f, 0.14f, 0.06f, 1f);

    private static final String[] CHAPTER_TABS = {"1", "2", "3", "EXTRA"};
    private static final String[] LEVEL_NAMES = {
            "Mañana con niebla", "A la caza de colores", "Ya casi está", "Último viaje",
            "Amigos antipáticos", "Buscando respuestas", "Bumpy Cracks", "En las minas",
            "Un camino sombrío", "Estruendo", "Atrapado", "Circo siniestro",
            "Camino secreto", "Túnel de los tesoros", "Feria fantástica", "Nivel extra"
    };

    private static final float[] OUTLINE_X = {-1f, 1f, 0f, 0f, -1f, 1f, -1f, 1f};
    private static final float[] OUTLINE_Y = {0f, 0f, -1f, 1f, -1f, 1f, 1f, -1f};

    private static final int[] MENU_KEYS = {
            Input.Keys.UP, Input.Keys.W, Input.Keys.DOWN, Input.Keys.S,
            Input.Keys.LEFT, Input.Keys.A, Input.Keys.RIGHT, Input.Keys.D,
            Input.Keys.PAGE_UP, Input.Keys.PAGE_DOWN,
            Input.Keys.ENTER, Input.Keys.SPACE, Input.Keys.NUMPAD_ENTER,
            Input.Keys.ESCAPE, Input.Keys.M, Input.Keys.F, Input.Keys.G, Input.Keys.V,
            Input.Keys.R
    };

    private enum Mode {
        MAIN, LEVELS, INSTRUCTIONS, SCORES, CONFIG
    }

    private enum ConfirmAction {
        NEW_GAME, RESET_PROGRESS
    }

    private static final class Row {
        final int id;
        final String label;
        final String value;
        final boolean danger;

        Row(int id, String label, String value, boolean danger) {
            this.id = id;
            this.label = label;
            this.value = value;
            this.danger = danger;
        }
    }

    private final BounceTalesGame game;
    private final List<String> levels = LevelCatalog.levels();
    private final List<Row> rows = new ArrayList<>();
    private final Vector2 pointer = new Vector2();
    private final String initialLevel;
    private final boolean inputEnabled;
    private final String screenshotPath;
    private final int screenshotFrame;
    private final String scriptedKeys = System.getProperty("bounce.menuKeys");

    private int selected;
    private int frame;
    private float time;
    private boolean starting;
    private float inputArmDelay = 0.25f;
    private boolean scriptedDone;

    private Mode mode = Mode.MAIN;
    private int chapter;
    private int levelIndex;
    private int instructionPage;
    private ConfirmAction confirmAction;
    /** 0 = NO, 1 = SI. Por defecto la opcion segura. */
    private int confirmChoice;
    private String toast;
    private float toastTimer;

    private Viewport viewport;
    private OrthographicCamera camera;
    private float worldWidth = SCREEN_WIDTH;
    private float worldHeight = SCREEN_HEIGHT;
    private SpriteBatch batch;
    private ShapeRenderer shapes;
    private BitmapFont font;
    private float textScale = 1f;
    private GlyphLayout layout;
    private SoundBank soundBank;

    private SpriteBank spriteBank;
    private SpriteDrawer spriteDrawer;
    private ScreenTransform spriteTransform;

    public MenuScreen(BounceTalesGame game, String initialLevel) {
        this.game = game;
        this.initialLevel = initialLevel;
        String screenshot = System.getProperty("bounce.screenshot");
        String frames = System.getProperty("bounce.frames");
        this.inputEnabled = screenshot == null && frames == null;
        this.screenshotPath = ScreenshotCapture.path();
        this.screenshotFrame = ScreenshotCapture.frameLimit();
    }

    @Override
    public void show() {
        camera = new OrthographicCamera();
        // El menu se dibuja en el lienzo original 240x320 (con bandas negras si la ventana
        // es mas ancha), igual que la pantalla del juego J2ME.
        viewport = new FitViewport(SCREEN_WIDTH, SCREEN_HEIGHT, camera);
        batch = new SpriteBatch();
        shapes = new ShapeRenderer();
        FontManager.UiFont uiFont = FontManager.createUiFont();
        font = uiFont.font;
        textScale = uiFont.baseScale;
        layout = new GlyphLayout();
        soundBank = new SoundBank();
        soundBank.playMusic(LevelCatalog.menuMusicId());

        GraphicsSettings.invalidateHdAvailable();
        if (GraphicsSettings.isHd() && !GraphicsSettings.isHdAvailable()) {
            Gdx.app.error("Menu", "sprites HD no disponibles en assets/"
                    + GraphicsSettings.HD_FOLDER + "; se usaran los originales");
            GraphicsSettings.setHd(false);
        }
        spriteBank = SpriteBank.parse(
                Gdx.files.internal("sprites/sprites.json").readString("UTF-8"));
        spriteTransform = new ScreenTransform(SCREEN_WIDTH, SCREEN_HEIGHT);
        rebuildSpriteDrawer();

        viewport.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
        syncWorldSize();

        int initial = LevelCatalog.indexOf(initialLevel);
        if (initial >= 0) {
            levelIndex = initial;
        } else {
            int suggested = LevelCatalog.indexOf(ProgressStore.lastLevel());
            levelIndex = Math.max(0, suggested);
        }
        chapter = chapterOf(levelIndex);

        mode = Mode.MAIN;
        rebuildRows();
        selected = indexOfRow(ProgressStore.hasProgress() ? ROW_CONTINUE : ROW_NEW_GAME);
        if (selected < 0) {
            selected = 0;
        }

        Gdx.app.log("Menu", "niveles: " + levels.size() + ", progreso: "
                + ProgressStore.completedCount() + " completados, inicio: "
                + levels.get(Math.min(levelIndex, levels.size() - 1)));
    }

    private void rebuildSpriteDrawer() {
        if (spriteDrawer != null) {
            spriteDrawer.dispose();
        }
        spriteDrawer = new SpriteDrawer(spriteBank, spriteTransform,
                GraphicsSettings.scale(), GraphicsSettings.imageFolder());
    }

    // ------------------------------------------------------------------------------------
    // Construccion de filas
    // ------------------------------------------------------------------------------------

    private void rebuildRows() {
        int wanted = (selected >= 0 && selected < rows.size()) ? rows.get(selected).id : -1;
        rows.clear();

        if (mode == Mode.CONFIG) {
            rows.add(new Row(ROW_MUSIC, "Música",
                    SoundBank.isMusicMuted() ? "OFF" : "ON", false));
            rows.add(new Row(ROW_FX, "Efectos",
                    SoundBank.isFxMuted() ? "OFF" : "ON", false));
            rows.add(new Row(ROW_SPRITES, "Sprites",
                    GraphicsSettings.isHd() ? "HD x" + GraphicsSettings.HD_SCALE : "Original", false));
            rows.add(new Row(ROW_FULLSCREEN, "Pantalla",
                    Gdx.graphics.isFullscreen() ? "Completa" : "Ventana", false));
            rows.add(new Row(ROW_RESET, "Borrar progreso", "", true));
            rows.add(new Row(ROW_BACK, "Volver", "", false));
        } else {
            if (ProgressStore.hasProgress() && ProgressStore.lastLevel() != null) {
                rows.add(new Row(ROW_CONTINUE, "Continuar", "", false));
            }
            rows.add(new Row(ROW_NEW_GAME, "Nueva partida", "", false));
            rows.add(new Row(ROW_LEVELS, "Niveles", "", false));
            rows.add(new Row(ROW_SCORES, "Puntuaciones", "", false));
            rows.add(new Row(ROW_INSTRUCTIONS, "Instrucciones", "", false));
            rows.add(new Row(ROW_CONFIG, "Configuración", "", false));
            rows.add(new Row(ROW_EXIT, "Salir", "", false));
        }

        if (wanted != -1) {
            int index = indexOfRow(wanted);
            if (index >= 0) {
                selected = index;
                return;
            }
        }
        if (selected < 0 || selected >= rows.size()) {
            selected = 0;
        }
    }

    private int indexOfRow(int id) {
        for (int i = 0; i < rows.size(); i++) {
            if (rows.get(i).id == id) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public void render(float delta) {
        if (starting) {
            return;
        }
        time += delta;
        if (toastTimer > 0f) {
            toastTimer -= delta;
        }
        inputArmDelay -= delta;
        if (inputEnabled && inputArmDelay <= 0f) {
            handleInput();
            if (starting) {
                return;
            }
        }
        if (!scriptedDone && scriptedKeys != null && inputArmDelay <= 0f) {
            dispatchScriptedKeys();
            if (starting) {
                return;
            }
        }

        ScreenUtils.clear(0f, 0f, 0f, 1f);
        viewport.apply();
        camera.update();
        batch.setProjectionMatrix(camera.combined);
        shapes.setProjectionMatrix(camera.combined);

        switch (mode) {
            case LEVELS:
                drawLevelSelect();
                break;
            case INSTRUCTIONS:
                drawInstructions();
                break;
            case SCORES:
                drawScores();
                break;
            case CONFIG:
                drawConfig();
                break;
            case MAIN:
            default:
                drawMain();
                break;
        }
        if (confirmAction != null) {
            drawConfirm();
        }

        frame++;
        if (screenshotFrame > 0 && frame >= screenshotFrame) {
            if (screenshotPath != null) {
                ScreenshotCapture.capture(screenshotPath);
            }
            Gdx.app.exit();
        }
    }

    // ------------------------------------------------------------------------------------
    // Fondos
    // ------------------------------------------------------------------------------------

    private float canvasCX() {
        return (worldWidth - SCREEN_WIDTH) * 0.5f + SCREEN_WIDTH * 0.5f;
    }

    private float canvasCY() {
        return (worldHeight - SCREEN_HEIGHT) * 0.5f + SCREEN_HEIGHT * 0.5f;
    }

    private float canvasLeft() {
        return (worldWidth - SCREEN_WIDTH) * 0.5f;
    }

    private float canvasTop() {
        return (worldHeight - SCREEN_HEIGHT) * 0.5f;
    }

    /**
     * Fondo del menu original: relleno marron, prefab 332 (madera + logo) centrado, dos
     * bisagras metalicas y las esquinas ornamentales espejadas. Si {@code scroll} es true
     * dibuja encima el pergamino (prefab 331) de las pantallas secundarias.
     */
    private void drawBackground(boolean scroll) {
        float left = canvasLeft();
        float top = canvasTop();
        float cx = canvasCX();
        float cy = canvasCY();

        shapes.begin(ShapeRenderer.ShapeType.Filled);
        shapes.setColor(WOOD);
        shapes.rect(0f, 0f, worldWidth, worldHeight);
        if (!scroll) {
            // Banda inferior degradada con las etiquetas de teclas. Se pinta antes de los
            // sprites para que las esquinas metalicas del original queden por encima.
            fillRectTop(left, top + 294f, SCREEN_WIDTH, 8f, new Color(70 / 255f, 44 / 255f, 28 / 255f, 1f));
            fillRectTop(left, top + 302f, SCREEN_WIDTH, 6f, new Color(45 / 255f, 20 / 255f, 8 / 255f, 1f));
            fillRectTop(left, top + 308f, SCREEN_WIDTH, 12f, FOOTER);
        }
        shapes.end();

        batch.begin();
        if (spriteDrawer != null) {
            spriteDrawer.draw(batch, 332, cx, cy);
            spriteDrawer.draw(batch, 15, left + 33f, top + 85f);
            spriteDrawer.draw(batch, 15, left + 33f, top + 235f);
            spriteDrawer.drawFlippedY(batch, 12, left + 198f, top + 35f);
            spriteDrawer.draw(batch, 12, left + 197f, top + 271f);
            if (scroll) {
                spriteDrawer.draw(batch, 331, cx, cy);
            }
        }
        batch.end();

        if (!scroll) {
            shapes.begin(ShapeRenderer.ShapeType.Filled);
            // Marco del panel (mismos colores que n.a(): 0x371909 y 0x55270f).
            strokeRect(left + 3f, top + 3f, 209f, 300f, 2f, WOOD_DARK);
            strokeRect(left + 6f, top + 6f, 203f, 294f, 1f, WOOD_MID);
            shapes.end();
        }
    }

    private void fillRectTop(float x, float top, float w, float h, Color color) {
        shapes.setColor(color);
        shapes.rect(x, worldHeight - top - h, w, h);
    }

    private void strokeRect(float x, float top, float w, float h, float thickness, Color color) {
        shapes.setColor(color);
        // Arriba y abajo.
        shapes.rect(x, worldHeight - top - thickness, w, thickness);
        shapes.rect(x, worldHeight - top - h, w, thickness);
        // Izquierda y derecha.
        shapes.rect(x, worldHeight - top - h, thickness, h);
        shapes.rect(x + w - thickness, worldHeight - top - h, thickness, h);
    }

    // ------------------------------------------------------------------------------------
    // Dibujo: menu principal
    // ------------------------------------------------------------------------------------

    private void drawMain() {
        drawBackground(false);

        batch.begin();
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            float baseline = MAIN_FIRST_BASELINE + i * MAIN_PITCH;
            boolean isSelected = i == selected;
            Color color = row.danger ? DANGER : (isSelected ? ORANGE : CREAM);
            float width = measureOutlinedCentered(row.label, baseline, LABEL_SCALE, color);
            if (isSelected) {
                drawSelectionArrows(canvasCX(), baseline - 9.5f, width);
            }
        }
        drawSoftkeys("Aceptar", "Salir");
        drawToast();
        batch.end();
    }

    // ------------------------------------------------------------------------------------
    // Dibujo: configuracion
    // ------------------------------------------------------------------------------------

    private void drawConfig() {
        drawBackground(true);
        shapes.begin(ShapeRenderer.ShapeType.Filled);
        shapes.end();

        batch.begin();
        drawTitle("Configuración");

        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            float baseline = CONFIG_FIRST_BASELINE + i * CONFIG_PITCH;
            boolean isSelected = i == selected;
            Color color = row.danger ? DANGER : (isSelected ? ORANGE : INK);

            font.getData().setScale(LABEL_SCALE * textScale);
            font.setColor(color);
            font.draw(batch, row.label, canvasLeft() + 30f, worldHeight - baseline);

            if (row.value != null && !row.value.isEmpty()) {
                font.getData().setScale(BODY_SCALE * textScale);
                font.setColor(isSelected ? ORANGE : BROWN_TEXT);
                layout.setText(font, row.value);
                font.draw(batch, layout, canvasLeft() + SCREEN_WIDTH - 30f - layout.width,
                        worldHeight - baseline);
            }

            if (isSelected) {
                float cy = baseline - 4.5f;
                float pulse = 2f * (0.5f + 0.5f * (float) Math.sin(time * 5.5f));
                if (spriteDrawer != null) {
                    spriteDrawer.draw(batch, 2, canvasLeft() + 19f - pulse, cy);
                    spriteDrawer.draw(batch, 326, canvasLeft() + SCREEN_WIDTH - 19f + pulse, cy);
                }
            }
        }

        font.getData().setScale(SMALL_SCALE * textScale);
        font.setColor(BROWN_TEXT);
        drawCenteredLine("◀ ▶ cambiar valor    ENTER aceptar", 252f);
        drawSoftkeys(null, "Volver");
        drawToast();
        batch.end();
    }

    // ------------------------------------------------------------------------------------
    // Dibujo: selector de niveles
    // ------------------------------------------------------------------------------------

    private void drawLevelSelect() {
        drawBackground(true);

        batch.begin();
        drawTitle("Elige nivel");

        font.getData().setScale(LABEL_SCALE * textScale);
        for (int i = 0; i < CHAPTER_TABS.length; i++) {
            font.setColor(i == chapter ? ORANGE : BROWN_TEXT);
            float x = chapterTabX(i);
            layout.setText(font, CHAPTER_TABS[i]);
            font.draw(batch, layout, x - layout.width * 0.5f, worldHeight - 72f);
        }

        int[] group = chapterLevels(chapter);
        float rowX = canvasLeft() + 30f;
        for (int i = 0; i < group.length; i++) {
            int index = group[i];
            float baseline = 104f + i * 22f;
            boolean active = index == levelIndex;
            boolean completed = ProgressStore.isCompleted(levels.get(index));
            Color color = active ? ORANGE : INK;

            font.getData().setScale(BODY_SCALE * textScale);
            font.setColor(color);
            String name = String.format(Locale.ROOT, "%02d  ", index + 1) + levelName(index);
            font.draw(batch, name, rowX + 8f, worldHeight - baseline);

            font.getData().setScale(SMALL_SCALE * textScale);
            font.setColor(active ? ORANGE : BROWN_TEXT);
            String best = completed
                    ? ProgressStore.formatTime(ProgressStore.bestTime(levels.get(index)))
                    : "—";
            layout.setText(font, best);
            font.draw(batch, layout, canvasLeft() + SCREEN_WIDTH - 32f - layout.width,
                    worldHeight - baseline);

            if (active) {
                float cy = baseline - 4.5f;
                float pulse = 2f * (0.5f + 0.5f * (float) Math.sin(time * 5.5f));
                if (spriteDrawer != null) {
                    spriteDrawer.draw(batch, 2, canvasLeft() + 16f - pulse, cy);
                    spriteDrawer.draw(batch, 326, canvasLeft() + SCREEN_WIDTH - 16f + pulse, cy);
                }
            }
        }

        font.getData().setScale(SMALL_SCALE * textScale);
        font.setColor(BROWN_TEXT);
        drawCenteredLine("◀ ▶ capítulo    ▲ ▼ nivel    ENTER jugar", 262f);
        drawCenteredLine(ProgressStore.completedCount() + " / " + levels.size() + " completados",
                278f);
        drawSoftkeys(null, "Volver");
        drawToast();
        batch.end();
    }

    private float chapterTabX(int index) {
        return canvasCX() + (index - 1.5f) * 46f;
    }

    // ------------------------------------------------------------------------------------
    // Dibujo: instrucciones
    // ------------------------------------------------------------------------------------

    private static final String[][] INSTRUCTIONS = {
            {
                    "CONTROLES",
                    "",
                    "Mover: ◀ ▶  o  A / D",
                    "Saltar: ESPACIO  o  ▲",
                    "Formas: 1 normal  2 piedra  3 balón",
                    "Cambiar forma: TAB",
                    "Tubo: apunta con ▲ ▼ y dispara",
                    "con ESPACIO",
                    "",
                    "ESC: volver al menú",
                    "F1: aristas de colisión",
                    "F11: pantalla completa"
            },
            {
                    "OBJETIVO",
                    "",
                    "Recoge todos los huevos de cada nivel",
                    "para completarlo.",
                    "",
                    "Sigue las flechas y evita los peligros.",
                    "El agua frena la bola: la piedra se hunde",
                    "y el balón flota.",
                    "",
                    "Los tubos te lanzan a zonas ocultas.",
                    "Completa los 16 niveles y supera tu",
                    "mejor tiempo."
            }
    };

    private void drawInstructions() {
        drawBackground(true);

        batch.begin();
        drawTitle("Instrucciones");

        String[] lines = INSTRUCTIONS[instructionPage];
        float baseline = 78f;
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i];
            if (line.isEmpty()) {
                baseline += 8f;
                continue;
            }
            font.getData().setScale(BODY_SCALE * textScale);
            font.setColor(i == 0 ? ORANGE : INK);
            drawCenteredLine(line, baseline);
            baseline += 16f;
        }

        font.getData().setScale(LABEL_SCALE * textScale);
        font.setColor(instructionPage > 0 ? ORANGE : BROWN_TEXT);
        font.draw(batch, "◀", canvasLeft() + 18f, worldHeight - 264f);
        font.setColor(instructionPage < INSTRUCTIONS.length - 1 ? ORANGE : BROWN_TEXT);
        layout.setText(font, "▶");
        font.draw(batch, layout, canvasLeft() + SCREEN_WIDTH - 18f - layout.width,
                worldHeight - 264f);

        font.getData().setScale(SMALL_SCALE * textScale);
        font.setColor(BROWN_TEXT);
        drawCenteredLine((instructionPage + 1) + " / " + INSTRUCTIONS.length, 264f);
        drawCenteredLine("◀ ▶ cambiar página", 282f);
        drawSoftkeys(null, "Volver");
        batch.end();
    }

    // ------------------------------------------------------------------------------------
    // Dibujo: puntuaciones
    // ------------------------------------------------------------------------------------

    private void drawScores() {
        drawBackground(true);

        batch.begin();
        drawTitle("Puntuaciones");

        font.getData().setScale(SMALL_SCALE * textScale);
        font.setColor(BROWN_TEXT);
        font.draw(batch, "NIVEL", canvasLeft() + 16f, worldHeight - 76f);
        layout.setText(font, "TIEMPO");
        font.draw(batch, layout, canvasLeft() + SCREEN_WIDTH - 18f - layout.width,
                worldHeight - 76f);

        float rowTop = 88f;
        float rowPitch = 12.6f;
        for (int i = 0; i < levels.size(); i++) {
            String level = levels.get(i);
            boolean completed = ProgressStore.isCompleted(level);
            float baseline = rowTop + i * rowPitch;
            font.getData().setScale(SMALL_SCALE * textScale);
            font.setColor(completed ? INK : new Color(0.55f, 0.44f, 0.32f, 1f));
            String name = String.format(Locale.ROOT, "%02d ", i + 1) + levelName(i);
            font.draw(batch, name, canvasLeft() + 16f, worldHeight - baseline);

            font.setColor(completed ? BROWN_TEXT : new Color(0.60f, 0.50f, 0.38f, 1f));
            String time = completed ? ProgressStore.formatTime(ProgressStore.bestTime(level)) : "—";
            layout.setText(font, time);
            font.draw(batch, layout, canvasLeft() + SCREEN_WIDTH - 18f - layout.width,
                    worldHeight - baseline);
        }

        font.getData().setScale(SMALL_SCALE * textScale);
        font.setColor(BROWN_TEXT);
        drawCenteredLine("R: borrar progreso", 292f);
        drawSoftkeys(null, "Volver");
        drawToast();
        batch.end();
    }

    // ------------------------------------------------------------------------------------
    // Dibujo: confirmacion
    // ------------------------------------------------------------------------------------

    private void drawConfirm() {
        drawBackground(true);

        boolean isNew = confirmAction == ConfirmAction.NEW_GAME;
        batch.begin();
        drawTitle(isNew ? "¿Nueva partida?" : "¿Borrar progreso?");

        font.getData().setScale(BODY_SCALE * textScale);
        font.setColor(INK);
        drawCenteredLine(isNew
                ? "Se perderá todo el progreso guardado."
                : "Se borrarán niveles y mejores tiempos.", 104f);
        drawCenteredLine("Esta acción no se puede deshacer.", 124f);

        font.getData().setScale(SOFTKEY_SCALE * textScale);
        font.setColor(confirmChoice == 0 ? ORANGE : BROWN_TEXT);
        layout.setText(font, "No");
        float noX = canvasCX() - layout.width * 0.5f;
        drawOutlinedLayout(layout, noX, SOFTKEY_BASELINE, font.getColor());

        font.setColor(confirmChoice == 1 ? ORANGE : BROWN_TEXT);
        layout.setText(font, "Sí");
        drawOutlinedLayout(layout, canvasLeft() + SCREEN_WIDTH - 14f - layout.width,
                SOFTKEY_BASELINE, font.getColor());
        batch.end();
    }

    // ------------------------------------------------------------------------------------
    // Entrada
    // ------------------------------------------------------------------------------------

    private void handleInput() {
        if (confirmAction != null) {
            handleConfirmInput();
            return;
        }
        for (int key : MENU_KEYS) {
            if (Gdx.input.isKeyJustPressed(key)) {
                handleKey(key);
            }
        }
        if (Gdx.input.justTouched() && viewport != null) {
            pointer.set(Gdx.input.getX(), Gdx.input.getY());
            viewport.unproject(pointer);
            handleClick(pointer.x, worldHeight - pointer.y);
        }
    }

    private void handleKey(int keycode) {
        if (keycode == Input.Keys.M) {
            soundBank.toggleMusicMuted();
            rebuildRows();
            showToast(SoundBank.isMusicMuted() ? "Música silenciada" : "Música activada");
            return;
        }
        if (keycode == Input.Keys.F) {
            soundBank.toggleFxMuted();
            rebuildRows();
            showToast(SoundBank.isFxMuted() ? "Efectos silenciados" : "Efectos activados");
            return;
        }
        if (keycode == Input.Keys.V && mode == Mode.MAIN) {
            openSpriteViewer();
            return;
        }

        switch (mode) {
            case LEVELS:
                handleLevelKey(keycode);
                break;
            case INSTRUCTIONS:
                handleInstructionsKey(keycode);
                break;
            case SCORES:
                handleScoresKey(keycode);
                break;
            case CONFIG:
                handleConfigKey(keycode);
                break;
            case MAIN:
            default:
                handleMainKey(keycode);
                break;
        }
    }

    private void handleMainKey(int keycode) {
        switch (keycode) {
            case Input.Keys.UP:
            case Input.Keys.W:
                moveRow(-1);
                break;
            case Input.Keys.DOWN:
            case Input.Keys.S:
                moveRow(1);
                break;
            case Input.Keys.LEFT:
            case Input.Keys.A:
            case Input.Keys.RIGHT:
            case Input.Keys.D:
                moveRow(keycode == Input.Keys.LEFT || keycode == Input.Keys.A ? -1 : 1);
                break;
            case Input.Keys.ENTER:
            case Input.Keys.SPACE:
            case Input.Keys.NUMPAD_ENTER:
                activateSelectedRow();
                break;
            case Input.Keys.ESCAPE:
                Gdx.app.exit();
                break;
            case Input.Keys.G:
                toggleSprites();
                break;
            default:
                break;
        }
    }

    private void handleConfigKey(int keycode) {
        switch (keycode) {
            case Input.Keys.UP:
            case Input.Keys.W:
                moveRow(-1);
                break;
            case Input.Keys.DOWN:
            case Input.Keys.S:
                moveRow(1);
                break;
            case Input.Keys.LEFT:
            case Input.Keys.A:
            case Input.Keys.RIGHT:
            case Input.Keys.D:
                adjustSelectedRow();
                break;
            case Input.Keys.ENTER:
            case Input.Keys.SPACE:
            case Input.Keys.NUMPAD_ENTER:
                activateSelectedRow();
                break;
            case Input.Keys.ESCAPE:
                backToMain(ROW_CONFIG);
                break;
            case Input.Keys.G:
                toggleSprites();
                break;
            default:
                break;
        }
    }

    private void handleLevelKey(int keycode) {
        switch (keycode) {
            case Input.Keys.UP:
            case Input.Keys.W:
                moveLevel(-1);
                break;
            case Input.Keys.DOWN:
            case Input.Keys.S:
                moveLevel(1);
                break;
            case Input.Keys.LEFT:
            case Input.Keys.A:
                switchChapter(-1);
                break;
            case Input.Keys.RIGHT:
            case Input.Keys.D:
                switchChapter(1);
                break;
            case Input.Keys.PAGE_UP:
                moveLevel(-5);
                break;
            case Input.Keys.PAGE_DOWN:
                moveLevel(5);
                break;
            case Input.Keys.ENTER:
            case Input.Keys.SPACE:
            case Input.Keys.NUMPAD_ENTER:
                startSelectedLevel("teclado");
                break;
            case Input.Keys.ESCAPE:
                backToMain(ROW_LEVELS);
                break;
            default:
                break;
        }
    }

    private void handleInstructionsKey(int keycode) {
        switch (keycode) {
            case Input.Keys.LEFT:
            case Input.Keys.A:
            case Input.Keys.RIGHT:
            case Input.Keys.D:
                instructionPage = 1 - instructionPage;
                break;
            case Input.Keys.ENTER:
            case Input.Keys.SPACE:
            case Input.Keys.NUMPAD_ENTER:
            case Input.Keys.ESCAPE:
                backToMain(ROW_INSTRUCTIONS);
                break;
            default:
                break;
        }
    }

    private void handleScoresKey(int keycode) {
        if (keycode == Input.Keys.R) {
            confirmAction = ConfirmAction.RESET_PROGRESS;
            confirmChoice = 0;
            return;
        }
        switch (keycode) {
            case Input.Keys.ENTER:
            case Input.Keys.SPACE:
            case Input.Keys.NUMPAD_ENTER:
            case Input.Keys.ESCAPE:
                backToMain(ROW_SCORES);
                break;
            default:
                break;
        }
    }

    private void handleConfirmInput() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.LEFT)
                || Gdx.input.isKeyJustPressed(Input.Keys.A)
                || Gdx.input.isKeyJustPressed(Input.Keys.RIGHT)
                || Gdx.input.isKeyJustPressed(Input.Keys.D)) {
            confirmChoice = 1 - confirmChoice;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)
                || Gdx.input.isKeyJustPressed(Input.Keys.SPACE)
                || Gdx.input.isKeyJustPressed(Input.Keys.NUMPAD_ENTER)) {
            activateConfirm();
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            confirmAction = null;
        }
        if (Gdx.input.justTouched() && viewport != null) {
            pointer.set(Gdx.input.getX(), Gdx.input.getY());
            viewport.unproject(pointer);
            float x = pointer.x;
            float topY = worldHeight - pointer.y;
            if (topY >= 296f) {
                if (x < canvasCX()) {
                    confirmChoice = 0;
                    activateConfirm();
                } else {
                    confirmChoice = 1;
                    activateConfirm();
                }
            }
        }
    }

    private void handleClick(float x, float topY) {
        switch (mode) {
            case LEVELS:
                handleLevelClick(x, topY);
                break;
            case INSTRUCTIONS:
                handleInstructionsClick(x, topY);
                break;
            case SCORES:
                if (topY <= 52f || topY >= 300f) {
                    backToMain(ROW_SCORES);
                }
                break;
            case CONFIG:
                handleConfigClick(x, topY);
                break;
            case MAIN:
            default:
                handleMainClick(x, topY);
                break;
        }
    }

    private void handleMainClick(float x, float topY) {
        if (topY >= 300f) {
            if (x >= canvasLeft() + SCREEN_WIDTH - 70f) {
                Gdx.app.exit();
            } else {
                activateSelectedRow();
            }
            return;
        }
        for (int i = 0; i < rows.size(); i++) {
            float baseline = MAIN_FIRST_BASELINE + i * MAIN_PITCH;
            if (topY >= baseline - 14f && topY < baseline + 8f) {
                selected = i;
                activateSelectedRow();
                return;
            }
        }
    }

    private void handleConfigClick(float x, float topY) {
        if (topY >= 300f) {
            backToMain(ROW_CONFIG);
            return;
        }
        for (int i = 0; i < rows.size(); i++) {
            float baseline = CONFIG_FIRST_BASELINE + i * CONFIG_PITCH;
            if (topY >= baseline - 15f && topY < baseline + 10f) {
                selected = i;
                activateSelectedRow();
                return;
            }
        }
    }

    private void handleLevelClick(float x, float topY) {
        if (topY >= 300f) {
            backToMain(ROW_LEVELS);
            return;
        }
        if (topY >= 58f && topY <= 82f) {
            for (int i = 0; i < CHAPTER_TABS.length; i++) {
                float tabX = chapterTabX(i);
                if (x >= tabX - 20f && x <= tabX + 20f) {
                    setChapter(i);
                    return;
                }
            }
            return;
        }
        int[] group = chapterLevels(chapter);
        for (int i = 0; i < group.length; i++) {
            float baseline = 104f + i * 22f;
            if (topY >= baseline - 15f && topY < baseline + 8f
                    && x >= canvasLeft() + 12f && x <= canvasLeft() + SCREEN_WIDTH - 12f) {
                int index = group[i];
                if (levelIndex == index) {
                    startSelectedLevel("ratón");
                } else {
                    levelIndex = index;
                }
                return;
            }
        }
    }

    private void handleInstructionsClick(float x, float topY) {
        if (topY >= 300f) {
            backToMain(ROW_INSTRUCTIONS);
            return;
        }
        if (topY >= 248f && topY <= 276f) {
            if (x <= canvasLeft() + 45f && instructionPage > 0) {
                instructionPage--;
                return;
            }
            if (x >= canvasLeft() + SCREEN_WIDTH - 45f
                    && instructionPage < INSTRUCTIONS.length - 1) {
                instructionPage++;
            }
        }
    }

    // ------------------------------------------------------------------------------------
    // Acciones
    // ------------------------------------------------------------------------------------

    private void moveRow(int delta) {
        if (rows.isEmpty()) {
            return;
        }
        selected = (selected + delta + rows.size()) % rows.size();
    }

    private void moveLevel(int delta) {
        int[] group = chapterLevels(chapter);
        int position = 0;
        for (int i = 0; i < group.length; i++) {
            if (group[i] == levelIndex) {
                position = i;
            }
        }
        position = (position + delta) % group.length;
        if (position < 0) {
            position += group.length;
        }
        levelIndex = group[position];
    }

    private void switchChapter(int delta) {
        setChapter((chapter + delta + 4) % 4);
    }

    private void setChapter(int nextChapter) {
        chapter = Math.max(0, Math.min(3, nextChapter));
        int[] group = chapterLevels(chapter);
        if (group.length > 0 && (levelIndex < group[0] || levelIndex > group[group.length - 1])) {
            levelIndex = group[0];
        }
    }

    private void adjustSelectedRow() {
        if (selected < 0 || selected >= rows.size()) {
            return;
        }
        int id = rows.get(selected).id;
        switch (id) {
            case ROW_MUSIC:
                soundBank.toggleMusicMuted();
                showToast(SoundBank.isMusicMuted() ? "Música silenciada" : "Música activada");
                rebuildRows();
                break;
            case ROW_FX:
                soundBank.toggleFxMuted();
                showToast(SoundBank.isFxMuted() ? "Efectos silenciados" : "Efectos activados");
                rebuildRows();
                break;
            case ROW_SPRITES:
                toggleSprites();
                rebuildRows();
                break;
            case ROW_FULLSCREEN:
                game.toggleFullscreen();
                rebuildRows();
                break;
            default:
                break;
        }
    }

    private void activateSelectedRow() {
        if (selected < 0 || selected >= rows.size()) {
            return;
        }
        int id = rows.get(selected).id;
        switch (id) {
            case ROW_CONTINUE:
                startLevel(ProgressStore.lastLevel(), "continuar");
                break;
            case ROW_NEW_GAME:
                if (ProgressStore.hasProgress()) {
                    confirmAction = ConfirmAction.NEW_GAME;
                    confirmChoice = 0;
                } else {
                    ProgressStore.reset();
                    startFirstLevel();
                }
                break;
            case ROW_LEVELS:
                mode = Mode.LEVELS;
                chapter = chapterOf(levelIndex);
                Gdx.app.log("Menu", "selector de niveles, capitulo " + (chapter + 1));
                break;
            case ROW_INSTRUCTIONS:
                mode = Mode.INSTRUCTIONS;
                instructionPage = 0;
                break;
            case ROW_SCORES:
                mode = Mode.SCORES;
                break;
            case ROW_CONFIG:
                mode = Mode.CONFIG;
                selected = 0;
                rebuildRows();
                selected = 0;
                break;
            case ROW_MUSIC:
            case ROW_FX:
            case ROW_SPRITES:
            case ROW_FULLSCREEN:
                adjustSelectedRow();
                break;
            case ROW_RESET:
                confirmAction = ConfirmAction.RESET_PROGRESS;
                confirmChoice = 0;
                break;
            case ROW_BACK:
                backToMain(ROW_CONFIG);
                break;
            case ROW_EXIT:
                Gdx.app.exit();
                break;
            default:
                break;
        }
    }

    private void activateConfirm() {
        ConfirmAction action = confirmAction;
        confirmAction = null;
        if (action == null || confirmChoice == 0) {
            rebuildRows();
            return;
        }
        if (action == ConfirmAction.RESET_PROGRESS) {
            ProgressStore.reset();
            levelIndex = 0;
            chapter = 0;
            rebuildRows();
            showToast("Progreso borrado");
            if (mode == Mode.SCORES) {
                mode = Mode.MAIN;
                rebuildRows();
                selected = indexOfRow(ROW_SCORES);
                if (selected < 0) {
                    selected = 0;
                }
            }
        } else if (action == ConfirmAction.NEW_GAME) {
            ProgressStore.reset();
            levelIndex = 0;
            chapter = 0;
            startFirstLevel();
        }
    }

    private void backToMain(int rowId) {
        mode = Mode.MAIN;
        rebuildRows();
        selected = indexOfRow(rowId);
        if (selected < 0) {
            selected = 0;
        }
    }

    private void startFirstLevel() {
        if (levels.isEmpty()) {
            return;
        }
        levelIndex = 0;
        startSelectedLevel("nueva partida");
    }

    private void startSelectedLevel(String source) {
        if (levels.isEmpty()) {
            return;
        }
        levelIndex = Math.max(0, Math.min(levels.size() - 1, levelIndex));
        startLevel(levels.get(levelIndex), source);
    }

    private void startLevel(String level, String source) {
        if (starting || level == null) {
            return;
        }
        starting = true;
        int number = LevelCatalog.number(level);
        Gdx.app.log("Menu", "iniciando nivel " + number + ": " + level + " (" + source + ")");
        game.openLevel(level);
    }

    private void openSpriteViewer() {
        if (starting) {
            return;
        }
        starting = true;
        Gdx.app.log("Menu", "abriendo visor de sprites");
        game.openSpriteViewer();
    }

    private void toggleSprites() {
        GraphicsSettings.invalidateHdAvailable();
        if (!GraphicsSettings.isHd()) {
            if (!GraphicsSettings.isHdAvailable()) {
                Gdx.app.error("Menu", "no se puede activar HD: falta assets/"
                        + GraphicsSettings.HD_FOLDER
                        + " o no contiene imagenes; se mantienen los originales");
                showToast("Sprites HD no disponibles");
                return;
            }
            GraphicsSettings.setHd(true);
            showToast("Sprites HD x" + GraphicsSettings.HD_SCALE);
        } else {
            GraphicsSettings.setHd(false);
            showToast("Sprites originales");
        }
        rebuildSpriteDrawer();
    }

    private void showToast(String message) {
        toast = message;
        toastTimer = 2.2f;
    }

    // ------------------------------------------------------------------------------------
    // Utilidades de dibujo y navegacion
    // ------------------------------------------------------------------------------------

    private int[] chapterLevels(int chapterIndex) {
        switch (chapterIndex) {
            case 1:
                return new int[]{5, 6, 7, 8, 9};
            case 2:
                return new int[]{10, 11, 12, 13, 14};
            case 3:
                return new int[]{15};
            case 0:
            default:
                return new int[]{0, 1, 2, 3, 4};
        }
    }

    private int chapterOf(int level) {
        return Math.max(0, Math.min(3, level / 5));
    }

    private String levelName(int index) {
        if (index >= 0 && index < LEVEL_NAMES.length) {
            return LEVEL_NAMES[index];
        }
        if (index >= 0 && index < levels.size()) {
            return levels.get(index).toUpperCase(Locale.ROOT);
        }
        return "";
    }

    private void drawTitle(String title) {
        drawOutlinedCentered(title, 56f, TITLE_SCALE, ORANGE);
    }

    private void drawToast() {
        if (toastTimer > 0f && toast != null) {
            drawOutlinedCentered(toast, 292f, SMALL_SCALE, ORANGE);
        }
    }

    private void drawSoftkeys(String left, String right) {
        if (left != null) {
            drawOutlinedCentered(left, SOFTKEY_BASELINE, SOFTKEY_SCALE, ORANGE);
        }
        if (right != null) {
            drawOutlinedRight(right, canvasLeft() + SCREEN_WIDTH - 4f, SOFTKEY_BASELINE,
                    SOFTKEY_SCALE, ORANGE);
        }
    }

    private float measureOutlinedCentered(String text, float baseline, float scale, Color fill) {
        font.getData().setScale(scale * textScale);
        layout.setText(font, text);
        float x = canvasCX() - layout.width * 0.5f;
        drawOutlinedLayout(layout, x, baseline, fill);
        return layout.width;
    }

    private void drawOutlinedCentered(String text, float baseline, float scale, Color fill) {
        measureOutlinedCentered(text, baseline, scale, fill);
    }

    private void drawOutlinedRight(String text, float rightX, float baseline, float scale,
                                   Color fill) {
        font.getData().setScale(scale * textScale);
        layout.setText(font, text);
        drawOutlinedLayout(layout, rightX - layout.width, baseline, fill);
    }

    private void drawOutlinedLayout(GlyphLayout glyphs, float x, float baseline, Color fill) {
        float y = worldHeight - baseline;
        font.setColor(0f, 0f, 0f, 1f);
        for (int i = 0; i < OUTLINE_X.length; i++) {
            font.draw(batch, glyphs, x + OUTLINE_X[i] * 1.2f, y + OUTLINE_Y[i] * 1.2f);
        }
        font.setColor(fill);
        font.draw(batch, glyphs, x, y);
    }

    private void drawCenteredLine(String text, float baseline) {
        layout.setText(font, text);
        font.draw(batch, layout, canvasCX() - layout.width * 0.5f, worldHeight - baseline);
    }

    private void drawSelectionArrows(float centerX, float rowCenterY, float textWidth) {
        if (spriteDrawer == null) {
            return;
        }
        float pulse = 2f * (0.5f + 0.5f * (float) Math.sin(time * 5.5f));
        float offset = Math.max(54f, textWidth * 0.5f + 14f) + pulse;
        spriteDrawer.draw(batch, 2, centerX - offset, rowCenterY);
        spriteDrawer.draw(batch, 326, centerX + offset, rowCenterY);
    }

    /**
     * Envia una vez las teclas de {@code bounce.menuKeys} (por ejemplo {@code MF} o
     * {@code DOWN,ENTER}) por el mismo despachador que usa el teclado real.
     */
    private void dispatchScriptedKeys() {
        scriptedDone = true;
        String[] parts = scriptedKeys.split(",");
        for (String part : parts) {
            String token = part.trim();
            if (token.isEmpty()) {
                continue;
            }
            int key = token.length() == 1
                    ? Input.Keys.valueOf(token.toUpperCase(Locale.ROOT))
                    : keyByName(token);
            if (key < 0) {
                Gdx.app.log("Menu", "tecla simulada desconocida: " + token);
                continue;
            }
            Gdx.app.log("Menu", "tecla simulada: " + token);
            handleKey(key);
        }
    }

    private static int keyByName(String name) {
        switch (name.toUpperCase(Locale.ROOT)) {
            case "UP":
                return Input.Keys.UP;
            case "DOWN":
                return Input.Keys.DOWN;
            case "LEFT":
                return Input.Keys.LEFT;
            case "RIGHT":
                return Input.Keys.RIGHT;
            case "ENTER":
                return Input.Keys.ENTER;
            case "ESC":
            case "ESCAPE":
                return Input.Keys.ESCAPE;
            default:
                return -1;
        }
    }

    private void syncWorldSize() {
        if (viewport == null) {
            return;
        }
        worldWidth = viewport.getWorldWidth();
        worldHeight = viewport.getWorldHeight();
        if (spriteTransform != null) {
            spriteTransform.resize(worldWidth, worldHeight);
        }
    }

    @Override
    public void resize(int width, int height) {
        if (viewport != null) {
            viewport.update(width, height, true);
            syncWorldSize();
        }
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
        if (spriteDrawer != null) {
            spriteDrawer.dispose();
        }
        if (soundBank != null) {
            soundBank.dispose();
        }
        if (font != null) {
            font.dispose();
        }
        if (batch != null) {
            batch.dispose();
        }
        if (shapes != null) {
            shapes.dispose();
        }
    }
}
