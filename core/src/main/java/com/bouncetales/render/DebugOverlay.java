package com.bouncetales.render;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Disposable;
import com.bouncetales.physics.BallBody;
import com.bouncetales.physics.CollisionWorld;
import com.bouncetales.world.Entity;
import com.bouncetales.world.Level;
import com.bouncetales.world.entity.Collectible;
import com.bouncetales.world.entity.Enemy;
import com.bouncetales.world.entity.LevelEntities;
import com.bouncetales.world.entity.Pad;
import com.bouncetales.world.entity.Tube;
import com.bouncetales.world.entity.Water;
import com.bouncetales.world.script.Trigger;
import com.bouncetales.world.script.TriggerVM;

/**
 * Superposicion de depuracion avanzada activada con F1.
 *
 * <p>Muestra visualmente:
 * <ul>
 *   <li>Aristas de colision del terreno y obstaculos (rojo).</li>
 *   <li>Hitbox y vector de velocidad de la bola (verde/cian).</li>
 *   <li>Cajas de triggers (azul = idle, amarillo = armado, verde = bola adentro, gris = desactivado)
 *       con etiqueta explicativa de como se activan (al entrar / al salir, repetible / 1-vez)
 *       y los eventos/acciones que disparan.</li>
 *   <li>Hitboxes de enemigos (patrulla, letal, topo, persecucion) y rutas de patrullaje.</li>
 *   <li>Superficies de rebote de pads y sus fuerzas.</li>
 *   <li>Radios de recogida de coleccionables.</li>
 *   <li>Zonas de agua/corrientes y tubos lanzadores con sus direcciones.</li>
 *   <li>Panel HUD superior con estado en tiempo real de triggers activos.</li>
 * </ul>
 */
public final class DebugOverlay implements Disposable {

    public static final int MODE_OFF = 0;
    public static final int MODE_EXTENDED = 1;
    public static final int MODE_HITBOXES_ONLY = 2;

    private static final Color COLOR_COL_LINE = new Color(1f, 0.15f, 0.15f, 1f);
    private static final Color COLOR_BALL = new Color(0.1f, 1f, 0.2f, 1f);
    private static final Color COLOR_BALL_VEL = new Color(0.1f, 0.8f, 1f, 1f);
    private static final Color COLOR_BALL_NORM = new Color(1f, 1f, 0.1f, 1f);

    private static final Color COLOR_TRIG_IDLE = new Color(0f, 0.75f, 1f, 1f);
    private static final Color COLOR_TRIG_ARMED = new Color(1f, 0.75f, 0f, 1f);
    private static final Color COLOR_TRIG_INSIDE = new Color(0.1f, 1f, 0.5f, 1f);
    private static final Color COLOR_TRIG_DISABLED = new Color(0.5f, 0.5f, 0.5f, 0.5f);
    private static final Color COLOR_TRIG_PAUSED = new Color(0.85f, 0.3f, 0.85f, 0.8f);

    private static final Color COLOR_PAD = new Color(0.2f, 1f, 0.4f, 1f);
    private static final Color COLOR_ITEM_PENDING = new Color(1f, 0.85f, 0.1f, 1f);
    private static final Color COLOR_ITEM_COLLECTED = new Color(0.45f, 0.45f, 0.45f, 0.4f);
    private static final Color COLOR_WATER = new Color(0.15f, 0.6f, 1f, 0.8f);
    private static final Color COLOR_TUBE = new Color(0.85f, 0.3f, 1f, 1f);

    private static final Color COLOR_ENEMY_PATROL = new Color(1f, 0.55f, 0f, 1f);
    private static final Color COLOR_ENEMY_LETHAL = new Color(1f, 0.15f, 0.15f, 1f);
    private static final Color COLOR_ENEMY_BLINK = new Color(1f, 0.85f, 0.1f, 1f);
    private static final Color COLOR_ENEMY_CHASE = new Color(1f, 0.1f, 0.6f, 1f);

    private static final Color COLOR_TEXT_WHITE = new Color(1f, 1f, 1f, 1f);
    private static final Color COLOR_TEXT_YELLOW = new Color(1f, 0.95f, 0.3f, 1f);
    private static final Color COLOR_TEXT_GREEN = new Color(0.3f, 1f, 0.4f, 1f);
    private static final Color COLOR_TEXT_CYAN = new Color(0.3f, 0.9f, 1f, 1f);
    private static final Color COLOR_TEXT_ORANGE = new Color(1f, 0.7f, 0.2f, 1f);

