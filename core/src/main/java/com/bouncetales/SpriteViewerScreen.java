package com.bouncetales;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.IntMap;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.bouncetales.asset.LevelCatalog;
import com.bouncetales.asset.Prefab;
import com.bouncetales.asset.SpriteBank;
import com.bouncetales.asset.SpriteDescriptor;
import com.bouncetales.render.FontManager;
import com.bouncetales.render.ScreenTransform;
import com.bouncetales.render.SpriteDrawer;
import com.bouncetales.util.ScreenshotCapture;
import com.bouncetales.world.Entity;

import java.util.Comparator;

/**
 * Visor de sprites para el artista, organizado por <b>imagen</b>: en el panel derecho se
 * elige un PNG de {@code sprites.json} y dentro de el se recorren todos los recortes que
 * se usan de esa imagen (descriptores y prefabs simples), seguidos de los prefabs
 * compuestos y animaciones cuyo primer recorte cae en esa imagen.
 *
 * <pre>
 *   #31 ah.png (29)
 *     rec 1/25  #2    105,65  20x20
 *     rec 2/25  #6    58,81   47x22
 *     ...
 *     compuesto #330
 *   #32 ai.png (2)
 * </pre>
 *
 * <p>Es una herramienta de desarrollo, no forma parte del juego:
 * <ul>
 *   <li>IZQ/DER (o A/D): imagen anterior/siguiente.</li>
 *   <li>ARR/ABA (W/S): recorte anterior/siguiente dentro de la imagen; REPAG/AVPAG +-10.</li>
 *   <li>+/-: zoom; 0: ajustar a la ventana; ESPACIO: siguiente fotograma de una animacion.</li>
 *   <li>G: rejilla de pixeles; clic en una fila del arbol para seleccionarla; rueda sobre
 *       el arbol para desplazarlo; ESC: volver.</li>
 * </ul>
 *
 * <p>Siempre usa los atlas originales ({@code images/}, 1x) para que las coordenadas que
 * muestra sean las del fichero que el artista tiene que ampliar. Se abre desde el menu con
 * {@code V}; acepta {@code -Dbounce.sprite=<id>} para arrancar en el recorte que contiene
 * ese sprite y {@code -Dbounce.viewerKeys=...} para automatizar la navegacion en las pruebas.
 */
public final class SpriteViewerScreen implements Screen {

    private static final String SPRITE_BANK = "sprites/sprites.json";

    /** Lienzo propio del visor: mas ancho que el juego para el arbol de imagenes. */
    private static final int VIEW_WIDTH = 560;
    private static final int VIEW_HEIGHT = 336;

    private static final float MARGIN = 10f;
    private static final float HEADER_H = 30f;
    private static final float FOOTER_H = 24f;
    /** Ancho del arbol de imagenes (panel derecho). */
    private static final float PANEL_W = 214f;
    /** Franja inferior izquierda: atlas + datos del recorte. */
    private static final float BOTTOM_H = 88f;
    private static final float ATLAS_W = 132f;
    /** Alto de cada fila del arbol. */
    private static final float ROW_H = 13f;
    /** Cabecera fija dentro del panel del arbol. */
    private static final float TREE_HEAD_H = 18f;

    private static final float GOLD_R = 1f;
    private static final float GOLD_G = 0.85f;
    private static final float GOLD_B = 0.3f;
    private static final float TEXT_R = 0.88f;
    private static final float TEXT_G = 0.94f;
    private static final float TEXT_B = 1f;

    /** Niveles de zoom (pixeles de pantalla por pixel de atlas). */
    private static final float[] ZOOMS = {
            0.25f, 0.5f, 1f, 2f, 3f, 4f, 6f, 8f, 12f, 16f
    };

    private final BounceTalesGame game;
    private final boolean inputEnabled;
    private final String screenshotPath;
    private final int screenshotFrame;
    /** {@code -Dbounce.viewerKeys=RRRZ}: despacha esas teclas una vez, para pruebas. */
    private final String scriptedKeys = System.getProperty("bounce.viewerKeys");

    private Viewport viewport;
    private OrthographicCamera camera;
    private float worldWidth = VIEW_WIDTH;
    private float worldHeight = VIEW_HEIGHT;
    private SpriteBatch batch;
    private ShapeRenderer shapes;
    private BitmapFont font;
    /** Convierte las escalas de diseno (arial-15) a la fuente TrueType de 48 px. */
    private float textScale = 1f;
    private GlyphLayout glyphs;
    private SpriteBank bank;
    private SpriteDrawer drawer;
    private ScreenTransform transform;
    private Usage usage;
    private final Vector3 unproject = new Vector3();

    /** Imagenes que tienen al menos un recorte, ordenadas por id. */
    private Array<ImageGroup> groups = new Array<>();
    /** Filas visibles del arbol: cabecera de imagen + recortes de la imagen abierta. */
    private final Array<Row> rows = new Array<>();

    private int groupIndex;
    private int entryIndex;
    private int selectedRow;
    private int treeScroll;

    private int currentId = -1;
    private Frame frame;
    private int frameIndex;
    private float zoom = 1f;
    private boolean autoZoom = true;
    private boolean grid = true;

    private boolean leaving;
    private boolean scriptedDone;
    private float inputArmDelay = 0.25f;
    private int renderedFrames;

    private final Rectangle previewArea = new Rectangle();
    private final Rectangle scissor = new Rectangle();

    private float panelX;
    private float panelY;
    private float panelH;
    private float previewX;
    private float previewY;
    private float previewW;
    private float previewH;
    private float atlasX;
    private float atlasY;
    private float atlasW;
    private float atlasH;
    private float infoX;
    private float infoW;

    public SpriteViewerScreen(BounceTalesGame game) {
        this.game = game;
        String screenshot = System.getProperty("bounce.screenshot");
        String frames = System.getProperty("bounce.frames");
        this.inputEnabled = screenshot == null && frames == null;
        this.screenshotPath = ScreenshotCapture.path();
        this.screenshotFrame = ScreenshotCapture.frameLimit();
    }

