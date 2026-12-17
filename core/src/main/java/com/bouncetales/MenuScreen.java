package com.bouncetales;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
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
 * Menu principal con el aspecto del original (madera, logo, bisagras, esquinas metalicas,
 * etiquetas crema/naranja y flechas verdes) adaptado a pantallas 16:9.
 *
 * <p>El original montaba este menu en {@code h.java} y los estados 17/22/10 de {@code n.java},
 * dibujando el prefab 332 centrado en 240x320 y dos bisagras metalicas a la izquierda. Este
 * port conserva la misma paleta y los sprites del menu ({@code t.png}), pero usa un
 * {@link ExtendViewport} con altura logica 320: en 16:9 el tablero de madera ocupa todo el
 * ancho visible, con el logo a la izquierda y el panel de opciones a la derecha.
 *
 * <p>Las pantallas secundarias (niveles, instrucciones, puntuaciones y configuracion) usan
 * una tarjeta de pergamino ancha con titulo naranja y texto oscuro, como los dialogos del
 * juego original, pero aprovechando el espacio horizontal (dos columnas en puntuaciones,
 * ficha lateral de nivel, etc.).
 */
public final class MenuScreen implements Screen {

    private static final int SCREEN_WIDTH = GameScreen.SCREEN_WIDTH;
    private static final int SCREEN_HEIGHT = GameScreen.SCREEN_HEIGHT;

    // ------------------------------------------------------------------------------------
    // Paleta (la del menu original, con algunos tonos de apoyo)
    // ------------------------------------------------------------------------------------

    private static final Color WOOD = new Color(100 / 255f, 67 / 255f, 48 / 255f, 1f);
    private static final Color WOOD_LIGHT = new Color(168 / 255f, 118 / 255f, 78 / 255f, 1f);
    private static final Color WOOD_DARK = new Color(55 / 255f, 25 / 255f, 9 / 255f, 1f);
    private static final Color WOOD_DEEP = new Color(30 / 255f, 13 / 255f, 5 / 255f, 1f);
    private static final Color WOOD_BG = new Color(24 / 255f, 10 / 255f, 4 / 255f, 1f);
    private static final Color CREAM = new Color(248 / 255f, 232 / 255f, 176 / 255f, 1f);
    private static final Color CREAM_BRIGHT = new Color(1f, 0.96f, 0.84f, 1f);
    private static final Color ORANGE = new Color(1f, 120 / 255f, 0f, 1f);
    private static final Color ORANGE_LIGHT = new Color(1f, 158 / 255f, 54 / 255f, 1f);
    private static final Color ORANGE_DEEP = new Color(214 / 255f, 86 / 255f, 5 / 255f, 1f);
    private static final Color INK = new Color(0.16f, 0.095f, 0.04f, 1f);
    private static final Color BROWN_TEXT = new Color(0.42f, 0.28f, 0.14f, 1f);
    private static final Color BROWN_LIGHT = new Color(0.56f, 0.43f, 0.28f, 1f);
    private static final Color DANGER = new Color(0.72f, 0.15f, 0.06f, 1f);
    private static final Color DANGER_LIGHT = new Color(0.84f, 0.30f, 0.16f, 1f);
    private static final Color DANGER_DEEP = new Color(0.62f, 0.11f, 0.04f, 1f);
    private static final Color GREEN = new Color(0.40f, 0.70f, 0.12f, 1f);
    private static final Color GREEN_DEEP = new Color(0.30f, 0.56f, 0.08f, 1f);
    private static final Color BLACK = new Color(0f, 0f, 0f, 1f);
    private static final Color WHITE = new Color(1f, 1f, 1f, 1f);

    // ------------------------------------------------------------------------------------
    // Escalas logicas de texto (multiplican la base de FontManager, arial-15 equivalente)
    // ------------------------------------------------------------------------------------

    private static final float TITLE_SIZE = 1.40f;
    private static final float ROW_SIZE = 1.02f;
    private static final float SUBHEAD_SIZE = 0.62f;
    private static final float BODY_SIZE = 0.68f;
    private static final float SMALL_SIZE = 0.58f;
    private static final float HINT_KEY_SIZE = 0.62f;
    private static final float HINT_LABEL_SIZE = 0.68f;

    private static final float TOAST_DURATION = 2.2f;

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

    private static final String[] CHAPTER_TABS = {"1", "2", "3", "EXTRA"};
    private static final String[] LEVEL_NAMES = {
            "Mañana con niebla", "A la caza de colores", "Ya casi está", "Último viaje",
            "Amigos antipáticos", "Buscando respuestas", "Bumpy Cracks", "En las minas",
            "Un camino sombrío", "Estruendo", "Atrapado", "Circo siniestro",
            "Camino secreto", "Túnel de los tesoros", "Feria fantástica", "Nivel extra"
    };

    // Contenido de la pantalla de instrucciones (dos paginas).
    private static final String[][] CONTROL_ROWS = {
            {"A / D", "Moverse"},
            {"ESPACIO", "Saltar"},
            {"1 \u00b7 2 \u00b7 3", "Normal, piedra, bal\u00f3n"},
            {"TAB", "Cambiar de forma"},
            {"ESPACIO", "Tubo: apunta y dispara"},
            {"ESC", "Volver al men\u00fa"},
            {"F1", "Aristas de colisi\u00f3n"},
            {"F11", "Pantalla completa"}
    };
    private static final String[] OBJECTIVE_LINES = {
            "Recoge todos los huevos de cada nivel para completarlo.",
            "Sigue las flechas y evita los peligros.",
            "El agua frena la bola: la piedra se hunde y el bal\u00f3n flota.",
            "Los tubos te lanzan a zonas ocultas.",
            "Completa los 16 niveles y supera tu mejor tiempo."
    };
    private static final int INSTRUCTION_PAGES = 2;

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

    private static final class Hint {
        final String key;
        final String label;

        Hint(String key, String label) {
            this.key = key;
            this.label = label;
        }
    }

    private static final Hint[] FOOTER_MAIN_LEFT = {new Hint("ENTER", "Aceptar")};
    private static final Hint[] FOOTER_MAIN_RIGHT = {new Hint("ESC", "Salir")};

    private static final Hint[] FOOTER_CONFIG_LEFT = {
            new Hint("A / D", "Cambiar"), new Hint("ENTER", "Aceptar")
    };
    private static final Hint[] FOOTER_CONFIG_RIGHT = {new Hint("ESC", "Volver")};

    private static final Hint[] FOOTER_LEVELS_LEFT = {
            new Hint("A / D", "Cap\u00edtulo"), new Hint("W / S", "Nivel")
    };
    private static final Hint[] FOOTER_LEVELS_RIGHT = {
            new Hint("ENTER", "Jugar"), new Hint("ESC", "Volver")
    };

    private static final Hint[] FOOTER_INSTRUCTIONS_LEFT = {
            new Hint("A / D", "P\u00e1gina")
    };
    private static final Hint[] FOOTER_INSTRUCTIONS_RIGHT = {new Hint("ESC", "Volver")};

    private static final Hint[] FOOTER_SCORES_LEFT = {new Hint("R", "Borrar progreso")};
    private static final Hint[] FOOTER_SCORES_RIGHT = {new Hint("ESC", "Volver")};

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
    private GlyphLayout layout;
    private SoundBank soundBank;

    // Fuentes (outlined = contorno y sombra horneados en el glifo)
    private BitmapFont titleFont;
    private float titleBase;
    private BitmapFont displayFont;
    private float displayBase;
    private BitmapFont bodyBoldFont;
    private float bodyBoldBase;
    private BitmapFont bodyFont;
    private float bodyBase;

    private SpriteBank spriteBank;
    private SpriteDrawer spriteDrawer;
    private ScreenTransform spriteTransform;

    // Texturas procedurales del menu (madera, brillo y pergamino)
    private Texture woodTexture;
    private Texture glowTexture;
    private Texture parchmentTexture;

    // Geometria calculada (coordenadas en Y hacia abajo, como el original)
    private float boardLeft;
    private float boardTop;
    private float boardRight;
    private float boardBottom;
    private float boardW;
    private float boardH;
    private float footerTop;

    private float cardX;
    private float cardTop;
    private float cardW;
    private float cardH;
    private float cardRight;
    private float cardBottom;

    // Menu principal
    private float mainLogoCx;
    private float mainLogoCy;
    private float mainLogoScale;
    private float mainPlaqueTop;
    private float mainPlaqueW;
    private float mainPlaqueH;
    private float mainBarTop;
    private float mainBarH;
    private float mainPanelX;
    private float mainPanelTop;
    private float mainPanelW;
    private float mainPanelH;
    private float mainPanelBottom;
    private float mainRowX;
    private float mainRowW;
    private float mainRowH;
    private float mainRowPitch;
    private float mainRowFirstTop;
    private float mainLogoColW;

    // Configuracion
    private float configX;
    private float configW;
    private float configRowH;
    private float configGap;
    private float configFirstTop;

    // Selector de niveles
    private static final float LEVEL_TAB_W = 68f;
    private static final float LEVEL_TAB_GAP = 10f;
    private static final float LEVEL_TAB_H = 22f;
    private static final float LEVEL_ROW_H = 27f;
    private static final float LEVEL_ROW_GAP = 5f;
    private float levelTabsLeft;
    private float levelTabTop;
    private float levelListX;
    private float levelListW;
    private float levelListTop;
    private float levelListPitch;
    private float levelDetailX;
    private float levelDetailW;
    private float levelDetailTop;
    private float levelDetailH;

    // Instrucciones
    private float instrNavTop;
    private float instrNavSize;
    private float instrPrevX;
    private float instrNextX;

    // Dialogo de confirmacion
    private float dlgX;
    private float dlgTop;
    private float dlgW;
    private float dlgH;
    private float btnNoX;
    private float btnSiX;
    private float btnTop;
    private float btnW;
    private float btnH;

    private final Color colorTmp = new Color();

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
        // Altura logica 320 y ancho extendido: en 16:9 el mundo mide ~568.9 x 320 y el
        // tablero de madera llena toda la ventana sin bandas negras.
        viewport = new ExtendViewport(SCREEN_WIDTH, SCREEN_HEIGHT, camera);
        batch = new SpriteBatch();
        shapes = new ShapeRenderer();
        layout = new GlyphLayout();