    private final FontManager.UiFont uiFont;
    private final BitmapFont font;
    private final float baseScale;
    private final GlyphLayout layout = new GlyphLayout();

    // Temporales para evitar recoleccion de basura
    private final Vector2 p0 = new Vector2();
    private final Vector2 p1 = new Vector2();
    private final Vector2 p2 = new Vector2();
    private final Vector2 p3 = new Vector2();
    private final Vector2 w0 = new Vector2();
    private final Vector2 w1 = new Vector2();
    private final Vector2 w2 = new Vector2();
    private final Vector2 w3 = new Vector2();

    public DebugOverlay() {
        this.uiFont = FontManager.createUiFont();
        this.font = uiFont.font;
        this.baseScale = uiFont.baseScale;
    }

    public static String modeName(int mode) {
        switch (mode) {
            case MODE_EXTENDED:
                return "EXTENDIDO (Hitboxes + Triggers + Eventos + Textos)";
            case MODE_HITBOXES_ONLY:
                return "HITBOXES LIMPIAS (Solo lineas)";
            case MODE_OFF:
            default:
                return "DESACTIVADO";
        }
    }

    public void render(ShapeRenderer shapes, SpriteBatch batch, ScreenTransform transform,
                       OrthographicCamera camera, Level level, LevelEntities levelEntities,
                       TriggerVM triggerVM, CollisionWorld collisionWorld, BallBody ball,
                       int mode) {
        if (mode == MODE_OFF) {
            return;
        }

        float screenW = transform.width;
        float screenH = transform.height;

        // 1. DIBUJO DE FORMAS Y LINEAS (ShapeRenderer)
        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);

        // --- Cajas rellenas semitransparentes de Triggers ---
        shapes.begin(ShapeRenderer.ShapeType.Filled);
        if (triggerVM != null) {
            for (Trigger t : triggerVM.triggers()) {
                if (t.entity.detached || t.data == null) {
                    continue;
                }
                transformTriggerBox(t, transform);
                // Si la bola esta adentro o esta armado, colorear con mas intensidad
                if (t.inside) {
                    shapes.setColor(0.1f, 1f, 0.5f, 0.28f);
                    fillQuad(shapes, w0, w1, w2, w3);
                } else if (t.state == Trigger.ARMED) {
                    shapes.setColor(1f, 0.75f, 0f, 0.25f);
                    fillQuad(shapes, w0, w1, w2, w3);
                } else if (t.state == Trigger.IDLE) {
                    shapes.setColor(0f, 0.65f, 1f, 0.10f);
                    fillQuad(shapes, w0, w1, w2, w3);
                }
            }
        }
        shapes.end();

        // --- Lineas de Colision del mapa (gestiona su propio begin/end) ---
        if (collisionWorld != null) {
            collisionWorld.debugDraw(shapes, transform);
        }

        // --- Hitboxes de Entidades y Triggers ---
        shapes.begin(ShapeRenderer.ShapeType.Line);

        // B) Triggers (bordes y aspas de activacion)
        if (triggerVM != null) {
            for (Trigger t : triggerVM.triggers()) {
                if (t.entity.detached || t.data == null) {
                    continue;
                }
                transformTriggerBox(t, transform);

                Color trigColor;
                if (t.state == Trigger.DISABLED) {
                    trigColor = COLOR_TRIG_DISABLED;
                } else if (t.inside) {
                    trigColor = COLOR_TRIG_INSIDE;
                } else if (t.state == Trigger.ARMED) {
                    trigColor = COLOR_TRIG_ARMED;
                } else if (t.state == Trigger.PAUSED) {
                    trigColor = COLOR_TRIG_PAUSED;
                } else {
                    trigColor = COLOR_TRIG_IDLE;
                }

                shapes.setColor(trigColor);
                drawQuadLines(shapes, w0, w1, w2, w3);

                // Si esta armado o la bola esta adentro, dibujamos una cruz 'X'
                if (t.inside || t.state == Trigger.ARMED) {
                    shapes.line(w0.x, w0.y, w2.x, w2.y);
                    shapes.line(w1.x, w1.y, w3.x, w3.y);
                }
            }
        }