    @Override
    public void show() {
        camera = new OrthographicCamera();
        viewport = new ExtendViewport(VIEW_WIDTH, VIEW_HEIGHT, camera);
        viewport.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
        camera.update();
        syncWorldSize();
        layout();

        batch = new SpriteBatch();
        shapes = new ShapeRenderer();
        FontManager.UiFont uiFont = FontManager.createUiFont();
        font = uiFont.font;
        textScale = uiFont.baseScale;
        glyphs = new GlyphLayout();

        transform = new ScreenTransform((int) worldWidth, (int) worldHeight);
        String json = Gdx.files.internal(SPRITE_BANK).readString("UTF-8");
        bank = SpriteBank.parse(json);
        drawer = new SpriteDrawer(bank, transform);
        buildGroups();

        int initial = Integer.getInteger("bounce.sprite", -1);
        if (initial >= 0) {
            selectSprite(initial);
        }
        usage = Usage.cached(json);
        applySelection(true);

        Gdx.app.log("Viewer", "sprites: " + bank.descriptorCount() + " descriptores + "
                + bank.prefabCount() + " prefabs en " + groups.size + " imagenes; uso indexado en "
                + usage.levelCount + " niveles");
    }

    @Override
    public void render(float delta) {
        if (leaving) {
            return;
        }
        inputArmDelay -= delta;
        if (inputEnabled && inputArmDelay <= 0f) {
            handleInput();
            if (leaving) {
                return;
            }
        }
        if (!scriptedDone && scriptedKeys != null && inputArmDelay <= 0f) {
            dispatchScriptedKeys();
            if (leaving) {
                return;
            }
        }

        ScreenUtils.clear(0.045f, 0.055f, 0.085f, 1f);
        viewport.apply();
        camera.zoom = 1f;
        camera.position.set(worldWidth * 0.5f, worldHeight * 0.5f, 0f);
        camera.update();
        batch.setProjectionMatrix(camera.combined);
        shapes.setProjectionMatrix(camera.combined);

        drawChrome();
        drawPreview();
        drawAtlas();
        drawTree();
        drawTexts();

        renderedFrames++;
        if (screenshotFrame > 0 && renderedFrames >= screenshotFrame) {
            if (screenshotPath != null) {
                ScreenshotCapture.capture(screenshotPath);
            }
            Gdx.app.exit();
        }
    }

    // ------------------------------------------------------------------ seleccion

    private void moveImage(int delta) {
        if (groups.size == 0) {
            return;
        }
        groupIndex = Math.floorMod(groupIndex + delta, groups.size);
        entryIndex = 0;
        applySelection(true);
    }

    private void moveEntry(int delta) {
        ImageGroup group = group();
        if (group == null || group.entries.size == 0) {
            return;
        }
        entryIndex = Math.floorMod(entryIndex + delta, group.entries.size);
        applySelection(true);
    }

    /** Busca el sprite en el arbol (lo usa {@code -Dbounce.sprite}); si no, no cambia nada. */
    private void selectSprite(int spriteId) {
        for (int gi = 0; gi < groups.size; gi++) {
            ImageGroup group = groups.get(gi);
            for (int ei = 0; ei < group.entries.size; ei++) {
                if (group.entries.get(ei).spriteId == spriteId) {
                    groupIndex = gi;
                    entryIndex = ei;
                    return;
                }
            }
        }
        Gdx.app.log("Viewer", "el sprite " + spriteId + " no aparece en ninguna imagen");
    }

    private void applySelection(boolean rebuild) {
        ImageGroup group = group();
        if (group == null || group.entries.size == 0) {
            currentId = -1;
            frame = new Frame(-1, 0, 0, 16, 16, 0, 0, false);
            rows.clear();
            return;
        }
        entryIndex = Math.max(0, Math.min(entryIndex, group.entries.size - 1));
        Entry entry = group.entries.get(entryIndex);
        currentId = entry.spriteId;
        frameIndex = 0;
        frame = frameFor(currentId, 0, 0);
        if (frame == null) {
            frame = new Frame(-1, 0, 0, 16, 16, 0, 0, false);
        }
        if (autoZoom) {
            autoFit();
        }
        if (rebuild) {
            rebuildRows();
        }
    }

    private void changeFrame(int delta) {
        int count = drawer.frameCount(currentId);
        if (count <= 1) {
            return;
        }
        frameIndex = Math.floorMod(frameIndex + delta, count);
        Frame next = frameFor(currentId, frameIndex, 0);
        if (next != null) {
            frame = next;
            if (autoZoom) {
                autoFit();
            }
        }
    }

    private void zoomStep(int direction) {
        autoZoom = false;
        int nearest = 0;
        float best = Float.MAX_VALUE;
        for (int i = 0; i < ZOOMS.length; i++) {
            float d = Math.abs(ZOOMS[i] - zoom);
            if (d < best) {
                best = d;
                nearest = i;
            }
        }
        int next = Math.max(0, Math.min(ZOOMS.length - 1, nearest + direction));
        zoom = ZOOMS[next];
    }

    private void autoFit() {
        float availW = Math.max(16f, previewW - 16f);
        float availH = Math.max(16f, previewH - 16f);
        float best = ZOOMS[0];
        for (float z : ZOOMS) {
            if (frame.width * z <= availW && frame.height * z <= availH) {
                best = z;
            }
        }
        zoom = best;
    }

    private void back() {
        if (leaving) {
            return;
        }
        leaving = true;
        Gdx.app.log("Viewer", "volviendo al menu");
        game.openMenu();
    }

    // ------------------------------------------------------------------ entrada