        FontManager.UiFont title = FontManager.createTitleFont();
        FontManager.UiFont display = FontManager.createDisplayFont();
        FontManager.UiFont bold = FontManager.createUiBoldFont();
        FontManager.UiFont body = FontManager.createUiFont();
        titleFont = title.font;
        titleBase = title.baseScale;
        displayFont = display.font;
        displayBase = display.baseScale;
        bodyBoldFont = bold.font;
        bodyBoldBase = bold.baseScale;
        bodyFont = body.font;
        bodyBase = body.baseScale;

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

        woodTexture = createWoodTexture();
        glowTexture = createGlowTexture();
        parchmentTexture = createParchmentTexture();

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
        // Los sprites del menu (logo, flechas, herrajes) se escalan con suavidad.
        spriteDrawer.setSmoothFilter(true);
    }

    // ------------------------------------------------------------------------------------
    // Construccion de filas y geometria
    // ------------------------------------------------------------------------------------

    private void rebuildRows() {
        int wanted = (selected >= 0 && selected < rows.size()) ? rows.get(selected).id : -1;
        rows.clear();

        if (mode == Mode.CONFIG) {
            rows.add(new Row(ROW_MUSIC, "M\u00fasica",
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
            rows.add(new Row(ROW_CONFIG, "Configuraci\u00f3n", "", false));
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

    private void computeBoardLayout() {
        boardLeft = 14f;
        boardTop = 12f;
        boardRight = worldWidth - 14f;
        boardBottom = worldHeight - 12f;
        boardW = Math.max(1f, boardRight - boardLeft);
        boardH = Math.max(1f, boardBottom - boardTop);
        footerTop = boardBottom - 24f;

        cardW = Math.max(200f, Math.min(boardW - 56f, 484f));
        cardX = (worldWidth - cardW) * 0.5f;
        cardRight = cardX + cardW;
        cardH = Math.max(180f, Math.min(252f, footerTop - 32f));
        cardBottom = footerTop - 8f;
        cardTop = cardBottom - cardH;
    }

    private void computeMainLayout() {
        float safeLeft = boardLeft + 36f;
        float safeRight = boardRight - 36f;
        float rawW = Math.max(140f, safeRight - safeLeft);
        float contentW = Math.min(470f, rawW);
        if (rawW > contentW) {
            // En pantallas ultrapanoramicas se centra la composicion.
            float shift = (rawW - contentW) * 0.5f;
            safeLeft += shift;
            safeRight -= shift;
        }
        int n = Math.max(1, rows.size());
        mainPanelTop = boardTop + 16f;
        mainPanelBottom = footerTop - 2f;

        if (contentW < 330f) {
            // Disposicion apilada para ventanas estrechas (4:3 o similares): logo arriba
            // y panel de opciones debajo.
            float logoW = Math.min(170f, contentW * 0.45f);
            mainLogoColW = logoW;
            mainLogoCx = worldWidth * 0.5f;
            mainLogoScale = Math.max(0.72f, Math.min(1.15f, (logoW - 4f) / 104f));
            float logoH = 79f * mainLogoScale;
            mainLogoCy = boardTop + 8f + logoH * 0.5f;
            mainPlaqueW = Math.max(120f, Math.min(150f, contentW - 30f));
            mainPlaqueH = 20f;
            mainPlaqueTop = boardTop + 8f + logoH + 3f;
            mainBarTop = mainPlaqueTop + mainPlaqueH + 3f;
            mainBarH = 4f;
            float panelTopLimit = mainBarTop + mainBarH + 5f;

            mainPanelX = safeLeft;
            mainPanelW = contentW;
            float padX = 12f;
            mainRowX = mainPanelX + padX;
            mainRowW = Math.max(80f, mainPanelW - padX * 2f);

            float avail = Math.max(20f, mainPanelBottom - panelTopLimit - 10f);
            float gapY = 3f;
            float rowH = Math.min(21f, (avail - (n - 1) * gapY) / n);
            if (rowH < 15f) {
                gapY = 1.5f;
                rowH = Math.min(21f, (avail - (n - 1) * gapY) / n);
            }
            mainRowH = Math.max(10f, rowH);
            mainRowPitch = mainRowH + gapY;
            float total = n * mainRowH + (n - 1) * gapY;
            mainPanelH = total + 10f;
            mainPanelTop = mainPanelBottom - mainPanelH;
            mainRowFirstTop = mainPanelTop + 5f;
            return;
        }

        float logoW = Math.min(205f, contentW * 0.43f);
        float gap = 20f;
        float panelW = Math.max(120f, contentW - logoW - gap);

        mainLogoColW = logoW;
        mainLogoCx = safeLeft + logoW * 0.5f;
        mainPanelX = safeLeft + logoW + gap;
        mainPanelW = panelW;
        mainPanelH = Math.max(120f, mainPanelBottom - mainPanelTop);

        float padX = 22f;
        mainRowX = mainPanelX + padX;
        mainRowW = Math.max(80f, mainPanelW - padX * 2f);
        mainRowH = 30f;
        float gapY = 5f;
        mainRowPitch = mainRowH + gapY;
        float total = n * mainRowH + (n - 1) * gapY;
        mainRowFirstTop = mainPanelTop + Math.max(6f, (mainPanelH - total) * 0.5f);

        mainLogoScale = Math.max(1.25f, Math.min(2.0f, (logoW - 6f) / 104f));
        mainLogoCy = boardTop + 116f;
        mainPlaqueTop = mainLogoCy + 79f * mainLogoScale * 0.5f + 8f;
        mainPlaqueW = Math.max(140f, Math.min(190f, logoW - 6f));
        mainPlaqueH = 26f;
        mainBarTop = mainPlaqueTop + mainPlaqueH + 6f;
        mainBarH = 5f;
    }

    private void computeConfigLayout() {
        configX = cardX + 42f;
        configW = cardW - 84f;
        configRowH = 27f;
        configGap = 4.5f;
        configFirstTop = cardTop + 56f;
    }

    private void computeLevelLayout() {
        float tabsW = CHAPTER_TABS.length * LEVEL_TAB_W + (CHAPTER_TABS.length - 1) * LEVEL_TAB_GAP;
        levelTabsLeft = (worldWidth - tabsW) * 0.5f;
        levelTabTop = cardTop + 46f;

        levelListX = cardX + 30f;
        levelListW = Math.min(232f, (cardW - 78f) * 0.54f);
        levelListTop = cardTop + 74f;
        levelListPitch = LEVEL_ROW_H + LEVEL_ROW_GAP;

        levelDetailX = levelListX + levelListW + 24f;
        levelDetailW = cardRight - 30f - levelDetailX;
        levelDetailTop = levelListTop;
        levelDetailH = 156f;
    }

    private void computeInstructionsLayout() {
        instrNavSize = 24f;
        instrNavTop = cardBottom - 32f;
        instrPrevX = cardX + 26f;
        instrNextX = cardRight - 26f - instrNavSize;
    }

    private void computeConfirmLayout() {
        dlgW = Math.min(320f, cardW - 24f);
        dlgH = 150f;
        dlgX = (worldWidth - dlgW) * 0.5f;
        float availTop = boardTop + 10f;
        float availBottom = footerTop - 10f;
        dlgTop = availTop + Math.max(0f, (availBottom - availTop - dlgH) * 0.5f);
        btnW = 100f;
        btnH = 27f;
        btnTop = dlgTop + dlgH - 50f;
        float total = btnW * 2f + 16f;
        btnNoX = worldWidth * 0.5f - total * 0.5f;
        btnSiX = btnNoX + btnW + 16f;
    }

    // ------------------------------------------------------------------------------------
    // Bucle principal
    // ------------------------------------------------------------------------------------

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

        ScreenUtils.clear(0.08f, 0.035f, 0.015f, 1f);
        viewport.apply();
        camera.update();
        batch.setProjectionMatrix(camera.combined);
        shapes.setProjectionMatrix(camera.combined);
        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);

        computeBoardLayout();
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
        } else if (toastTimer > 0f && toast != null) {
            drawToast();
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
    // Texturas procedurales
    // ------------------------------------------------------------------------------------

    private static Texture createWoodTexture() {
        int w = 512;
        int h = 288;
        Pixmap pm = new Pixmap(w, h, Pixmap.Format.RGBA8888);
        float[] bounds = {0f, 0.17f, 0.35f, 0.52f, 0.69f, 0.86f, 1f};
        float[] tone = {1.00f, 1.06f, 0.94f, 1.04f, 0.97f, 1.05f};
        float[] knotsX = {0.11f, 0.28f, 0.46f, 0.61f, 0.78f, 0.93f};
        float[] knotsY = {0.28f, 0.72f, 0.41f, 0.20f, 0.78f, 0.55f};
        float[] knotsR = {24f, 19f, 17f, 21f, 22f, 15f};

        for (int y = 0; y < h; y++) {
            float ny = (y + 0.5f) / h * 2f - 1f;
            for (int x = 0; x < w; x++) {
                float nx = (x + 0.5f) / w * 2f - 1f;
                float u = (x + 0.5f) / w;
                int plank = 0;
                while (plank < bounds.length - 2 && u >= bounds[plank + 1]) {
                    plank++;
                }
                float t = (u - bounds[plank]) / (bounds[plank + 1] - bounds[plank]);

                float grain = (float) (Math.sin(t * 34f + Math.sin(y * 0.045f) * 2.1f
                        + plank * 1.7f) * 0.55f
                        + Math.sin(t * 82f + Math.sin(y * 0.021f + plank) * 2.6f) * 0.30f
                        + Math.sin(y * 0.11f + t * 8f) * 0.15f);
                float r = 101f * tone[plank] + grain * 10f;
                float g = 66f * tone[plank] + grain * 7f;
                float b = 47f * tone[plank] + grain * 4.5f;

                for (int k = 0; k < knotsX.length; k++) {
                    float dx = x - knotsX[k] * w;
                    float dy = (y - knotsY[k] * h) * 1.9f;
                    float d = (float) Math.sqrt(dx * dx + dy * dy);
                    float rad = knotsR[k];
                    if (d < rad * 2.4f) {
                        float env = (float) Math.exp(-d / (rad * 1.1f));
                        float ring = (float) Math.sin(d * 0.55f) * env;
                        r -= env * 30f + ring * 5f;
                        g -= env * 21f + ring * 3.5f;
                        b -= env * 15f + ring * 2.5f;
                    }
                }

                float distPx = Math.min(Math.abs(u - bounds[plank]) * w,
                        Math.abs(bounds[plank + 1] - u) * w);
                if (distPx < 1.3f) {
                    r *= 0.56f;
                    g *= 0.56f;
                    b *= 0.56f;
                } else if (distPx < 2.7f) {
                    r *= 1.07f;
                    g *= 1.055f;
                    b *= 1.04f;
                }

                float light = 1.04f - 0.06f * ny;
                float edge = Math.max(Math.abs(nx), Math.abs(ny));
                float edgeT = Math.max(0f, (edge - 0.72f) / 0.28f);
                light -= 0.26f * edgeT * edgeT;
                float noise = (hash(x, y) - 0.5f) * 5f;
                r = clamp255(r * light + noise);
                g = clamp255(g * light + noise);
                b = clamp255(b * light + noise * 0.8f);

                pm.drawPixel(x, y, packRgba((int) r, (int) g, (int) b, 255));
            }
        }
        return textureFromPixmap(pm);
    }

    private static Texture createGlowTexture() {
        int size = 128;
        Pixmap pm = new Pixmap(size, size, Pixmap.Format.RGBA8888);
        for (int y = 0; y < size; y++) {
            float dy = (y + 0.5f) / size * 2f - 1f;
            for (int x = 0; x < size; x++) {
                float dx = (x + 0.5f) / size * 2f - 1f;
                float d = Math.min(1f, (float) Math.sqrt(dx * dx + dy * dy));
                float a = 1f - d;
                a = a * a * (3f - 2f * a);
                pm.drawPixel(x, y, packRgba(255, 255, 255, (int) (a * 255f)));
            }
        }
        return textureFromPixmap(pm);
    }

    private static Texture createParchmentTexture() {
        int w = 256;
        int h = 136;
        float radius = 10f;
        Pixmap pm = new Pixmap(w, h, Pixmap.Format.RGBA8888);
        for (int y = 0; y < h; y++) {
            float fy = y + 0.5f;
            float t = fy / h;
            for (int x = 0; x < w; x++) {
                float fx = x + 0.5f;
                float px = Math.min(fx, w - fx);
                float py = Math.min(fy, h - fy);
                float alpha = 1f;
                if (px < radius && py < radius) {
                    float ddx = radius - px;
                    float ddy = radius - py;
                    float d = (float) Math.sqrt(ddx * ddx + ddy * ddy);
                    alpha = Math.max(0f, Math.min(1f, radius - d + 0.5f));
                }

                float r = 247f + (233f - 247f) * t;
                float g = 233f + (214f - 233f) * t;
                float b = 191f + (161f - 191f) * t;
                float fiber = (float) (Math.sin(y * 0.55f + Math.sin(x * 0.06f) * 2.0f) * 0.5f
                        + Math.sin(y * 1.4f + x * 0.02f) * 0.35f);
                r += fiber * 2.0f;
                g += fiber * 1.8f;
                b += fiber * 1.2f;
                float noise = (hash(x + 31, y + 17) - 0.5f) * 5f;
                r += noise;
                g += noise;
                b += noise * 0.8f;

                float edgeDist = Math.min(px, py);
                float edge = Math.max(0f, 1f - edgeDist / 14f);
                r -= edge * 10f;
                g -= edge * 10f;
                b -= edge * 12f;

                pm.drawPixel(x, y, packRgba((int) clamp255(r), (int) clamp255(g),
                        (int) clamp255(b), (int) (alpha * 255f)));
            }
        }
        return textureFromPixmap(pm);
    }

    private static Texture textureFromPixmap(Pixmap pm) {
        Texture texture = new Texture(pm);
        texture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        pm.dispose();
        return texture;
    }

    private static float hash(int x, int y) {
        int n = x * 374761393 + y * 668265263;
        n = (n ^ (n >>> 13)) * 1274126177;
        n = n ^ (n >>> 16);
        return (n & 0x7fffffff) / (float) Integer.MAX_VALUE;
    }

    private static float clamp255(float v) {
        return Math.max(0f, Math.min(255f, v));
    }

    private static int packRgba(int r, int g, int b, int a) {
        return (r << 24) | (g << 16) | (b << 8) | a;
    }

    // ------------------------------------------------------------------------------------
    // Utilidades de dibujo
    // ------------------------------------------------------------------------------------

    private float glY(float top) {
        return worldHeight - top;
    }

    private Color withA(Color base, float alpha) {
        colorTmp.set(base.r, base.g, base.b, alpha);
        return colorTmp;
    }

    /**
     * Inicia un lote de formas reactivando la mezcla alfa: {@link SpriteBatch#end()} desactiva
     * GL_BLEND, asi que sin esto los colores semitransparentes de las formas saldrian opacos.
     */
    private void beginShapes() {
        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        shapes.begin(ShapeType.Filled);
    }

    /** Marca de verificacion dibujada con formas (las fuentes no traen el glifo ✓). */
    private void drawCheckMark(float cx, float centerTop, float size, float thickness, Color color) {
        float cy = glY(centerTop);
        float x0 = cx - size * 0.55f;
        float y0 = cy + size * 0.05f;
        float x1 = cx - size * 0.12f;
        float y1 = cy - size * 0.42f;
        float x2 = cx + size * 0.60f;
        float y2 = cy + size * 0.50f;
        shapes.setColor(color);
        shapes.rectLine(x0, y0, x1, y1, thickness);
        shapes.rectLine(x1, y1, x2, y2, thickness);
        float r = thickness * 0.5f;
        shapes.circle(x0, y0, r, 8);
        shapes.circle(x1, y1, r, 8);
        shapes.circle(x2, y2, r, 8);
    }

    private void rectTop(float x, float top, float w, float h, Color color) {
        shapes.setColor(color);
        shapes.rect(x, worldHeight - top - h, w, h);
    }

    private void lineTop(float x1, float top1, float x2, float top2, float thickness, Color color) {
        shapes.setColor(color);
        shapes.rectLine(x1, worldHeight - top1, x2, worldHeight - top2, thickness);
    }

    private void strokeRectTop(float x, float top, float w, float h, float thickness, Color color) {
        shapes.setColor(color);
        float bottom = worldHeight - top - h;
        shapes.rect(x, worldHeight - top - thickness, w, thickness);
        shapes.rect(x, bottom, w, thickness);
        shapes.rect(x, bottom, thickness, h);
        shapes.rect(x + w - thickness, bottom, thickness, h);
    }

    /**
     * Rectangulo redondeado sin solapes internos (los rectangulos y las esquinas son
     * disjuntos), de modo que los colores con alfa no se oscurecen en las uniones.
     */
    private void fillRoundRectTop(float x, float top, float w, float h, float radius, Color color) {
        float r = Math.min(radius, Math.min(w, h) * 0.5f);
        if (r <= 0f) {
            rectTop(x, top, w, h, color);
            return;
        }
        shapes.setColor(color);
        float bottom = worldHeight - top - h;
        // Columna central y franjas laterales.
        shapes.rect(x + r, bottom, w - 2f * r, h);
        shapes.rect(x, bottom + r, r, h - 2f * r);
        shapes.rect(x + w - r, bottom + r, r, h - 2f * r);
        // Esquinas: cuartos de circulo en abanico.
        int seg = 8;
        fillQuarterCircle(x + w - r, bottom + h - r, r, 0f, (float) Math.PI * 0.5f, seg);
        fillQuarterCircle(x + r, bottom + h - r, r, (float) Math.PI * 0.5f, (float) Math.PI, seg);
        fillQuarterCircle(x + r, bottom + r, r, (float) Math.PI, (float) Math.PI * 1.5f, seg);
        fillQuarterCircle(x + w - r, bottom + r, r, (float) Math.PI * 1.5f,
                (float) Math.PI * 2f, seg);
    }

    private void fillQuarterCircle(float cx, float cy, float r, float a0, float a1, int segments) {
        float px = cx + (float) Math.cos(a0) * r;
        float py = cy + (float) Math.sin(a0) * r;
        for (int i = 1; i <= segments; i++) {
            float a = a0 + (a1 - a0) * i / segments;
            float nx = cx + (float) Math.cos(a) * r;
            float ny = cy + (float) Math.sin(a) * r;
            shapes.triangle(cx, cy, px, py, nx, ny);
            px = nx;
            py = ny;
        }
    }

    private void fillRoundGradientTop(float x, float top, float w, float h, float radius,
                                      Color topColor, Color bottomColor) {
        float r = Math.min(radius, Math.min(w, h) * 0.5f);
        int strips = Math.max(8, Math.min(48, (int) Math.ceil(h)));
        for (int i = 0; i < strips; i++) {
            float t0 = i / (float) strips;
            float t1 = (i + 1) / (float) strips;
            float ya = top + h * t0;
            float yb = top + h * t1;
            float mid = (ya + yb) * 0.5f - top;
            float inset = 0f;
            if (mid < r) {
                float d = r - mid;
                inset = r - (float) Math.sqrt(Math.max(0f, r * r - d * d));
            } else if (h - mid < r) {
                float d = r - (h - mid);
                inset = r - (float) Math.sqrt(Math.max(0f, r * r - d * d));
            }
            float t = (t0 + t1) * 0.5f;
            shapes.setColor(
                    topColor.r + (bottomColor.r - topColor.r) * t,
                    topColor.g + (bottomColor.g - topColor.g) * t,
                    topColor.b + (bottomColor.b - topColor.b) * t,
                    topColor.a + (bottomColor.a - topColor.a) * t);
            shapes.rect(x + inset, worldHeight - yb, w - 2f * inset, yb - ya);
        }
    }

    private void strokeRoundRectTop(float x, float top, float w, float h, float radius,
                                    float thickness, Color color) {
        float r = Math.min(radius, Math.min(w, h) * 0.5f);
        shapes.setColor(color);
        float x0 = x;
        float x1 = x + w;
        float yTop = worldHeight - top;
        float yBot = worldHeight - top - h;
        shapes.rectLine(x0 + r, yTop, x1 - r, yTop, thickness);
        shapes.rectLine(x0 + r, yBot, x1 - r, yBot, thickness);
        shapes.rectLine(x0, yTop - r, x0, yBot + r, thickness);
        shapes.rectLine(x1, yTop - r, x1, yBot + r, thickness);
        int seg = 6;
        arcStroke(x0 + r, yTop - r, r, (float) Math.PI * 0.5f, (float) Math.PI, seg, thickness);
        arcStroke(x1 - r, yTop - r, r, 0f, (float) Math.PI * 0.5f, seg, thickness);
        arcStroke(x0 + r, yBot + r, r, (float) Math.PI, (float) Math.PI * 1.5f, seg, thickness);
        arcStroke(x1 - r, yBot + r, r, (float) Math.PI * 1.5f, (float) Math.PI * 2f, seg, thickness);
    }

    private void arcStroke(float cx, float cy, float r, float a0, float a1, int segments,
                           float thickness) {
        float px = cx + (float) Math.cos(a0) * r;
        float py = cy + (float) Math.sin(a0) * r;
        for (int i = 1; i <= segments; i++) {
            float a = a0 + (a1 - a0) * i / segments;
            float nx = cx + (float) Math.cos(a) * r;
            float ny = cy + (float) Math.sin(a) * r;
            shapes.rectLine(px, py, nx, ny, thickness);
            px = nx;
            py = ny;
        }
    }

    private void diamondTop(float centerX, float top, float half, Color color) {
        shapes.setColor(color);
        float cy = worldHeight - top;
        shapes.triangle(centerX, cy + half, centerX + half, cy, centerX, cy - half);
        shapes.triangle(centerX, cy + half, centerX - half, cy, centerX, cy - half);
    }

    private float textWidth(BitmapFont font, float actualScale, String text) {
        font.getData().setScale(actualScale);
        layout.setText(font, text);
        return layout.width;
    }

    private void text(BitmapFont font, float actualScale, Color color, String value,
                      float x, float baselineTop) {
        font.getData().setScale(actualScale);
        font.setColor(color);
        // BitmapFont.draw coloca el texto desde la parte superior de la linea; se suma el
        // ascendente para que baselineTop sea la linea base (fondo de las mayusculas).
        font.draw(batch, value, x, worldHeight - baselineTop + font.getAscent());
    }

    private void textCentered(BitmapFont font, float actualScale, Color color, String value,
                              float centerX, float baselineTop) {
        float w = textWidth(font, actualScale, value);
        text(font, actualScale, color, value, centerX - w * 0.5f, baselineTop);
    }

    private void textRight(BitmapFont font, float actualScale, Color color, String value,
                           float rightX, float baselineTop) {
        float w = textWidth(font, actualScale, value);
        text(font, actualScale, color, value, rightX - w, baselineTop);
    }

    private List<String> wrapLines(BitmapFont font, float actualScale, String value,
                                   float maxWidth) {
        font.getData().setScale(actualScale);
        List<String> lines = new ArrayList<>();
        String[] words = value.split(" ");
        StringBuilder line = new StringBuilder();
        for (String word : words) {
            String candidate = line.length() == 0 ? word : line + " " + word;
            layout.setText(font, candidate);
            if (layout.width > maxWidth && line.length() > 0) {
                lines.add(line.toString());
                line.setLength(0);
                line.append(word);
            } else {
                line.setLength(0);
                line.append(candidate);
            }
        }
        if (line.length() > 0) {
            lines.add(line.toString());
        }
        return lines;
    }

    private float drawWrapped(BitmapFont font, float actualScale, Color color, String value,
                              float x, float firstBaseline, float maxWidth, float pitch) {
        List<String> lines = wrapLines(font, actualScale, value, maxWidth);
        float y = firstBaseline;
        for (String line : lines) {
            text(font, actualScale, color, line, x, y);
            y += pitch;
        }
        return y - pitch;
    }

    private float drawWrappedCentered(BitmapFont font, float actualScale, Color color,
                                      String value, float centerX, float firstBaseline,
                                      float maxWidth, float pitch) {
        List<String> lines = wrapLines(font, actualScale, value, maxWidth);
        float y = firstBaseline;
        for (String line : lines) {
            textCentered(font, actualScale, color, line, centerX, y);
            y += pitch;
        }
        return y - pitch;
    }

    // ------------------------------------------------------------------------------------
    // Fondo: tablero de madera, marco, esquinas metalicas y bisagras
    // ------------------------------------------------------------------------------------

    private void drawBoardBackground() {
        beginShapes();
        shapes.setColor(WOOD_BG);
        shapes.rect(0f, 0f, worldWidth, worldHeight);
        shapes.end();

        batch.begin();
        batch.setColor(WHITE);
        batch.draw(woodTexture, boardLeft, glY(boardBottom), boardW, boardH);
        batch.end();

        beginShapes();
        strokeRectTop(boardLeft, boardTop, boardW, boardH, 3f, WOOD_DARK);
        strokeRectTop(boardLeft + 3.5f, boardTop + 3.5f, boardW - 7f, boardH - 7f, 1f,
                withA(WOOD_LIGHT, 0.35f));
        rectTop(boardLeft + 5f, boardTop + 5f, boardW - 10f, 1f, withA(CREAM, 0.10f));
        // Franja inferior para las pistas de teclas.
        shapes.setColor(0.105f, 0.043f, 0.016f, 0.62f);
        shapes.rect(boardLeft + 4f, glY(boardBottom - 4f), boardW - 8f,
                (boardBottom - 4f) - footerTop);
        rectTop(boardLeft + 4f, footerTop, boardW - 8f, 1f, withA(CREAM, 0.16f));
        shapes.end();

        batch.begin();
        batch.setColor(WHITE);
        float cornerScale = 1.0f;
        float cornerW = 67f * cornerScale;
        float cornerH = 69f * cornerScale;
        drawCorner(12, boardLeft + 1f, boardTop + 1f, cornerScale, -1f, -1f);
        drawCorner(12, boardRight - 1f - cornerW, boardTop + 1f, cornerScale, 1f, -1f);
        drawCorner(12, boardLeft + 1f, boardBottom - 1f - cornerH, cornerScale, -1f, 1f);
        drawCorner(12, boardRight - 1f - cornerW, boardBottom - 1f - cornerH, cornerScale, 1f, 1f);

        float hingeScale = 0.78f;
        float hingeXLeft = boardLeft + 24f;
        float hingeXRight = boardRight - 24f;
        float hingeYTop = boardTop + 76f;
        float hingeYBottom = boardBottom - 76f;
        spriteDrawer.drawCentered(batch, 15, hingeXLeft, hingeYTop, hingeScale, hingeScale);
        spriteDrawer.drawCentered(batch, 15, hingeXLeft, hingeYBottom, hingeScale, hingeScale);
        spriteDrawer.drawCentered(batch, 15, hingeXRight, hingeYTop, -hingeScale, hingeScale);
        spriteDrawer.drawCentered(batch, 15, hingeXRight, hingeYBottom, -hingeScale, hingeScale);
        batch.setColor(WHITE);
        batch.end();
    }

    private void drawCorner(int spriteId, float left, float top, float scale,
                            float flipX, float flipY) {
        float w = 67f * scale;
        float h = 69f * scale;
        spriteDrawer.drawCentered(batch, spriteId, left + w * 0.5f, top + h * 0.5f,
                flipX * scale, flipY * scale);
    }

    private void drawTitleOrnaments(String title) {
        float w = textWidth(titleFont, TITLE_SIZE * titleBase, title);
        float cy = cardTop + 24f;
        float gap = 12f;
        float leftEnd = worldWidth * 0.5f - w * 0.5f - gap;
        float rightStart = worldWidth * 0.5f + w * 0.5f + gap;
        float len = Math.min(72f, cardW * 0.5f - w * 0.5f - 26f);
        if (len <= 16f) {
            return;
        }
        beginShapes();
        lineTop(leftEnd - len, cy, leftEnd - 7f, cy, 1.4f, withA(WOOD_LIGHT, 0.55f));
        lineTop(rightStart + 7f, cy, rightStart + len, cy, 1.4f, withA(WOOD_LIGHT, 0.55f));
        diamondTop(leftEnd - 3f, cy, 3.2f, withA(ORANGE, 0.9f));
        diamondTop(rightStart + 3f, cy, 3.2f, withA(ORANGE, 0.9f));
        shapes.end();
    }

    private void drawCardTitle(String title) {
        batch.begin();
        textCentered(titleFont, TITLE_SIZE * titleBase, ORANGE, title,
                worldWidth * 0.5f, cardTop + 32f);
        batch.end();
    }

    private void drawCard() {
        beginShapes();
        fillRoundRectTop(cardX + 3f, cardTop + 4f, cardW, cardH, 16f,
                withA(BLACK, 0.32f));
        shapes.end();

        batch.begin();
        batch.setColor(WHITE);
        batch.draw(parchmentTexture, cardX, glY(cardBottom), cardW, cardH);
        batch.end();

        beginShapes();
        strokeRoundRectTop(cardX, cardTop, cardW, cardH, 18f, 2.4f, WOOD_DARK);
        strokeRoundRectTop(cardX + 3.5f, cardTop + 3.5f, cardW - 7f, cardH - 7f, 15f, 1f,
                withA(WOOD_LIGHT, 0.85f));
        shapes.end();
    }

    // ------------------------------------------------------------------------------------
    // Pistas de teclado del pie
    // ------------------------------------------------------------------------------------

    private float hintKeyWidth(String key) {
        return Math.max(20f, textWidth(displayFont, HINT_KEY_SIZE * displayBase, key) + 12f);
    }

    private float hintWidth(Hint hint) {
        return hintKeyWidth(hint.key) + 6f
                + textWidth(displayFont, HINT_LABEL_SIZE * displayBase, hint.label);
    }

    private float drawHintLeft(float x, float centerY, Hint hint, Color labelColor) {
        float keyW = hintKeyWidth(hint.key);
        beginShapes();
        fillRoundRectTop(x, centerY - 8f, keyW, 16f, 5f, withA(WOOD_DEEP, 0.82f));
        strokeRoundRectTop(x, centerY - 8f, keyW, 16f, 5f, 1f, withA(CREAM, 0.32f));
        shapes.end();
        batch.begin();
        textCentered(displayFont, HINT_KEY_SIZE * displayBase, ORANGE, hint.key,
                x + keyW * 0.5f, centerY + 3.2f);
        text(displayFont, HINT_LABEL_SIZE * displayBase, labelColor, hint.label,
                x + keyW + 6f, centerY + 3.5f);
        batch.end();
        return x + keyW + 6f
                + textWidth(displayFont, HINT_LABEL_SIZE * displayBase, hint.label);
    }

    private float drawHintRight(float rightX, float centerY, Hint hint, Color labelColor) {
        float total = hintWidth(hint);
        drawHintLeft(rightX - total, centerY, hint, labelColor);
        return rightX - total;
    }

    private void drawFooter(Hint[] leftHints, Hint[] rightHints, Color labelColor) {
        float centerY = (footerTop + boardBottom) * 0.5f - 1f;
        float x = boardLeft + 74f;
        for (Hint hint : leftHints) {
            x = drawHintLeft(x, centerY, hint, labelColor) + 14f;
        }
        float right = boardRight - 74f;
        for (int i = rightHints.length - 1; i >= 0; i--) {
            right = drawHintRight(right, centerY, rightHints[i], labelColor) - 14f;
        }
    }

    // ------------------------------------------------------------------------------------
    // Dibujo: menu principal
    // ------------------------------------------------------------------------------------

    private void drawMain() {
        computeMainLayout();
        drawBoardBackground();

        int completed = Math.min(levels.size(), ProgressStore.completedCount());
        float progress = levels.isEmpty() ? 0f : completed / (float) levels.size();
        float plaqueX = mainLogoCx - mainPlaqueW * 0.5f;

        // Resplandor calido detras del logo.
        batch.begin();
        batch.setColor(1f, 0.68f, 0.30f, 0.24f);
        batch.draw(glowTexture, mainLogoCx - 170f, glY(mainLogoCy + 110f), 340f, 220f);
        batch.setColor(WHITE);
        batch.end();

        float pulse = 0.5f + 0.5f * (float) Math.sin(time * 4.2f);
        float rowFactor = Math.max(0.62f, Math.min(1f, mainRowH / 30f));

        beginShapes();
        // Panel lateral de opciones.
        fillRoundRectTop(mainPanelX, mainPanelTop, mainPanelW, mainPanelH, 15f,
                withA(WOOD_DEEP, 0.60f));
        strokeRoundRectTop(mainPanelX, mainPanelTop, mainPanelW, mainPanelH, 15f, 1.2f,
                withA(WOOD_LIGHT, 0.44f));

        // Placa de progreso bajo el logo.
        fillRoundRectTop(plaqueX, mainPlaqueTop, mainPlaqueW, mainPlaqueH, 13f,
                withA(WOOD_DEEP, 0.76f));
        strokeRoundRectTop(plaqueX, mainPlaqueTop, mainPlaqueW, mainPlaqueH, 13f, 1.1f,
                withA(ORANGE_LIGHT, 0.42f));
        fillRoundRectTop(plaqueX + 5f, mainBarTop, mainPlaqueW - 10f, mainBarH,
                mainBarH * 0.5f, withA(WOOD_BG, 0.80f));
        if (progress > 0f) {
            fillRoundRectTop(plaqueX + 5f, mainBarTop, (mainPlaqueW - 10f) * progress,
                    mainBarH, mainBarH * 0.5f, ORANGE);
        }

        // Filas.
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            float top = mainRowFirstTop + i * mainRowPitch;
            if (i == selected) {
                fillRoundRectTop(mainRowX - 2.5f, top - 2.5f, mainRowW + 5f, mainRowH + 5f,
                        12f, withA(ORANGE, 0.12f + 0.08f * pulse));
                fillRoundGradientTop(mainRowX, top, mainRowW, mainRowH, 9f,
                        ORANGE_LIGHT, ORANGE_DEEP);
                strokeRoundRectTop(mainRowX, top, mainRowW, mainRowH, 9f, 1.4f,
                        withA(WOOD_DARK, 0.95f));
                fillRoundRectTop(mainRowX + 12f, top + 2.4f, mainRowW - 24f, 1.8f, 0.9f,
                        withA(CREAM_BRIGHT, 0.16f));
            } else {
                fillRoundRectTop(mainRowX, top, mainRowW, mainRowH, 9f,
                        withA(WOOD_DEEP, 0.56f));
                strokeRoundRectTop(mainRowX, top, mainRowW, mainRowH, 9f, 1f,
                        withA(WOOD_LIGHT, 0.42f));
            }
        }
        shapes.end();

        batch.begin();
        batch.setColor(WHITE);
        float bob = (float) Math.sin(time * 1.5f) * 2f;
        spriteDrawer.drawCentered(batch, 11, mainLogoCx, mainLogoCy + bob,
                mainLogoScale, mainLogoScale);

        // Contenido de la placa de progreso (huevo + texto).
        String progressText = completed + " / " + levels.size() + " niveles";
        float textScale = 0.68f * displayBase;
        float textW = textWidth(displayFont, textScale, progressText);
        float iconScale = 0.78f;
        float iconW = 23f * iconScale;
        float gap = 5f;
        float groupX = mainLogoCx - (iconW + gap + textW) * 0.5f;
        float plaqueCenterY = mainPlaqueTop + mainPlaqueH * 0.5f;
        spriteDrawer.drawCentered(batch, 208, groupX + iconW * 0.5f, plaqueCenterY,
                iconScale, iconScale);
        text(displayFont, textScale, CREAM, progressText, groupX + iconW + gap,
                plaqueCenterY + 3.4f);

        // Etiquetas de las filas.
        float rowTextScale = ROW_SIZE * rowFactor * displayBase;
        float arrowScale = Math.max(0.8f, 1.15f * rowFactor);
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            float top = mainRowFirstTop + i * mainRowPitch;
            boolean isSelected = i == selected;
            Color color = isSelected ? CREAM_BRIGHT : CREAM;
            textCentered(displayFont, rowTextScale, color, row.label,
                    mainRowX + mainRowW * 0.5f, top + mainRowH * 0.5f + 4.2f * rowFactor);
            if (isSelected) {
                float cy = top + mainRowH * 0.5f;
                float arrowPulse = pulse * 1.8f;
                spriteDrawer.drawCentered(batch, 2, mainRowX - 12f - arrowPulse, cy,
                        arrowScale, arrowScale);
                spriteDrawer.drawCentered(batch, 326, mainRowX + mainRowW + 12f + arrowPulse, cy,
                        arrowScale, arrowScale);
            }
        }
        batch.end();

        drawFooter(FOOTER_MAIN_LEFT, FOOTER_MAIN_RIGHT, CREAM);
    }

    // ------------------------------------------------------------------------------------
    // Dibujo: aviso flotante
    // ------------------------------------------------------------------------------------

    private void drawToast() {
        float elapsed = TOAST_DURATION - toastTimer;
        float alpha = Math.min(1f, elapsed / 0.12f) * Math.min(1f, toastTimer / 0.35f);
        alpha = Math.max(0f, Math.min(1f, alpha));
        float textScale = 0.72f * displayBase;
        float textW = textWidth(displayFont, textScale, toast);
        float pillW = Math.max(86f, textW + 30f);
        float pillH = 22f;
        float x = (worldWidth - pillW) * 0.5f;
        float top = boardTop + 2f;

        beginShapes();
        fillRoundRectTop(x, top, pillW, pillH, 11f, withA(WOOD_DEEP, 0.94f * alpha));
        strokeRoundRectTop(x, top, pillW, pillH, 11f, 1.2f, withA(ORANGE, 0.75f * alpha));
        shapes.end();

        batch.begin();
        Color c = new Color(ORANGE.r, ORANGE.g, ORANGE.b, alpha);
        textCentered(displayFont, textScale, c, toast, worldWidth * 0.5f,
                top + pillH * 0.5f + 3.4f);
        batch.end();
    }

    // ------------------------------------------------------------------------------------
    // Dibujo: configuracion
    // ------------------------------------------------------------------------------------

    private void drawConfig() {
        computeConfigLayout();
        drawBoardBackground();
        drawCard();
        drawTitleOrnaments("Configuraci\u00f3n");
        drawCardTitle("Configuraci\u00f3n");

        float pulse = 0.5f + 0.5f * (float) Math.sin(time * 4.2f);
        float arrowPulse = pulse * 2.4f;
        float step = configRowH + configGap;
        float pillW = 104f;
        float pillH = 19f;
        float pillRight = configX + configW - 2f;
        float pillX = pillRight - pillW;

        beginShapes();
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            float top = configFirstTop + i * step;
            boolean isSelected = i == selected;
            if (isSelected) {
                fillRoundRectTop(configX - 8f, top - 2f, configW + 16f, configRowH + 4f, 10f,
                        withA(ORANGE, 0.14f + 0.07f * pulse));
                strokeRoundRectTop(configX - 8f, top - 2f, configW + 16f, configRowH + 4f, 10f,
                        1.2f, withA(ORANGE, 0.85f));
            }
            if (!isSelected && i < rows.size() - 1) {
                lineTop(configX, top + configRowH + configGap * 0.5f, configX + configW,
                        top + configRowH + configGap * 0.5f, 1f, withA(BROWN_LIGHT, 0.30f));
            }
            if (row.value != null && !row.value.isEmpty()) {
                float pillTop = top + (configRowH - pillH) * 0.5f;
                fillRoundRectTop(pillX, pillTop, pillW, pillH, pillH * 0.5f,
                        withA(WOOD_DEEP, isSelected ? 0.90f : 0.74f));
                strokeRoundRectTop(pillX, pillTop, pillW, pillH, pillH * 0.5f, 1f,
                        withA(isSelected ? ORANGE_LIGHT : WOOD_LIGHT, isSelected ? 0.9f : 0.42f));
            }
        }
        shapes.end();

        batch.begin();
        float labelScale = 0.88f * bodyBoldBase;
        float valueScale = 0.72f * displayBase;
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            float top = configFirstTop + i * step;
            boolean isSelected = i == selected;
            float centerY = top + configRowH * 0.5f;
            Color labelColor = row.danger ? DANGER : INK;
            text(bodyBoldFont, labelScale, labelColor, row.label, configX + 4f, centerY + 4.4f);

            if (row.value != null && !row.value.isEmpty()) {
                textCentered(displayFont, valueScale, isSelected ? CREAM_BRIGHT : CREAM,
                        row.value, pillX + pillW * 0.5f, centerY + 3.8f);
            }
            if (isSelected) {
                spriteDrawer.drawCentered(batch, 2, configX - 22f - arrowPulse, centerY,
                        0.85f, 0.85f);
                spriteDrawer.drawCentered(batch, 326, configX + configW + 22f + arrowPulse,
                        centerY, 0.85f, 0.85f);
            }
        }
        batch.end();

        drawFooter(FOOTER_CONFIG_LEFT, FOOTER_CONFIG_RIGHT, CREAM);
    }

    // ------------------------------------------------------------------------------------
    // Dibujo: selector de niveles
    // ------------------------------------------------------------------------------------

    private void drawLevelSelect() {
        computeLevelLayout();
        drawBoardBackground();
        drawCard();
        drawTitleOrnaments("Elige nivel");
        drawCardTitle("Elige nivel");

        String[] tabLabels = {"Cap. 1", "Cap. 2", "Cap. 3", "Extra"};
        float pulse = 0.5f + 0.5f * (float) Math.sin(time * 4.2f);
        float arrowPulse = pulse * 2.2f;

        int[] group = chapterLevels(chapter);
        boolean completed = ProgressStore.isCompleted(levels.get(levelIndex));
        String timeText = completed
                ? ProgressStore.formatTime(ProgressStore.bestTime(levels.get(levelIndex)))
                : "\u2014";

        beginShapes();
        // Pestanas de capitulo.
        for (int i = 0; i < CHAPTER_TABS.length; i++) {
            float tx = levelTabsLeft + i * (LEVEL_TAB_W + LEVEL_TAB_GAP);
            boolean active = i == chapter;
            if (active) {
                fillRoundRectTop(tx - 2f, levelTabTop - 2f, LEVEL_TAB_W + 4f,
                        LEVEL_TAB_H + 4f, 13f, withA(ORANGE, 0.14f + 0.06f * pulse));
                fillRoundGradientTop(tx, levelTabTop, LEVEL_TAB_W, LEVEL_TAB_H, 11f,
                        ORANGE_LIGHT, ORANGE_DEEP);
                strokeRoundRectTop(tx, levelTabTop, LEVEL_TAB_W, LEVEL_TAB_H, 11f, 1.4f,
                        withA(WOOD_DARK, 0.95f));
            } else {
                fillRoundRectTop(tx, levelTabTop, LEVEL_TAB_W, LEVEL_TAB_H, 11f,
                        withA(WOOD_DEEP, 0.13f));
                strokeRoundRectTop(tx, levelTabTop, LEVEL_TAB_W, LEVEL_TAB_H, 11f, 1.1f,
                        withA(BROWN_LIGHT, 0.65f));
            }
        }

        // Lista de niveles del capitulo.
        for (int i = 0; i < group.length; i++) {
            int index = group[i];
            float top = levelListTop + i * levelListPitch;
            boolean active = index == levelIndex;
            boolean done = ProgressStore.isCompleted(levels.get(index));
            if (active) {
                fillRoundRectTop(levelListX - 2f, top - 2f, levelListW + 4f,
                        LEVEL_ROW_H + 4f, 11f, withA(ORANGE, 0.12f + 0.06f * pulse));
                fillRoundGradientTop(levelListX, top, levelListW, LEVEL_ROW_H, 9f,
                        ORANGE_LIGHT, ORANGE_DEEP);
                strokeRoundRectTop(levelListX, top, levelListW, LEVEL_ROW_H, 9f, 1.4f,
                        withA(WOOD_DARK, 0.95f));
            } else {
                fillRoundRectTop(levelListX, top, levelListW, LEVEL_ROW_H, 9f,
                        withA(WOOD_DEEP, 0.08f));
                strokeRoundRectTop(levelListX, top, levelListW, LEVEL_ROW_H, 9f, 1f,
                        withA(BROWN_LIGHT, 0.45f));
            }
            if (done) {
                drawCheckMark(levelListX + levelListW - 17f, top + LEVEL_ROW_H * 0.5f,
                        5.2f, 2.0f, active ? CREAM_BRIGHT : GREEN_DEEP);
            }
        }

        // Tarjeta de detalle a la derecha.
        fillRoundRectTop(levelDetailX, levelDetailTop, levelDetailW, levelDetailH, 12f,
                withA(WOOD_DEEP, 0.13f));
        strokeRoundRectTop(levelDetailX, levelDetailTop, levelDetailW, levelDetailH, 12f, 1.2f,
                withA(BROWN_LIGHT, 0.60f));
        lineTop(levelDetailX + 14f, levelDetailTop + 78f, levelDetailX + levelDetailW - 14f,
                levelDetailTop + 78f, 1f, withA(BROWN_LIGHT, 0.45f));
        float statusTop = levelDetailTop + 128f;
        float statusH = 19f;
        if (completed) {
            fillRoundRectTop(levelDetailX + 14f, statusTop, levelDetailW - 28f, statusH,
                    statusH * 0.5f, withA(GREEN, 0.20f));
            strokeRoundRectTop(levelDetailX + 14f, statusTop, levelDetailW - 28f, statusH,
                    statusH * 0.5f, 1.1f, withA(GREEN, 0.85f));
        } else {
            fillRoundRectTop(levelDetailX + 14f, statusTop, levelDetailW - 28f, statusH,
                    statusH * 0.5f, withA(WOOD_DEEP, 0.12f));
            strokeRoundRectTop(levelDetailX + 14f, statusTop, levelDetailW - 28f, statusH,
                    statusH * 0.5f, 1.1f, withA(BROWN_LIGHT, 0.6f));
        }
        shapes.end();

        batch.begin();
        // Etiquetas de pestanas.
        float tabScale = 0.64f * displayBase;
        for (int i = 0; i < CHAPTER_TABS.length; i++) {
            float tx = levelTabsLeft + i * (LEVEL_TAB_W + LEVEL_TAB_GAP);
            boolean active = i == chapter;
            textCentered(displayFont, tabScale, active ? CREAM_BRIGHT : BROWN_TEXT,
                    tabLabels[i], tx + LEVEL_TAB_W * 0.5f, levelTabTop + 15.3f);
        }

        // Filas de la lista.
        float numScale = 0.70f * displayBase;
        float nameScale = 0.68f * bodyBoldBase;
        for (int i = 0; i < group.length; i++) {
            int index = group[i];
            float top = levelListTop + i * levelListPitch;
            boolean active = index == levelIndex;
            float centerY = top + LEVEL_ROW_H * 0.5f;
            String number = String.format(Locale.ROOT, "%02d", index + 1);
            text(displayFont, numScale, active ? CREAM_BRIGHT : ORANGE_DEEP,
                    number, levelListX + 12f, centerY + 3.6f);
            String name = fitText(bodyBoldFont, nameScale, levelName(index),
                    levelListW - 46f - 22f);
            text(bodyBoldFont, nameScale, active ? CREAM_BRIGHT : INK, name,
                    levelListX + 42f, centerY + 4.2f);
            if (active) {
                spriteDrawer.drawCentered(batch, 2, levelListX - 11f - arrowPulse, centerY,
                        0.78f, 0.78f);
                spriteDrawer.drawCentered(batch, 326,
                        levelListX + levelListW + 11f + arrowPulse, centerY, 0.78f, 0.78f);
            }
        }

        // Contenido de la ficha de detalle.
        float dx = levelDetailX + 14f;
        String levelNo = "NIVEL " + String.format(Locale.ROOT, "%02d", levelIndex + 1);
        text(displayFont, 0.62f * displayBase, ORANGE_DEEP, levelNo, dx, levelDetailTop + 24f);
        float eggScale = 0.70f;
        spriteDrawer.drawCentered(batch, 208, levelDetailX + levelDetailW - 22f,
                levelDetailTop + 19f, eggScale, eggScale);
        drawWrapped(bodyBoldFont, 0.82f * bodyBoldBase, INK, levelName(levelIndex), dx,
                levelDetailTop + 45f, levelDetailW - 28f, 14.5f);
        text(bodyFont, 0.56f * bodyBase, BROWN_TEXT, "Mejor tiempo", dx,
                levelDetailTop + 95f);
        text(displayFont, 1.0f * displayBase, completed ? ORANGE_DEEP : BROWN_LIGHT, timeText,
                dx, levelDetailTop + 117f);
        textCentered(displayFont, 0.58f * displayBase, completed ? GREEN_DEEP : BROWN_TEXT,
                completed ? "Completado" : "Sin completar",
                levelDetailX + levelDetailW * 0.5f, statusTop + statusH * 0.5f + 3.2f);

        textCentered(bodyFont, 0.58f * bodyBase, BROWN_TEXT,
                Math.min(levels.size(), ProgressStore.completedCount()) + " / " + levels.size()
                        + " completados", worldWidth * 0.5f, cardBottom - 9f);
        batch.end();

        drawFooter(FOOTER_LEVELS_LEFT, FOOTER_LEVELS_RIGHT, CREAM);
    }

    // ------------------------------------------------------------------------------------
    // Dibujo: instrucciones
    // ------------------------------------------------------------------------------------

    private void drawInstructions() {
        computeInstructionsLayout();
        drawBoardBackground();
        drawCard();
        drawTitleOrnaments("Instrucciones");
        drawCardTitle("Instrucciones");

        beginShapes();
        if (instructionPage == 0) {
            float colW = (cardW - 60f - 22f) * 0.5f;
            float rowPitch = 33f;
            float firstTop = cardTop + 72f;
            for (int r = 0; r < CONTROL_ROWS.length; r++) {
                int col = r / 4;
                int row = r % 4;
                float kx = cardX + 30f + col * (colW + 22f);
                float top = firstTop + row * rowPitch;
                float keyScale = HINT_KEY_SIZE * displayBase;
                float keyW = Math.max(34f, textWidth(displayFont, keyScale,
                        CONTROL_ROWS[r][0]) + 16f);
                float keyH = 21f;
                fillRoundRectTop(kx, top, colW, 26f, 8f, withA(WOOD_DEEP, 0.055f));
                fillRoundRectTop(kx + 5f, top + 2.5f, keyW, keyH, 6f,
                        withA(WOOD_DEEP, 0.90f));
                strokeRoundRectTop(kx + 5f, top + 2.5f, keyW, keyH, 6f, 1f,
                        withA(WOOD_LIGHT, 0.55f));
            }
        } else {
            float rowPitch = 29f;
            float firstTop = cardTop + 78f;
            for (int i = 0; i < OBJECTIVE_LINES.length; i++) {
                float top = firstTop + i * rowPitch;
                float cx = cardX + 48f;
                float cy = top + 10f;
                float radius = 10.5f;
                shapes.setColor(ORANGE_DEEP);
                shapes.circle(cx, glY(cy), radius, 20);
                shapes.setColor(ORANGE_LIGHT);
                shapes.circle(cx, glY(cy) + 1.2f, radius - 2.2f, 20);
            }
        }
        // Botones de navegacion de pagina.
        for (int side = 0; side < 2; side++) {
            float bx = side == 0 ? instrPrevX : instrNextX;
            boolean enabled = side == 0 ? instructionPage > 0
                    : instructionPage < INSTRUCTION_PAGES - 1;
            if (enabled) {
                fillRoundGradientTop(bx, instrNavTop, instrNavSize, instrNavSize, 8f,
                        ORANGE_LIGHT, ORANGE_DEEP);
                strokeRoundRectTop(bx, instrNavTop, instrNavSize, instrNavSize, 8f, 1.3f,
                        withA(WOOD_DARK, 0.95f));
            } else {
                fillRoundRectTop(bx, instrNavTop, instrNavSize, instrNavSize, 8f,
                        withA(WOOD_DEEP, 0.12f));
                strokeRoundRectTop(bx, instrNavTop, instrNavSize, instrNavSize, 8f, 1.1f,
                        withA(BROWN_LIGHT, 0.55f));
            }
        }
        shapes.end();

        batch.begin();
        textCentered(displayFont, 0.62f * displayBase, ORANGE_DEEP,
                instructionPage == 0 ? "Controles" : "Objetivo",
                worldWidth * 0.5f, cardTop + 58f);

        if (instructionPage == 0) {
            float colW = (cardW - 60f - 22f) * 0.5f;
            float rowPitch = 33f;
            float firstTop = cardTop + 72f;
            float keyScale = HINT_KEY_SIZE * displayBase;
            float actionScale = 0.66f * bodyBoldBase;
            for (int r = 0; r < CONTROL_ROWS.length; r++) {
                int col = r / 4;
                int row = r % 4;
                float kx = cardX + 30f + col * (colW + 22f) + 5f;
                float top = firstTop + row * rowPitch;
                String key = CONTROL_ROWS[r][0];
                String action = CONTROL_ROWS[r][1];
                float keyW = Math.max(34f, textWidth(displayFont, keyScale, key) + 16f);
                float keyH = 21f;
                float centerY = top + 2.5f + keyH * 0.5f;
                textCentered(displayFont, keyScale, ORANGE_LIGHT, key, kx + keyW * 0.5f,
                        centerY + 3.3f);
                text(bodyBoldFont, actionScale, INK, action, kx + keyW + 8f, centerY + 4.3f);
            }
        } else {
            float rowPitch = 29f;
            float firstTop = cardTop + 78f;
            float lineScale = 0.72f * bodyBoldBase;
            for (int i = 0; i < OBJECTIVE_LINES.length; i++) {
                float top = firstTop + i * rowPitch;
                float cx = cardX + 48f;
                textCentered(displayFont, 0.62f * displayBase, CREAM_BRIGHT,
                        String.valueOf(i + 1), cx, top + 14.2f);
                drawWrapped(bodyBoldFont, lineScale, INK, OBJECTIVE_LINES[i],
                        cardX + 68f, top + 14.5f, cardW - 108f, 13.5f);
            }
        }

        float navCy = instrNavTop + instrNavSize * 0.5f;
        batch.setColor(1f, 1f, 1f, instructionPage > 0 ? 1f : 0.35f);
        spriteDrawer.drawCentered(batch, 326, instrPrevX + instrNavSize * 0.5f, navCy,
                0.78f, 0.78f);
        batch.setColor(1f, 1f, 1f, instructionPage < INSTRUCTION_PAGES - 1 ? 1f : 0.35f);
        spriteDrawer.drawCentered(batch, 2, instrNextX + instrNavSize * 0.5f, navCy,
                0.78f, 0.78f);
        batch.setColor(WHITE);
        textCentered(displayFont, 0.62f * displayBase, BROWN_TEXT,
                (instructionPage + 1) + " / " + INSTRUCTION_PAGES,
                worldWidth * 0.5f, instrNavTop + instrNavSize * 0.5f + 3.2f);
        batch.end();

        drawFooter(FOOTER_INSTRUCTIONS_LEFT, FOOTER_INSTRUCTIONS_RIGHT, CREAM);
    }

    // ------------------------------------------------------------------------------------
    // Dibujo: puntuaciones
    // ------------------------------------------------------------------------------------

    private void drawScores() {
        drawBoardBackground();
        drawCard();
        drawTitleOrnaments("Puntuaciones");
        drawCardTitle("Puntuaciones");

        float innerX = cardX + 26f;
        float colGap = 22f;
        float colW = (cardW - 52f - colGap) * 0.5f;
        float headerX0 = innerX;
        float headerX1 = innerX + colW + colGap;
        float rowTop = cardTop + 64f;
        float rowH = 19f;
        float rowPitch = 21f;
        int perCol = Math.max(1, (levels.size() + 1) / 2);
        int columns = levels.size() > perCol ? 2 : 1;

        beginShapes();
        lineTop(worldWidth * 0.5f, cardTop + 54f, worldWidth * 0.5f, cardBottom - 18f, 1f,
                withA(BROWN_LIGHT, 0.38f));
        for (int col = 0; col < columns; col++) {
            float colX = col == 0 ? headerX0 : headerX1;
            lineTop(colX + 4f, rowTop - 1f, colX + colW - 4f, rowTop - 1f, 1f,
                    withA(BROWN_LIGHT, 0.5f));
            for (int r = 0; r < perCol; r++) {
                int index = col * perCol + r;
                if (index >= levels.size()) {
                    break;
                }
                float top = rowTop + r * rowPitch;
                boolean completed = ProgressStore.isCompleted(levels.get(index));
                if (completed) {
                    fillRoundRectTop(colX, top, colW, rowH, 6f, withA(WOOD_DEEP, 0.075f));
                } else if ((r & 1) == 1) {
                    fillRoundRectTop(colX, top, colW, rowH, 6f, withA(WOOD_DEEP, 0.03f));
                }
                if (completed) {
                    fillRoundRectTop(colX + 3f, top + 4f, 2.4f, rowH - 8f, 1.2f, ORANGE);
                }
            }
        }
        shapes.end();

        batch.begin();
        float headScale = 0.56f * displayBase;
        for (int col = 0; col < columns; col++) {
            float colX = col == 0 ? headerX0 : headerX1;
            text(displayFont, headScale, BROWN_TEXT, "NIVEL", colX + 10f,
                    rowTop - 8f);
            textRight(displayFont, headScale, BROWN_TEXT, "TIEMPO", colX + colW - 8f,
                    rowTop - 8f);
        }

        float numScale = 0.58f * displayBase;
        float nameScale = 0.60f * bodyBoldBase;
        float timeScale = 0.60f * bodyBoldBase;
        for (int index = 0; index < levels.size(); index++) {
            int col = index / perCol;
            int r = index % perCol;
            float colX = col == 0 ? headerX0 : headerX1;
            float top = rowTop + r * rowPitch;
            float centerY = top + rowH * 0.5f;
            boolean completed = ProgressStore.isCompleted(levels.get(index));
            text(displayFont, numScale, completed ? ORANGE_DEEP : BROWN_LIGHT,
                    String.format(Locale.ROOT, "%02d", index + 1), colX + 9f, centerY + 3.2f);
            String time = completed
                    ? ProgressStore.formatTime(ProgressStore.bestTime(levels.get(index)))
                    : "\u2014";
            float timeW = textWidth(bodyBoldFont, timeScale, time);
            float nameMax = colW - 32f - timeW - 14f;
            String name = fitText(bodyBoldFont, nameScale, levelName(index), nameMax);
            text(bodyBoldFont, nameScale, completed ? INK : BROWN_LIGHT, name,
                    colX + 29f, centerY + 3.8f);
            textRight(bodyBoldFont, timeScale, completed ? BROWN_TEXT : BROWN_LIGHT, time,
                    colX + colW - 8f, centerY + 3.8f);
        }
        batch.end();

        drawFooter(FOOTER_SCORES_LEFT, FOOTER_SCORES_RIGHT, CREAM);
    }

    // ------------------------------------------------------------------------------------
    // Dibujo: confirmacion (dialogo modal sobre la pantalla actual)
    // ------------------------------------------------------------------------------------

    private void drawConfirm() {
        computeConfirmLayout();
        boolean isNew = confirmAction == ConfirmAction.NEW_GAME;
        float pulse = 0.5f + 0.5f * (float) Math.sin(time * 4.2f);

        // Fondo oscurecido y sombra del dialogo.
        beginShapes();
        shapes.setColor(0f, 0f, 0f, 0.62f);
        shapes.rect(0f, 0f, worldWidth, worldHeight);
        fillRoundRectTop(dlgX + 4f, dlgTop + 5f, dlgW, dlgH, 18f, withA(BLACK, 0.45f));
        shapes.end();

        batch.begin();
        batch.setColor(WHITE);
        batch.draw(parchmentTexture, dlgX, glY(dlgTop + dlgH), dlgW, dlgH);
        batch.end();

        // Marco y botones por encima del pergamino.
        beginShapes();
        strokeRoundRectTop(dlgX, dlgTop, dlgW, dlgH, 18f, 2.6f, WOOD_DARK);
        strokeRoundRectTop(dlgX + 3.5f, dlgTop + 3.5f, dlgW - 7f, dlgH - 7f, 15f, 1f,
                withA(WOOD_LIGHT, 0.85f));
        for (int i = 0; i < 2; i++) {
            float bx = i == 0 ? btnNoX : btnSiX;
            boolean active = confirmChoice == i;
            if (active) {
                fillRoundRectTop(bx - 2f, btnTop - 2f, btnW + 4f, btnH + 4f, 11f,
                        withA(ORANGE_LIGHT, 0.25f + 0.15f * pulse));
                fillRoundGradientTop(bx, btnTop, btnW, btnH, 9f, ORANGE_LIGHT, ORANGE_DEEP);
                strokeRoundRectTop(bx, btnTop, btnW, btnH, 9f, 1.5f, withA(WOOD_DARK, 0.95f));
            } else {
                fillRoundRectTop(bx, btnTop, btnW, btnH, 9f, withA(WOOD_DEEP, 0.14f));
                strokeRoundRectTop(bx, btnTop, btnW, btnH, 9f, 1.2f, withA(BROWN_LIGHT, 0.75f));
            }
        }
        shapes.end();

        batch.begin();
        float titleScale = 1.18f * titleBase;
        textCentered(titleFont, titleScale, ORANGE,
                isNew ? "\u00bfNueva partida?" : "\u00bfBorrar progreso?",
                worldWidth * 0.5f, dlgTop + 36f);
        textCentered(bodyBoldFont, 0.70f * bodyBoldBase, INK,
                isNew ? "Se perder\u00e1 todo el progreso guardado."
                        : "Se borrar\u00e1n niveles y mejores tiempos.",
                worldWidth * 0.5f, dlgTop + 62f);
        textCentered(bodyFont, 0.64f * bodyBase, BROWN_TEXT,
                "Esta acci\u00f3n no se puede deshacer.",
                worldWidth * 0.5f, dlgTop + 79f);

        float btnScale = 0.82f * displayBase;
        for (int i = 0; i < 2; i++) {
            float bx = i == 0 ? btnNoX : btnSiX;
            boolean active = confirmChoice == i;
            textCentered(displayFont, btnScale, active ? CREAM_BRIGHT : BROWN_TEXT,
                    i == 0 ? "No" : "S\u00ed", bx + btnW * 0.5f, btnTop + btnH * 0.5f + 4.2f);
        }
        textCentered(bodyFont, 0.52f * bodyBase, BROWN_TEXT,
                "Tambi\u00e9n puedes pulsar ESC para cancelar",
                worldWidth * 0.5f, dlgTop + dlgH - 8f);
        batch.end();
    }

    /**
     * Recorta un texto con puntos suspensivos si supera {@code maxWidth} a la escala dada.
     */
    private String fitText(BitmapFont font, float actualScale, String value, float maxWidth) {
        if (value == null || value.isEmpty()) {
            return "";
        }
        if (textWidth(font, actualScale, value) <= maxWidth) {
            return value;
        }
        String ellipsis = "\u2026";
        String trimmed = value;
        while (trimmed.length() > 1
                && textWidth(font, actualScale, trimmed + ellipsis) > maxWidth) {
            trimmed = trimmed.substring(0, trimmed.length() - 1);
        }
        return trimmed + ellipsis;
    }

    // ------------------------------------------------------------------------------------
    // Entrada
    // ------------------------------------------------------------------------------------

    private void computeActiveLayout() {
        computeBoardLayout();
        switch (mode) {
            case CONFIG:
                computeConfigLayout();
                break;
            case LEVELS:
                computeLevelLayout();
                break;
            case INSTRUCTIONS:
                computeInstructionsLayout();
                break;
            case SCORES:
            case MAIN:
            default:
                computeMainLayout();
                break;
        }
    }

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
            computeActiveLayout();
            handleClick(pointer.x, worldHeight - pointer.y);
        }
    }

    private void handleKey(int keycode) {
        if (confirmAction != null) {
            handleConfirmKey(keycode);
            return;
        }
        if (keycode == Input.Keys.M) {
            soundBank.toggleMusicMuted();
            rebuildRows();
            showToast(SoundBank.isMusicMuted() ? "M\u00fasica silenciada" : "M\u00fasica activada");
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

    private void handleConfirmKey(int keycode) {
        switch (keycode) {
            case Input.Keys.LEFT:
            case Input.Keys.A:
            case Input.Keys.RIGHT:
            case Input.Keys.D:
                confirmChoice = 1 - confirmChoice;
                break;
            case Input.Keys.ENTER:
            case Input.Keys.SPACE:
            case Input.Keys.NUMPAD_ENTER:
                activateConfirm();
                break;
            case Input.Keys.ESCAPE:
                confirmAction = null;
                break;
            default:
                break;
        }
    }

    private void handleConfirmInput() {
        computeBoardLayout();
        computeConfirmLayout();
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
            return;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            confirmAction = null;
            return;
        }
        if (Gdx.input.justTouched() && viewport != null) {
            pointer.set(Gdx.input.getX(), Gdx.input.getY());
            viewport.unproject(pointer);
            float x = pointer.x;
            float topY = worldHeight - pointer.y;
            if (topY >= btnTop - 4f && topY <= btnTop + btnH + 4f) {
                if (x >= btnNoX - 4f && x <= btnNoX + btnW + 4f) {
                    confirmChoice = 0;
                    activateConfirm();
                    return;
                }
                if (x >= btnSiX - 4f && x <= btnSiX + btnW + 4f) {
                    confirmChoice = 1;
                    activateConfirm();
                    return;
                }
            }
            if (topY < dlgTop || topY > dlgTop + dlgH || x < dlgX || x > dlgX + dlgW) {
                confirmAction = null;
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
                if (topY >= footerTop) {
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
        computeMainLayout();
        if (topY >= footerTop) {
            if (x >= worldWidth * 0.55f) {
                Gdx.app.exit();
            } else {
                activateSelectedRow();
            }
            return;
        }
        if (x >= mainRowX && x <= mainRowX + mainRowW) {
            for (int i = 0; i < rows.size(); i++) {
                float top = mainRowFirstTop + i * mainRowPitch;
                if (topY >= top && topY <= top + mainRowH) {
                    selected = i;
                    activateSelectedRow();
                    return;
                }
            }
        }
    }

    private void handleConfigClick(float x, float topY) {
        computeConfigLayout();
        if (topY >= footerTop) {
            backToMain(ROW_CONFIG);
            return;
        }
        if (x < cardX + 8f || x > cardRight - 8f) {
            return;
        }
        float step = configRowH + configGap;
        for (int i = 0; i < rows.size(); i++) {
            float top = configFirstTop + i * step;
            if (topY >= top - 2f && topY <= top + configRowH + 2f) {
                selected = i;
                activateSelectedRow();
                return;
            }
        }
    }

    private void handleLevelClick(float x, float topY) {
        computeLevelLayout();
        if (topY >= footerTop) {
            backToMain(ROW_LEVELS);
            return;
        }
        if (topY >= levelTabTop && topY <= levelTabTop + LEVEL_TAB_H) {
            for (int i = 0; i < CHAPTER_TABS.length; i++) {
                float tabX = levelTabsLeft + i * (LEVEL_TAB_W + LEVEL_TAB_GAP);
                if (x >= tabX && x <= tabX + LEVEL_TAB_W) {
                    setChapter(i);
                    return;
                }
            }
            return;
        }
        int[] group = chapterLevels(chapter);
        for (int i = 0; i < group.length; i++) {
            float top = levelListTop + i * levelListPitch;
            if (x >= levelListX && x <= levelListX + levelListW
                    && topY >= top && topY <= top + LEVEL_ROW_H) {
                int index = group[i];
                if (levelIndex == index) {
                    startSelectedLevel("rat\u00f3n");
                } else {
                    levelIndex = index;
                }
                return;
            }
        }
        if (x >= levelDetailX && x <= levelDetailX + levelDetailW
                && topY >= levelDetailTop && topY <= levelDetailTop + levelDetailH) {
            startSelectedLevel("rat\u00f3n");
        }
    }

    private void handleInstructionsClick(float x, float topY) {
        computeInstructionsLayout();
        if (topY >= footerTop) {
            backToMain(ROW_INSTRUCTIONS);
            return;
        }
        if (topY >= instrNavTop && topY <= instrNavTop + instrNavSize) {
            if (x >= instrPrevX && x <= instrPrevX + instrNavSize) {
                if (instructionPage > 0) {
                    instructionPage--;
                }
                return;
            }
            if (x >= instrNextX && x <= instrNextX + instrNavSize) {
                if (instructionPage < INSTRUCTION_PAGES - 1) {
                    instructionPage++;
                }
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
                showToast(SoundBank.isMusicMuted() ? "M\u00fasica silenciada" : "M\u00fasica activada");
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
        toastTimer = TOAST_DURATION;
    }

    // ------------------------------------------------------------------------------------
    // Utilidades de navegacion y ciclo de vida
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
            if (confirmAction != null) {
                handleConfirmKey(key);
            } else {
                handleKey(key);
            }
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
        if (titleFont != null) {
            titleFont.dispose();
        }
        if (displayFont != null) {
            displayFont.dispose();
        }
        if (bodyBoldFont != null) {
            bodyBoldFont.dispose();
        }
        if (bodyFont != null) {
            bodyFont.dispose();
        }
        if (woodTexture != null) {
            woodTexture.dispose();
        }
        if (glowTexture != null) {
            glowTexture.dispose();
        }
        if (parchmentTexture != null) {
            parchmentTexture.dispose();
        }
        if (batch != null) {
            batch.dispose();
        }
        if (shapes != null) {
            shapes.dispose();
        }
    }
}