        // C) Entidades interactivas (Pads, Enemigos, Items, Tubos, Agua)
        if (levelEntities != null) {
            // Pads
            for (Pad pad : levelEntities.pads) {
                if (pad.entity.detached) continue;
                shapes.setColor(COLOR_PAD);
                transformLocalBox(pad.entity, Pad.MIN_X, 0f, Pad.MAX_X, Pad.SURFACE_Y, transform);
                drawQuadLines(shapes, w0, w1, w2, w3);
                // Linea de rebote destacada (superficie superior)
                shapes.line(w3.x, w3.y, w2.x, w2.y);
            }

            // Enemigos
            for (Enemy enemy : levelEntities.enemies) {
                if (!enemy.alive || enemy.entity.detached) continue;
                Color ec = enemy.kind == Enemy.KIND_LETHAL ? COLOR_ENEMY_LETHAL
                        : enemy.kind == Enemy.KIND_BLINK ? COLOR_ENEMY_BLINK
                        : enemy.kind == Enemy.KIND_CHASE ? COLOR_ENEMY_CHASE
                        : COLOR_ENEMY_PATROL;
                shapes.setColor(ec);
                int hw = Enemy.HALF_WIDTH[enemy.kind];
                int h = Enemy.HEIGHT[enemy.kind];
                transformLocalBox(enemy.entity, -hw, 0f, hw, h, transform);
                drawQuadLines(shapes, w0, w1, w2, w3);

                // Si tiene ruta de patrulla, dibujamos la linea de patrulla
                if (enemy.entity.enemyPath != null && enemy.entity.enemyPath.length >= 4) {
                    float[] path = enemy.entity.enemyPath;
                    float ax = enemy.entity.initialLocal.m02 + path[0];
                    float ay = enemy.entity.initialLocal.m12 + path[1];
                    float bx = enemy.entity.initialLocal.m02 + path[2];
                    float by = enemy.entity.initialLocal.m12 + path[3];
                    float sax = transform.screenX(ax);
                    float say = transform.glY(transform.screenY(ay));
                    float sbx = transform.screenX(bx);
                    float sby = transform.glY(transform.screenY(by));
                    shapes.setColor(1f, 1f, 0f, 0.7f);
                    shapes.line(sax, say, sbx, sby);
                    shapes.circle(sax, say, 3f * transform.scale, 8);
                    shapes.circle(sbx, sby, 3f * transform.scale, 8);
                }
            }

            // Coleccionables (items)
            for (Collectible item : levelEntities.collectibles) {
                float ix = transform.screenX(item.entity.worldX());
                float iy = transform.glY(transform.screenY(item.entity.worldY()));
                float ir = Collectible.RADIUS * transform.scale;
                if (item.isCollected()) {
                    shapes.setColor(COLOR_ITEM_COLLECTED);
                } else {
                    shapes.setColor(COLOR_ITEM_PENDING);
                }
                shapes.circle(ix, iy, ir, 16);
            }

            // Agua
            for (Water water : levelEntities.waters) {
                if (water.entity.detached || water.data == null) continue;
                shapes.setColor(COLOR_WATER);
                transformLocalBox(water.entity, water.data.x0, water.data.bottom,
                        water.data.x1, water.data.surface, transform);
                drawQuadLines(shapes, w0, w1, w2, w3);
            }

            // Tubos lanzadores
            for (Tube tube : levelEntities.tubes) {
                if (tube.entity.detached) continue;
                shapes.setColor(COLOR_TUBE);
                transformLocalBox(tube.entity, -Tube.HALF_EXTENT, -Tube.HALF_EXTENT,
                        Tube.HALF_EXTENT, Tube.HALF_EXTENT, transform);
                drawQuadLines(shapes, w0, w1, w2, w3);

                // Flecha de direccion de salida
                tube.entity.localToWorld(0f, 0f, p0);
                tube.entity.localToWorld(80f, 0f, p1);
                float tx0 = transform.screenX(p0.x);
                float ty0 = transform.glY(transform.screenY(p0.y));
                float tx1 = transform.screenX(p1.x);
                float ty1 = transform.glY(transform.screenY(p1.y));
                shapes.line(tx0, ty0, tx1, ty1);
                shapes.circle(tx1, ty1, 2.5f, 6);
            }
        }

        // D) Bola (circulo de radio + velocidad + normal)
        if (ball != null) {
            float bx = transform.screenX(ball.x);
            float by = transform.glY(transform.screenY(ball.y));
            float radius = ball.radius() * transform.scale;

            shapes.setColor(COLOR_BALL);
            shapes.circle(bx, by, radius, 24);

            // Normal de contacto si esta tocando algo
            if (ball.normalX != 0f || ball.normalY != 0f) {
                shapes.setColor(COLOR_BALL_NORM);
                shapes.line(bx, by, bx + ball.normalX * radius, by + ball.normalY * radius);
            }

            // Vector de velocidad
            shapes.setColor(COLOR_BALL_VEL);
            shapes.line(bx, by, bx + ball.vx * 0.12f * transform.scale,
                    by + ball.vy * 0.12f * transform.scale);
        }