    private void handleInput() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            back();
            return;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.LEFT)
                || Gdx.input.isKeyJustPressed(Input.Keys.A)) {
            moveImage(-1);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.RIGHT)
                || Gdx.input.isKeyJustPressed(Input.Keys.D)) {
            moveImage(1);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.UP)
                || Gdx.input.isKeyJustPressed(Input.Keys.W)) {
            moveEntry(-1);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.DOWN)
                || Gdx.input.isKeyJustPressed(Input.Keys.S)) {
            moveEntry(1);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.PAGE_UP)) {
            moveEntry(-10);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.PAGE_DOWN)) {
            moveEntry(10);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.HOME)) {
            groupIndex = 0;
            entryIndex = 0;
            applySelection(true);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.END)) {
            groupIndex = Math.max(0, groups.size - 1);
            entryIndex = 0;
            applySelection(true);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.PLUS)
                || Gdx.input.isKeyJustPressed(Input.Keys.EQUALS)
                || Gdx.input.isKeyJustPressed(Input.Keys.NUMPAD_ADD)) {
            zoomStep(1);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.MINUS)
                || Gdx.input.isKeyJustPressed(Input.Keys.NUMPAD_SUBTRACT)) {
            zoomStep(-1);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_0)
                || Gdx.input.isKeyJustPressed(Input.Keys.NUMPAD_0)) {
            autoZoom = true;
            autoFit();
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            changeFrame(1);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.G)) {
            grid = !grid;
        }
        int wheel = (int) Math.signum(Gdx.input.getDeltaY());
        if (wheel != 0 && pointerOverTree()) {
            scrollTree(-wheel * 3);
        }
        if (Gdx.input.justTouched()) {
            clickTree();
        }
    }

    /** {@code true} si el puntero esta sobre el panel del arbol. */
    private boolean pointerOverTree() {
        unproject.set(Gdx.input.getX(), Gdx.input.getY(), 0f);
        viewport.unproject(unproject);
        return unproject.x >= panelX && unproject.x <= panelX + PANEL_W
                && unproject.y >= panelY && unproject.y <= panelY + panelH;
    }

    /** Desplaza la ventana del arbol sin cambiar la seleccion (rueda del raton). */
    private void scrollTree(int amount) {
        int max = Math.max(0, rows.size - visibleRows());
        treeScroll = Math.max(0, Math.min(treeScroll + amount, max));
    }

    /** Selecciona la fila del arbol que hay bajo el puntero (si se pulso sobre el panel). */
    private void clickTree() {
        unproject.set(Gdx.input.getX(), Gdx.input.getY(), 0f);
        viewport.unproject(unproject);
        if (unproject.x < panelX || unproject.x > panelX + PANEL_W) {
            return;
        }
        float rowsTop = panelY + panelH - TREE_HEAD_H;
        if (unproject.y < panelY || unproject.y > rowsTop) {
            return;
        }
        int index = treeScroll + (int) ((rowsTop - unproject.y) / ROW_H);
        if (index < 0 || index >= rows.size) {
            return;
        }
        Row row = rows.get(index);
        groupIndex = row.groupIndex;
        entryIndex = row.header ? 0 : row.entryIndex;
        applySelection(true);
    }

    private void dispatchScriptedKeys() {
        scriptedDone = true;
        for (int i = 0; i < scriptedKeys.length(); i++) {
            char c = Character.toUpperCase(scriptedKeys.charAt(i));
            if (c == ',' || c == ' ') {
                continue;
            }
            Gdx.app.log("Viewer", "tecla simulada: " + c);
            switch (c) {
                case 'L':
                    moveImage(-1);
                    break;
                case 'R':
                    moveImage(1);
                    break;
                case 'U':
                    moveEntry(-1);
                    break;
                case 'D':
                    moveEntry(1);
                    break;
                case 'F':
                    changeFrame(1);
                    break;
                case 'Z':
                    zoomStep(1);
                    break;
                case 'X':
                    zoomStep(-1);
                    break;
                case '0':
                    autoZoom = true;
                    autoFit();
                    break;
                case 'G':
                    grid = !grid;
                    break;
                case 'Q':
                    back();
                    return;
                default:
                    Gdx.app.log("Viewer", "tecla simulada desconocida: " + c);
                    break;
            }
            if (leaving) {
                return;
            }
        }
    }

    // ------------------------------------------------------------------ dibujo

    private void drawChrome() {
        enableBlending();
        shapes.begin(ShapeRenderer.ShapeType.Filled);
        shapes.setColor(0.045f, 0.055f, 0.085f, 1f);
        shapes.rect(0f, 0f, worldWidth, worldHeight);

        shapes.setColor(0f, 0f, 0f, 0.35f);
        shapes.rect(0f, worldHeight - HEADER_H, worldWidth, HEADER_H);
        shapes.rect(0f, 0f, worldWidth, FOOTER_H);

        // Panel del arbol y caja de vista previa.
        shapes.setColor(0.07f, 0.085f, 0.13f, 1f);
        shapes.rect(panelX, panelY, PANEL_W, panelH);
        shapes.setColor(1f, 1f, 1f, 0.03f);
        shapes.rect(previewX - 4f, previewY - 4f, previewW + 8f, previewH + 8f);

        shapes.setColor(1f, 0.83f, 0.25f, 0.75f);
        shapes.rect(MARGIN, worldHeight - HEADER_H, worldWidth - MARGIN * 2f, 1f);
        shapes.setColor(0.25f, 0.45f, 0.6f, 0.75f);
        shapes.rect(MARGIN, FOOTER_H, worldWidth - MARGIN * 2f, 1f);
        shapes.end();

        enableBlending();
        shapes.begin(ShapeRenderer.ShapeType.Line);
        shapes.setColor(0.3f, 0.5f, 0.65f, 0.9f);
        shapes.rect(previewX, previewY, previewW, previewH);
        shapes.rect(atlasX, atlasY, atlasW, atlasH);
        shapes.setColor(1f, 0.83f, 0.25f, 0.35f);
        shapes.rect(panelX, panelY, PANEL_W, panelH);
        shapes.setColor(1f, 0.83f, 0.25f, 0.2f);
        shapes.line(panelX, panelY + panelH - TREE_HEAD_H,
                panelX + PANEL_W, panelY + panelH - TREE_HEAD_H);
        shapes.end();
    }

    /**
     * Dibuja el sprite ampliado. Se usa una camara con {@code zoom = 1 / zoom} y desplazada
     * para que el centro del recorte caiga en el centro de la caja de vista previa; el
     * {@link SpriteDrawer} sigue dibujando a tamano logico 1:1 y es la camara la que amplia.
     */
    private void drawPreview() {
        float oldZoom = camera.zoom;
        float oldX = camera.position.x;
        float oldY = camera.position.y;

        // Recorte fijo de la caja (se calcula con la camara sin zoom).
        camera.zoom = 1f;
        camera.position.set(worldWidth * 0.5f, worldHeight * 0.5f, 0f);
        camera.update();
        batch.setProjectionMatrix(camera.combined);
        ScissorStack.calculateScissors(camera, 0f, 0f,
                Gdx.graphics.getWidth(), Gdx.graphics.getHeight(),
                batch.getTransformMatrix(), previewArea, scissor);
        boolean clipped = ScissorStack.pushScissors(scissor);

        float bx = previewX + previewW * 0.5f;
        float by = previewY + previewH * 0.5f;

        camera.zoom = 1f / zoom;
        camera.position.set(
                bx - (bx - worldWidth * 0.5f) * camera.zoom,
                by - (by - worldHeight * 0.5f) * camera.zoom, 0f);
        camera.update();
        batch.setProjectionMatrix(camera.combined);
        shapes.setProjectionMatrix(camera.combined);

        float cropLeft = bx - frame.width * 0.5f;
        float cropBottom = by - frame.height * 0.5f;
        float cropTop = by + frame.height * 0.5f;

        if (grid && zoom >= 1.5f) {
            enableBlending();
            shapes.begin(ShapeRenderer.ShapeType.Line);
            shapes.setColor(1f, 1f, 1f, 0.14f);
            for (int i = 0; i <= frame.width; i++) {
                shapes.line(cropLeft + i, cropBottom, cropLeft + i, cropTop);
            }
            for (int j = 0; j <= frame.height; j++) {
                shapes.line(cropLeft, cropBottom + j, cropLeft + frame.width, cropBottom + j);
            }
            shapes.setColor(1f, 0.83f, 0.25f, 0.35f);
            for (int i = 0; i <= frame.width; i += 8) {
                shapes.line(cropLeft + i, cropBottom, cropLeft + i, cropTop);
            }
            for (int j = 0; j <= frame.height; j += 8) {
                shapes.line(cropLeft, cropBottom + j, cropLeft + frame.width, cropBottom + j);
            }
            shapes.end();
        }

        float screenX = bx - frame.width * 0.5f + frame.offsetX;
        float screenY = (worldHeight - by) - frame.height * 0.5f + frame.offsetY;

        batch.begin();
        batch.setColor(1f, 1f, 1f, 1f);
        if (currentId >= 0) {
            drawer.drawFrame(batch, currentId, frameIndex, screenX, screenY);
        }
        batch.end();

        enableBlending();
        shapes.begin(ShapeRenderer.ShapeType.Line);
        shapes.setColor(0.4f, 0.9f, 1f, 0.9f);
        shapes.rect(cropLeft, cropBottom, frame.width, frame.height);
        float pivotX = cropLeft + frame.offsetX;
        float pivotY = cropTop - frame.offsetY;
        float arm = 5f / zoom;
        shapes.setColor(1f, 0.3f, 0.9f, 1f);
        shapes.line(pivotX - arm, pivotY, pivotX + arm, pivotY);
        shapes.line(pivotX, pivotY - arm, pivotX, pivotY + arm);
        shapes.end();

        if (clipped) {
            ScissorStack.popScissors();
        }

        camera.zoom = oldZoom;
        camera.position.set(oldX, oldY, 0f);
        camera.update();
        batch.setProjectionMatrix(camera.combined);
        shapes.setProjectionMatrix(camera.combined);
    }

    /** Miniatura de la imagen completa con el recorte actual resaltado. */
    private void drawAtlas() {
        if (frame.imageId < 0) {
            return;
        }
        Texture texture = drawer.atlasTexture(frame.imageId);
        if (texture == null) {
            return;
        }
        float pad = 6f;
        float fit = Math.min((atlasW - pad * 2f) / texture.getWidth(),
                (atlasH - pad * 2f) / texture.getHeight());
        float drawW = texture.getWidth() * fit;
        float drawH = texture.getHeight() * fit;
        float drawX = atlasX + (atlasW - drawW) * 0.5f;
        float drawY = atlasY + (atlasH - drawH) * 0.5f;

        batch.begin();
        batch.setColor(1f, 1f, 1f, 1f);
        batch.draw(texture, drawX, drawY, drawW, drawH);
        batch.end();

        if (frame.compound) {
            return;
        }
        int scale = drawer.imageScale();
        float rx = drawX + frame.srcX * scale * fit;
        float ry = drawY + drawH - (frame.srcY * scale + frame.height * scale) * fit;
        float rw = frame.width * scale * fit;
        float rh = frame.height * scale * fit;

        enableBlending();
        shapes.begin(ShapeRenderer.ShapeType.Filled);
        shapes.setColor(1f, 0.83f, 0.25f, 0.22f);
        shapes.rect(rx, ry, rw, rh);
        shapes.end();

        enableBlending();
        shapes.begin(ShapeRenderer.ShapeType.Line);
        shapes.setColor(1f, 0.83f, 0.25f, 1f);
        shapes.rect(rx, ry, rw, rh);
        shapes.end();
    }

    /** Arbol de imagenes con los recortes de la imagen abierta. */
    private void drawTree() {
        float rowsTop = panelY + panelH - TREE_HEAD_H;
        int visible = visibleRows();

        // Fondos de las filas seleccionadas.
        enableBlending();
        shapes.begin(ShapeRenderer.ShapeType.Filled);
        for (int i = 0; i < visible; i++) {
            int rowIndex = treeScroll + i;
            if (rowIndex >= rows.size) {
                break;
            }
            Row row = rows.get(rowIndex);
            float rowY = rowsTop - (i + 1) * ROW_H;
            if (row.header) {
                if (row.groupIndex == groupIndex) {
                    shapes.setColor(1f, 0.83f, 0.25f, 0.16f);
                    shapes.rect(panelX + 1f, rowY, PANEL_W - 2f, ROW_H);
                    shapes.setColor(1f, 0.83f, 0.25f, 0.9f);
                    shapes.rect(panelX + 1f, rowY, 2f, ROW_H);
                }
            } else if (row.groupIndex == groupIndex && row.entryIndex == entryIndex) {
                shapes.setColor(0.35f, 0.85f, 1f, 0.22f);
                shapes.rect(panelX + 1f, rowY, PANEL_W - 2f, ROW_H);
                shapes.setColor(0.4f, 0.9f, 1f, 1f);
                shapes.rect(panelX + 1f, rowY, 2f, ROW_H);
            }
        }
        shapes.end();

        batch.begin();
        ImageGroup group = group();
        font.getData().setScale(0.42f * textScale);
        font.setColor(GOLD_R, GOLD_G, GOLD_B, 1f);
        font.draw(batch, group == null ? "Sin imagenes" : group.caption(),
                panelX + 7f, panelY + panelH - 5f);

        int maxChars = Math.max(8, (int) ((PANEL_W - 14f) / 2.6f));
        font.getData().setScale(0.38f * textScale);
        for (int i = 0; i < visible; i++) {
            int rowIndex = treeScroll + i;
            if (rowIndex >= rows.size) {
                break;
            }
            Row row = rows.get(rowIndex);
            float rowY = rowsTop - (i + 1) * ROW_H;
            if (row.header) {
                if (row.groupIndex == groupIndex) {
                    font.setColor(1f, 0.93f, 0.72f, 1f);
                } else {
                    font.setColor(0.62f, 0.82f, 0.95f, 1f);
                }
            } else if (row.groupIndex == groupIndex && row.entryIndex == entryIndex) {
                font.setColor(1f, 1f, 1f, 1f);
            } else {
                font.setColor(TEXT_R, TEXT_G, TEXT_B, 0.82f);
            }
            font.draw(batch, clip(row.label, maxChars), panelX + 8f,
                    rowY + ROW_H - 3f);
        }
        batch.end();
    }

    private void drawTexts() {
        batch.begin();

        font.getData().setScale(0.68f * textScale);
        font.setColor(GOLD_R, GOLD_G, GOLD_B, 1f);
        font.draw(batch, "VISOR DE SPRITES", MARGIN, worldHeight - 11f);

        ImageGroup group = group();
        font.getData().setScale(0.5f * textScale);
        font.setColor(0.85f, 0.95f, 1f, 1f);
        String center = group == null ? "sin sprites"
                : "Imagen " + (groupIndex + 1) + " / " + groups.size
                + "   pieza " + (entryIndex + 1) + " / " + group.entries.size;
        centered(center, worldHeight - 11f);

        font.getData().setScale(0.42f * textScale);
        font.setColor(0.55f, 0.8f, 0.95f, 1f);
        String mode = drawer.imageScale() > 1
                ? "HD x" + drawer.imageScale()
                : "ORIGINALES 1x";
        glyphs.setText(font, mode);
        font.draw(batch, glyphs, worldWidth - MARGIN - glyphs.width, worldHeight - 11f);

        font.getData().setScale(0.36f * textScale);
        font.setColor(0.75f, 0.85f, 0.9f, 1f);
        centered("IZQ/DER imagen   ARR/ABA recorte   REPAG/AVPAG +-10"
                + "   +/- zoom   0 ajustar   ESPACIO frame   G rejilla   ESC volver", 13f);

        drawInfo();

        batch.end();
    }

    /** Datos del recorte seleccionado, en la franja de la derecha del atlas. */
    private void drawInfo() {
        float x = infoX;
        float y = atlasY + atlasH - 4f;
        int maxChars = Math.max(12, (int) (infoW / 2.6f));

        ImageGroup group = group();
        Entry entry = entry();
        if (group == null || entry == null) {
            infoLine(x, y, "Sin sprites", GOLD_R, GOLD_G, GOLD_B);
            return;
        }

        String type = entry.kind < 0 ? "recorte"
                : entry.kind == Prefab.COMPOUND ? "compuesto" : "animacion";
        y = infoLine(x, y, clip("#" + currentId + "  " + type + "  ·  " + group.name,
                maxChars), GOLD_R, GOLD_G, GOLD_B);

        if (currentId < SpriteBank.FIRST_PREFAB_ID || entry.kind == Prefab.SIMPLE) {
            y = infoLine(x, y, clip("recorte " + frame.srcX + ", " + frame.srcY
                    + "   " + frame.width + " x " + frame.height, maxChars),
                    TEXT_R, TEXT_G, TEXT_B);
            y = infoLine(x, y, clip("pivote " + frame.offsetX + ", " + frame.offsetY,
                    maxChars), TEXT_R, TEXT_G, TEXT_B);
        } else if (entry.kind == Prefab.COMPOUND) {
            Prefab p = bank.prefab(currentId);
            y = infoLine(x, y, clip("caja " + frame.width + " x " + frame.height
                    + "   " + (p != null ? p.partSprite.length : 0) + " partes", maxChars),
                    TEXT_R, TEXT_G, TEXT_B);
            y = infoLine(x, y, clip("pivote caja " + frame.offsetX + ", " + frame.offsetY,
                    maxChars), TEXT_R, TEXT_G, TEXT_B);
        } else {
            Prefab p = bank.prefab(currentId);
            int count = p != null ? Math.max(1, p.frames.length) : 1;
            y = infoLine(x, y, clip("frames " + count + "   fotograma "
                    + (frameIndex + 1) + "/" + count, maxChars),
                    TEXT_R, TEXT_G, TEXT_B);
            if (p != null && p.frames.length > 0) {
                int base = p.frames[Math.floorMod(frameIndex, p.frames.length)];
                y = infoLine(x, y, clip("base #" + base, maxChars),
                        TEXT_R, TEXT_G, TEXT_B);
            }
        }

        if (!frame.compound) {
            Texture texture = frame.imageId >= 0 ? drawer.atlasTexture(frame.imageId) : null;
            y = infoLine(x, y, clip("atlas " + (texture != null
                    ? texture.getWidth() + " x " + texture.getHeight() : "?"), maxChars),
                    TEXT_R, TEXT_G, TEXT_B);
        }
        y = infoLine(x, y, clip("uso: " + usageLevels(currentId), maxChars),
                TEXT_R, TEXT_G, TEXT_B);
        String prefabs = usagePrefabs(currentId);
        if (prefabs != null) {
            infoLine(x, y, clip("prefabs: " + prefabs, maxChars), TEXT_R, TEXT_G, TEXT_B);
        }
    }

    private float infoLine(float x, float y, String text, float r, float g, float b) {
        font.getData().setScale(0.4f * textScale);
        font.setColor(r, g, b, 1f);
        font.draw(batch, text, x, y);
        return y - 12f;
    }

    private void centered(String text, float y) {
        glyphs.setText(font, text);
        font.draw(batch, glyphs, (worldWidth - glyphs.width) * 0.5f, y);
    }

    /** SpriteBatch desactiva la mezcla al terminar; ShapeRenderer no la reactiva solo. */
    private static void enableBlending() {
        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
    }

    // ------------------------------------------------------------------ arbol

    private ImageGroup group() {
        return groups.size == 0 ? null : groups.get(Math.floorMod(groupIndex, groups.size));
    }

    private Entry entry() {
        ImageGroup group = group();
        return group == null || group.entries.size == 0
                ? null : group.entries.get(Math.floorMod(entryIndex, group.entries.size));
    }

    private int visibleRows() {
        return Math.max(1, (int) ((panelH - TREE_HEAD_H) / ROW_H));
    }

    private void rebuildRows() {
        rows.clear();
        selectedRow = 0;
        int headerRow = 0;
        for (int gi = 0; gi < groups.size; gi++) {
            ImageGroup group = groups.get(gi);
            rows.add(new Row(true, gi, -1, group.headerLabel()));
            if (gi != groupIndex) {
                continue;
            }
            headerRow = rows.size - 1;
            for (int ei = 0; ei < group.entries.size; ei++) {
                rows.add(new Row(false, gi, ei, group.entries.get(ei).label));
                if (ei == entryIndex) {
                    selectedRow = rows.size - 1;
                }
            }
        }
        ensureVisible();
        if (entryIndex == 0) {
            // Al entrar en una imagen, deja su cabecera arriba para ver los recortes debajo.
            treeScroll = Math.min(headerRow, Math.max(0, rows.size - visibleRows()));
        }
    }

    private void ensureVisible() {
        int visible = visibleRows();
        if (selectedRow < treeScroll) {
            treeScroll = selectedRow;
        } else if (selectedRow >= treeScroll + visible) {
            treeScroll = selectedRow - visible + 1;
        }
        int max = Math.max(0, rows.size - visible);
        treeScroll = Math.max(0, Math.min(treeScroll, max));
    }

    private void buildGroups() {
        IntMap<ImageGroup> byImage = new IntMap<>();
        int[] spriteIds = bank.spriteIds();

        // 1) Recortes directos: descriptores y prefabs simples.
        for (int id : spriteIds) {
            if (id < SpriteBank.FIRST_PREFAB_ID) {
                SpriteDescriptor d = bank.descriptor(id);
                if (d != null) {
                    addCrop(byImage, d.imageId, id, d.srcX, d.srcY,
                            d.width, d.height, d.offsetX, d.offsetY);
                }
            } else {
                Prefab p = bank.prefab(id);
                if (p != null && p.kind == Prefab.SIMPLE) {
                    addCrop(byImage, p.imageId, id, p.srcX, p.srcY,
                            p.width, p.height, p.offsetX, p.offsetY);
                }
            }
        }

        // 2) Orden espacial: barrido del atlas de arriba abajo y de izquierda a derecha.
        groups = new Array<>();
        for (ImageGroup group : byImage.values()) {
            group.crops.sort(CROP_ORDER);
            group.buildCropEntries();
            groups.add(group);
        }
        groups.sort((a, b) -> Integer.compare(a.imageId, b.imageId));

        // 3) Compuestos y animaciones, bajo la imagen de su primer recorte.
        for (int id : spriteIds) {
            if (id < SpriteBank.FIRST_PREFAB_ID) {
                continue;
            }
            Prefab p = bank.prefab(id);
            if (p == null || p.kind == Prefab.SIMPLE) {
                continue;
            }
            int imageId = primaryImageId(id, 0);
            ImageGroup group = imageId < 0 ? null : byImage.get(imageId);
            if (group != null) {
                group.entries.add(Entry.composed(id, p));
            }
        }
    }

    private void addCrop(IntMap<ImageGroup> byImage, int imageId, int spriteId,
                         int srcX, int srcY, int width, int height, int offsetX, int offsetY) {
        if (imageId < 0 || width <= 0 || height <= 0) {
            return;
        }
        ImageGroup group = byImage.get(imageId);
        if (group == null) {
            group = new ImageGroup(imageId, nameOf(imageId));
            byImage.put(imageId, group);
        }
        group.crops.add(new Crop(spriteId, srcX, srcY, width, height, offsetX, offsetY));
    }

    private static final Comparator<Crop> CROP_ORDER = (a, b) -> {
        if (a.srcY != b.srcY) {
            return Integer.compare(a.srcY, b.srcY);
        }
        if (a.srcX != b.srcX) {
            return Integer.compare(a.srcX, b.srcX);
        }
        if (a.width != b.width) {
            return Integer.compare(b.width, a.width);
        }
        return Integer.compare(a.spriteId, b.spriteId);
    };

    // ------------------------------------------------------------------ datos

    private String nameOf(int imageId) {
        String name = bank.imageName(imageId);
        return name != null ? name : "?";
    }

    private String usageLevels(int id) {
        Array<String> list = usage.levels.get(id);
        if (list == null || list.size == 0) {
            return "-";
        }
        StringBuilder sb = new StringBuilder();
        int max = Math.min(2, list.size);
        for (int i = 0; i < max; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(list.get(i));
        }
        if (list.size > max) {
            sb.append(" +").append(list.size - max);
        }
        return sb.toString();
    }

    private String usagePrefabs(int id) {
        Array<Integer> list = usage.prefabs.get(id);
        if (list == null || list.size == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int max = Math.min(3, list.size);
        for (int i = 0; i < max; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(list.get(i));
        }
        if (list.size > max) {
            sb.append(" +").append(list.size - max);
        }
        return sb.toString();
    }

    private static String clip(String text, int max) {
        return text.length() <= max ? text : text.substring(0, max - 3) + "...";
    }

    /** Geometria del recorte que se esta mostrando (descriptor o fotograma de un prefab). */
    private Frame frameFor(int id, int animationFrame, int depth) {
        if (id < 0 || depth > 8) {
            return null;
        }
        if (id < SpriteBank.FIRST_PREFAB_ID) {
            SpriteDescriptor d = bank.descriptor(id);
            return d == null ? null : new Frame(d.imageId, d.srcX, d.srcY,
                    d.width, d.height, d.offsetX, d.offsetY, false);
        }
        Prefab p = bank.prefab(id);
        if (p == null) {
            return null;
        }
        switch (p.kind) {
            case Prefab.SIMPLE:
                return new Frame(p.imageId, p.srcX, p.srcY, p.width, p.height,
                        p.offsetX, p.offsetY, false);
            case Prefab.COMPOUND: {
                int image = p.partSprite.length > 0
                        ? primaryImageId(p.partSprite[0], depth + 1) : -1;
                return new Frame(image, 0, 0, Math.max(1, p.boxWidth),
                        Math.max(1, p.boxHeight), p.boxOffsetX, p.boxOffsetY, true);
            }
            default:
                if (p.frames.length == 0) {
                    return null;
                }
                int child = p.frames[Math.floorMod(animationFrame, p.frames.length)];
                return frameFor(child, 0, depth + 1);
        }
    }

    private int primaryImageId(int id, int depth) {
        if (id < 0 || depth > 8) {
            return -1;
        }
        if (id < SpriteBank.FIRST_PREFAB_ID) {
            SpriteDescriptor d = bank.descriptor(id);
            return d == null ? -1 : d.imageId;
        }
        Prefab p = bank.prefab(id);
        if (p == null) {
            return -1;
        }
        switch (p.kind) {
            case Prefab.SIMPLE:
                return p.imageId;
            case Prefab.COMPOUND:
                return p.partSprite.length > 0
                        ? primaryImageId(p.partSprite[0], depth + 1) : -1;
            default:
                return p.frames.length > 0
                        ? primaryImageId(p.frames[0], depth + 1) : -1;
        }
    }

    private static String tagName(int tag) {
        switch (tag) {
            case Entity.TAG_OBJECT:
                return "objeto";
            case Entity.TAG_POLYGON:
                return "poligono";
            case Entity.TAG_TRIGGER:
                return "trigger";
            case Entity.TAG_BALL:
                return "bola";
            case Entity.TAG_DECORATION:
                return "decorado";
            case Entity.TAG_WATER:
                return "agua";
            case Entity.TAG_TUBE:
                return "tubo";
            case Entity.TAG_PAD:
                return "pad";
            case Entity.TAG_COLLECTIBLE:
                return "coleccionable";
            case Entity.TAG_BALL_DECORATION:
                return "bola-decorado";
            case Entity.TAG_ENEMY:
                return "enemigo";
            default:
                return "tag" + tag;
        }
    }

    private static final class Frame {
        final int imageId;
        final int srcX;
        final int srcY;
        final int width;
        final int height;
        final int offsetX;
        final int offsetY;
        final boolean compound;

        Frame(int imageId, int srcX, int srcY, int width, int height,
              int offsetX, int offsetY, boolean compound) {
            this.imageId = imageId;
            this.srcX = srcX;
            this.srcY = srcY;
            this.width = width;
            this.height = height;
            this.offsetX = offsetX;
            this.offsetY = offsetY;
            this.compound = compound;
        }
    }

    /** Una imagen PNG con todos sus recortes y los prefabs que empiezan en ella. */
    private static final class ImageGroup {
        final int imageId;
        final String name;
        final Array<Crop> crops = new Array<>();
        final Array<Entry> entries = new Array<>();

        ImageGroup(int imageId, String name) {
            this.imageId = imageId;
            this.name = name;
        }

        void buildCropEntries() {
            entries.clear();
            for (int i = 0; i < crops.size; i++) {
                Crop crop = crops.get(i);
                entries.add(Entry.crop(crop, i + 1, crops.size));
            }
        }

        String headerLabel() {
            return "#" + imageId + "  " + name + "  (" + entries.size + ")";
        }

        /** Cabecera fija del panel: imagen abierta y cuantos recortes/prefabs tiene. */
        String caption() {
            int composed = entries.size - crops.size;
            String counts = composed > 0
                    ? crops.size + " rec + " + composed + " comp"
                    : crops.size + " rec";
            return "#" + imageId + "  " + name + "   " + counts;
        }
    }

    /** Un recorte concreto del PNG (coordenadas 1x) y el sprite que lo dibuja. */
    private static final class Crop {
        final int spriteId;
        final int srcX;
        final int srcY;
        final int width;
        final int height;
        final int offsetX;
        final int offsetY;

        Crop(int spriteId, int srcX, int srcY, int width, int height,
             int offsetX, int offsetY) {
            this.spriteId = spriteId;
            this.srcX = srcX;
            this.srcY = srcY;
            this.width = width;
            this.height = height;
            this.offsetX = offsetX;
            this.offsetY = offsetY;
        }
    }

    /** Fila del arbol: cabecera de imagen o una pieza (recorte/compuesto/animacion). */
    private static final class Entry {
        final int spriteId;
        final int kind;
        final String label;

        private Entry(int spriteId, int kind, String label) {
            this.spriteId = spriteId;
            this.kind = kind;
            this.label = label;
        }

        static Entry crop(Crop crop, int index, int count) {
            return new Entry(crop.spriteId, -1, "  rec " + index + "/" + count
                    + "  #" + crop.spriteId + "  " + crop.width + "x" + crop.height);
        }

        static Entry composed(int spriteId, Prefab prefab) {
            if (prefab.kind == Prefab.COMPOUND) {
                return new Entry(spriteId, prefab.kind, "  compuesto #" + spriteId
                        + "  " + prefab.boxWidth + "x" + prefab.boxHeight);
            }
            return new Entry(spriteId, prefab.kind, "  anim #" + spriteId
                    + "  " + Math.max(1, prefab.frames.length) + "f");
        }
    }

    private static final class Row {
        final boolean header;
        final int groupIndex;
        final int entryIndex;
        final String label;

        Row(boolean header, int groupIndex, int entryIndex, String label) {
            this.header = header;
            this.groupIndex = groupIndex;
            this.entryIndex = entryIndex;
            this.label = label;
        }
    }

    /**
     * Indice de uso: que niveles (y con que tag) y que prefabs referencian cada sprite.
     * Se construye una sola vez y se cachea entre aperturas del visor.
     */
    private static final class Usage {

        private static Usage cached;

        final IntMap<Array<String>> levels = new IntMap<>();
        final IntMap<Array<Integer>> prefabs = new IntMap<>();
        int levelCount;

        static Usage cached(String spritesJson) {
            if (cached == null) {
                cached = build(spritesJson);
            }
            return cached;
        }

        private static Usage build(String spritesJson) {
            Usage usage = new Usage();
            JsonValue root = new JsonReader().parse(spritesJson);
            JsonValue prefabs = root.get("prefabs");
            if (prefabs != null) {
                for (JsonValue v = prefabs.child; v != null; v = v.next) {
                    int prefabId = Integer.parseInt(v.name);
                    int kind = v.getInt("kind", Prefab.SIMPLE);
                    if (kind == Prefab.COMPOUND) {
                        JsonValue parts = v.get("parts");
                        if (parts != null) {
                            for (JsonValue p = parts.child; p != null; p = p.next) {
                                usage.addPrefab(p.getInt("sprite", -1), prefabId);
                            }
                        }
                    } else if (kind != Prefab.SIMPLE) {
                        JsonValue frames = v.get("frames");
                        if (frames != null) {
                            for (JsonValue f = frames.child; f != null; f = f.next) {
                                usage.addPrefab(f.asInt(), prefabId);
                            }
                        }
                    }
                }
            }

            if (Gdx.files != null) {
                for (String level : LevelCatalog.levels()) {
                    FileHandle file = Gdx.files.internal("levels/" + level + ".json");
                    if (!file.exists()) {
                        continue;
                    }
                    usage.levelCount++;
                    JsonValue levelJson = new JsonReader().parse(file);
                    JsonValue objects = levelJson.get("objects");
                    if (objects == null) {
                        continue;
                    }
                    for (JsonValue o = objects.child; o != null; o = o.next) {
                        int tag = o.getInt("tag", 0);
                        JsonValue sprites = o.get("sprites");
                        if (sprites != null) {
                            for (JsonValue s = sprites.child; s != null; s = s.next) {
                                usage.addLevel(s.getInt("sprite", -1),
                                        level + "/" + tagName(tag));
                            }
                        }
                        JsonValue pad = o.get("pad");
                        if (pad != null) {
                            usage.addLevel(pad.getInt("sprite", -1), level + "/pad");
                        }
                    }
                }
            }
            return usage;
        }

        private void addLevel(int id, String use) {
            if (id < 0) {
                return;
            }
            Array<String> list = levels.get(id);
            if (list == null) {
                list = new Array<>();
                levels.put(id, list);
            }
            if (!list.contains(use, false)) {
                list.add(use);
            }
        }

        private void addPrefab(int id, int prefabId) {
            if (id < 0) {
                return;
            }
            Array<Integer> list = prefabs.get(id);
            if (list == null) {
                list = new Array<>();
                prefabs.put(id, list);
            }
            if (!list.contains(prefabId, false)) {
                list.add(prefabId);
            }
        }
    }

    // ------------------------------------------------------------------ layout / ciclo de vida

    private void syncWorldSize() {
        worldWidth = viewport.getWorldWidth();
        worldHeight = viewport.getWorldHeight();
    }

    private void layout() {
        panelX = worldWidth - MARGIN - PANEL_W;
        panelY = FOOTER_H + 4f;
        panelH = Math.max(60f, worldHeight - HEADER_H - panelY - 4f);

        float leftW = Math.max(80f, panelX - MARGIN - 8f);
        float bottomY = FOOTER_H + 4f;

        atlasX = MARGIN;
        atlasY = bottomY;
        atlasW = Math.min(ATLAS_W, leftW * 0.5f);
        atlasH = BOTTOM_H;

        infoX = atlasX + atlasW + 8f;
        infoW = Math.max(40f, leftW - atlasW - 8f);

        previewX = MARGIN;
        previewY = bottomY + BOTTOM_H + 6f;
        previewW = leftW;
        previewH = Math.max(40f, worldHeight - HEADER_H - 4f - previewY);
        previewArea.set(previewX, previewY, previewW, previewH);

        if (rows.size > 0) {
            ensureVisible();
        }
    }

    @Override
    public void resize(int width, int height) {
        if (viewport == null) {
            return;
        }
        viewport.update(width, height, true);
        syncWorldSize();
        layout();
        if (transform != null) {
            transform.resize(worldWidth, worldHeight);
        }
        if (autoZoom && frame != null) {
            autoFit();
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
        if (drawer != null) {
            drawer.dispose();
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