        shapes.end();
        Gdx.gl.glDisable(GL20.GL_BLEND);

        // 2. TEXTOS Y ETIQUETAS FLOTANTES (Solo en MODO EXTENDIDO)
        if (mode == MODE_EXTENDED && batch != null) {
            batch.begin();
            font.getData().setScale(baseScale * 0.40f);

            // A) Etiquetas en Triggers
            if (triggerVM != null) {
                for (Trigger t : triggerVM.triggers()) {
                    if (t.entity.detached || t.data == null) continue;
                    transformTriggerBox(t, transform);
                    float topY = Math.max(Math.max(w0.y, w1.y), Math.max(w2.y, w3.y));
                    float leftX = Math.min(Math.min(w0.x, w1.x), Math.min(w2.x, w3.x));

                    if (!isNearScreen(leftX, topY, screenW, screenH)) {
                        continue;
                    }

                    String stateStr = t.state == Trigger.IDLE ? "IDLE"
                            : t.state == Trigger.ARMED ? "ARMED"
                            : t.state == Trigger.DISABLED ? "DESACTIVADO" : "PAUSADO";

                    String modeAStr = t.data.modeA == 0 ? "ENTRADA" : "SALIDA";
                    String modeBStr = t.data.modeB == 1 ? "REPETIBLE" : "1-VEZ";
                    String filterStr = t.data.filterObject >= 0 ? " [Filtro #" + t.data.filterObject + "]" : "";

                    Color headerColor = t.inside ? COLOR_TEXT_GREEN
                            : t.state == Trigger.ARMED ? COLOR_TEXT_YELLOW : COLOR_TEXT_CYAN;

                    String line1 = "[TRIG #" + t.entity.index + "] " + stateStr + " | " + modeAStr + " | " + modeBStr + filterStr;
                    String line2 = "Accion: " + describeTriggerActions(t);

                    drawText(batch, line1, leftX, topY + 18f, headerColor);
                    drawText(batch, line2, leftX, topY + 9f, COLOR_TEXT_WHITE);
                    if (t.inside) {
                        drawText(batch, ">>> BOLA ADENTRO <<<", leftX, topY + 27f, COLOR_TEXT_GREEN);
                    }
                }
            }

            // B) Etiquetas en Entidades
            if (levelEntities != null) {
                // Pads
                for (Pad pad : levelEntities.pads) {
                    if (pad.entity.detached) continue;
                    float sx = transform.screenX(pad.entity.worldX());
                    float sy = transform.glY(transform.screenY(pad.entity.worldY()));
                    if (isNearScreen(sx, sy, screenW, screenH)) {
                        drawText(batch, "PAD [" + pad.strength + "%]", sx - 25f, sy + 30f, COLOR_TEXT_GREEN);
                    }
                }

                // Enemigos
                for (Enemy enemy : levelEntities.enemies) {
                    if (!enemy.alive || enemy.entity.detached) continue;
                    float sx = transform.screenX(enemy.entity.worldX());
                    float sy = transform.glY(transform.screenY(enemy.entity.worldY()));
                    if (isNearScreen(sx, sy, screenW, screenH)) {
                        String kindName = enemy.kind == Enemy.KIND_PATROL ? "Patrulla"
                                : enemy.kind == Enemy.KIND_LETHAL ? "Letal"
                                : enemy.kind == Enemy.KIND_BLINK ? "Topo" : "Persecucion";
                        drawText(batch, "ENEMIGO T#" + enemy.kind + " (" + kindName + ")",
                                sx - 30f, sy + 45f, COLOR_TEXT_ORANGE);
                    }
                }

                // Items
                for (Collectible item : levelEntities.collectibles) {
                    if (item.isCollected()) continue;
                    float sx = transform.screenX(item.entity.worldX());
                    float sy = transform.glY(transform.screenY(item.entity.worldY()));
                    if (isNearScreen(sx, sy, screenW, screenH)) {
                        drawText(batch, "ITEM #" + item.entity.index, sx - 15f, sy + 20f, COLOR_TEXT_YELLOW);
                    }
                }

                // Tubos
                for (Tube tube : levelEntities.tubes) {
                    if (tube.entity.detached) continue;
                    float sx = transform.screenX(tube.entity.worldX());
                    float sy = transform.glY(transform.screenY(tube.entity.worldY()));
                    if (isNearScreen(sx, sy, screenW, screenH)) {
                        drawText(batch, "TUBO [Potencia " + tube.power + "]", sx - 30f, sy + 25f, COLOR_TEXT_CYAN);
                    }
                }
            }

            // C) Bola
            if (ball != null) {
                float bx = transform.screenX(ball.x);
                float by = transform.glY(transform.screenY(ball.y));
                drawText(batch, String.format("BOLA (vx:%.0f vy:%.0f)", ball.vx, ball.vy),
                        bx - 30f, by + ball.radius() * transform.scale + 12f, COLOR_TEXT_GREEN);
            }

            // D) Panel HUD Superior Izquierdo
            drawTopHud(batch, triggerVM, levelEntities, screenW, screenH);

            batch.end();
        }
    }

    private void drawTopHud(SpriteBatch batch, TriggerVM triggerVM, LevelEntities entities,
                            float screenW, float screenH) {
        font.getData().setScale(baseScale * 0.44f);
        float hudX = 8f;
        float hudY = screenH - 8f;

        drawText(batch, "F1: MODO DEBUG EXTENDIDO (F1 para cambiar modo)", hudX, hudY, COLOR_TEXT_YELLOW);

        int armedCount = 0;
        int totalTriggers = 0;
        Trigger insideTrigger = null;

        if (triggerVM != null) {
            Array<Trigger> triggers = triggerVM.triggers();
            totalTriggers = triggers.size;
            for (Trigger t : triggers) {
                if (t.state == Trigger.ARMED) {
                    armedCount++;
                }
                if (t.inside && insideTrigger == null) {
                    insideTrigger = t;
                }
            }
        }

        int enemies = entities != null ? entities.enemies.size : 0;
        int pads = entities != null ? entities.pads.size : 0;
        int itemsTotal = entities != null ? entities.total() : 0;
        int itemsCollected = entities != null ? entities.collected() : 0;

        String stats = String.format("Triggers: %d (Armados: %d) | Enemigos: %d | Pads: %d | Items: %d/%d",
                totalTriggers, armedCount, enemies, pads, itemsCollected, itemsTotal);
        drawText(batch, stats, hudX, hudY - 10f, COLOR_TEXT_WHITE);

        if (insideTrigger != null) {
            String act = describeTriggerActions(insideTrigger);
            String modeStr = (insideTrigger.data.modeA == 0 ? "ENTRADA" : "SALIDA")
                    + (insideTrigger.data.modeB == 1 ? ", REPETIBLE" : ", 1-VEZ");
            String info = String.format(">>> BOLA EN TRIGGER #%d [%s] -> %s",
                    insideTrigger.entity.index, modeStr, act);
            drawText(batch, info, hudX, hudY - 20f, COLOR_TEXT_GREEN);
        }
    }

    private void transformTriggerBox(Trigger t, ScreenTransform transform) {
        transformLocalBox(t.entity, t.data.minX, t.data.minY, t.data.maxX, t.data.maxY, transform);
    }

    private void transformLocalBox(Entity entity, float minX, float minY, float maxX, float maxY,
                                   ScreenTransform transform) {
        p0.set(minX, minY);
        p1.set(maxX, minY);
        p2.set(maxX, maxY);
        p3.set(minX, maxY);

        entity.localToWorld(p0.x, p0.y, w0);
        entity.localToWorld(p1.x, p1.y, w1);
        entity.localToWorld(p2.x, p2.y, w2);
        entity.localToWorld(p3.x, p3.y, w3);

        w0.set(transform.screenX(w0.x), transform.glY(transform.screenY(w0.y)));
        w1.set(transform.screenX(w1.x), transform.glY(transform.screenY(w1.y)));
        w2.set(transform.screenX(w2.x), transform.glY(transform.screenY(w2.y)));
        w3.set(transform.screenX(w3.x), transform.glY(transform.screenY(w3.y)));
    }

    private void drawQuadLines(ShapeRenderer shapes, Vector2 v0, Vector2 v1, Vector2 v2, Vector2 v3) {
        shapes.line(v0.x, v0.y, v1.x, v1.y);
        shapes.line(v1.x, v1.y, v2.x, v2.y);
        shapes.line(v2.x, v2.y, v3.x, v3.y);
        shapes.line(v3.x, v3.y, v0.x, v0.y);
    }

    private void fillQuad(ShapeRenderer shapes, Vector2 v0, Vector2 v1, Vector2 v2, Vector2 v3) {
        shapes.triangle(v0.x, v0.y, v1.x, v1.y, v2.x, v2.y);
        shapes.triangle(v0.x, v0.y, v2.x, v2.y, v3.x, v3.y);
    }

    private boolean isNearScreen(float sx, float sy, float screenW, float screenH) {
        return sx >= -80f && sx <= screenW + 80f && sy >= -80f && sy <= screenH + 80f;
    }

    private void drawText(SpriteBatch batch, String text, float x, float y, Color color) {
        font.setColor(0f, 0f, 0f, 0.9f);
        font.draw(batch, text, x + 1f, y - 1f);
        font.setColor(color);
        font.draw(batch, text, x, y);
    }

    /**
     * Resume en espanol los opcodes y acciones que contiene un Trigger.
     */
    public static String describeTriggerActions(Trigger t) {
        if (t.programs == null || t.programs.length == 0) {
            return "Sin accion";
        }
        Array<String> actions = new Array<>(4);
        for (byte[] c : t.programs) {
            if (c == null || c.length == 0) {
                continue;
            }
            int op = c[0] & 0xFF;
            switch (op) {
                case 0: // OP_SOUND
                    if (c.length >= 3) {
                        actions.add("Sonido #" + s16(c, 1));
                    }
                    break;
                case 1: // OP_ANIMATE
                    if (c.length >= 3) {
                        actions.add("Animar ent #" + s16(c, 1));
                    }
                    break;
                case 2: // OP_SET_IDLE
                    if (c.length >= 2) actions.add("Reiniciar T#" + (c[1] & 0xFF));
                    break;
                case 3: // OP_SET_DISABLED
                    if (c.length >= 2) actions.add("Desactivar T#" + (c[1] & 0xFF));
                    break;
                case 4: // OP_SET_ARMED
                    if (c.length >= 2) actions.add("Armar T#" + (c[1] & 0xFF));
                    break;
                case 5: // OP_SET_PAUSED
                    if (c.length >= 2) actions.add("Pausar T#" + (c[1] & 0xFF));
                    break;
                case 6: // OP_WAIT
                    if (c.length >= 3) {
                        actions.add("Espera " + s16(c, 1) + "ms");
                    }
                    break;
                case 16: // OP_MOVE
                    actions.add("Mover objeto");
                    break;
                case 17: // OP_ROTATE
                    actions.add("Rotar objeto");
                    break;
                case 18: // OP_SET_POS
                    actions.add("Posicionar");
                    break;
                case 19: // OP_REPARENT
                    actions.add("Reparentar");
                    break;
                case 20: // OP_DELETE
                    if (c.length >= 3) {
                        actions.add("Eliminar ent #" + s16(c, 1));
                    }
                    break;
                case 25: // OP_CHECKPOINT
                    actions.add("CHECKPOINT");
                    break;
                case 26: // OP_KICK
                    if (c.length >= 7) {
                        actions.add("Impulso (" + s16(c, 3) + ", " + s16(c, 5) + ")");
                    } else {
                        actions.add("Impulso bola");
                    }
                    break;
                case 27: // OP_FORCE
                    actions.add("Fuerza continua");
                    break;
                case 28: // OP_VELOCITY
                    actions.add("Fijar velocidad");
                    break;
                case 29: // OP_FLAGS
                    actions.add("Romper Muro / Solid");
                    break;
                case 30: // OP_CAMERA
                    if (c.length >= 3) {
                        actions.add("Camara a ent #" + s16(c, 1));
                    }
                    break;
                case 31: // OP_SPRING
                case 32: // OP_SPRING_RESET
                    actions.add("Muelle de camara");
                    break;
                default:
                    break;
            }
        }
        if (actions.size == 0) {
            return "Logica / Variables (" + t.programs.length + " prog)";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < actions.size && i < 3; i++) {
            if (i > 0) sb.append(", ");
            sb.append(actions.get(i));
        }
        if (actions.size > 3) {
            sb.append(" (+").append(actions.size - 3).append(" mas)");
        }
        return sb.toString();
    }

    private static int s16(byte[] b, int i) {
        return (short) ((b[i] << 8) | (b[i + 1] & 0xFF));
    }

    @Override
    public void dispose() {
        if (uiFont != null) {
            uiFont.dispose();
        }
    }
}
