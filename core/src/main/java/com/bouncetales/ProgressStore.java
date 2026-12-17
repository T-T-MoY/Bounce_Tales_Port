package com.bouncetales;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.bouncetales.asset.LevelCatalog;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Progreso del jugador guardado en {@link Preferences}.
 *
 * <p>El original guardaba el estado en un {@code RecordStore} ({@code n.m41d()},
 * {@code p.a(String, byte[])}). El port usa las preferencias de libGDX para no depender de la
 * plataforma: niveles completados, mejor tiempo de cada nivel y ultimo nivel jugado.
 *
 * <p>No se bloquean niveles: el selector permite jugar cualquiera, como en el menu de pruebas
 * anterior, pero la pantalla principal muestra el progreso y "Continuar" reanuda el ultimo nivel.
 */
public final class ProgressStore {

    private static final String PREFS_NAME = "bounce-tales";
    private static final String KEY_COMPLETED = "progress.completed";
    private static final String KEY_LAST = "progress.last";
    private static final String KEY_BEST_PREFIX = "progress.best.";

    private ProgressStore() {
    }

    private static Preferences prefs() {
        return Gdx.app.getPreferences(PREFS_NAME);
    }

    /** Niveles completados en esta instalacion (en el orden en que se guardaron). */
    public static synchronized List<String> completedLevels() {
        String raw = prefs().getString(KEY_COMPLETED, "");
        List<String> result = new ArrayList<>();
        if (raw.isEmpty()) {
            return result;
        }
        for (String part : raw.split(",")) {
            String name = part.trim();
            if (!name.isEmpty() && !result.contains(name)) {
                result.add(name);
            }
        }
        return result;
    }

    public static synchronized boolean isCompleted(String levelName) {
        return levelName != null && completedLevels().contains(levelName);
    }

    public static synchronized int completedCount() {
        return completedLevels().size();
    }

    public static synchronized boolean hasProgress() {
        return !completedLevels().isEmpty() || lastLevel() != null;
    }

    /**
     * Marca un nivel como completado y guarda el mejor tiempo. Solo se conserva el tiempo
     * mas bajo de cada nivel.
     */
    public static synchronized void complete(String levelName, float seconds) {
        if (levelName == null) {
            return;
        }
        List<String> completed = completedLevels();
        if (!completed.contains(levelName)) {
            completed.add(levelName);
            StringBuilder joined = new StringBuilder();
            for (String name : completed) {
                if (joined.length() > 0) {
                    joined.append(',');
                }
                joined.append(name);
            }
            Preferences p = prefs();
            p.putString(KEY_COMPLETED, joined.toString());
            p.putString(KEY_LAST, levelName);
            p.flush();
        }
        if (seconds > 0f) {
            Preferences p = prefs();
            String key = KEY_BEST_PREFIX + levelName;
            float best = p.getFloat(key, -1f);
            if (best <= 0f || seconds < best) {
                p.putFloat(key, seconds);
                p.flush();
            }
        }
        if (Gdx.app != null) {
            Gdx.app.log("Progress", "completado " + levelName + " en "
                    + formatTime(seconds) + " (" + completedCount() + "/"
                    + LevelCatalog.levels().size() + ")");
        }
    }

    /** Recuerda el nivel que el jugador acaba de empezar (para "Continuar"). */
    public static synchronized void markStarted(String levelName) {
        if (levelName == null) {
            return;
        }
        Preferences p = prefs();
        p.putString(KEY_LAST, levelName);
        p.flush();
    }

    /**
     * Ultimo nivel jugado. Si no hay ninguno, devuelve el primer nivel sin completar (o el
     * primero de todos) para que "Continuar" siempre tenga un destino util.
     */
    public static synchronized String lastLevel() {
        String last = prefs().getString(KEY_LAST, null);
        if (last != null && !last.isEmpty()) {
            return last;
        }
        return suggestedLevel();
    }

    /** Primer nivel sin completar, o el ultimo si ya se completaron todos. */
    public static synchronized String suggestedLevel() {
        List<String> levels = LevelCatalog.levels();
        if (levels.isEmpty()) {
            return null;
        }
        List<String> completed = completedLevels();
        for (String level : levels) {
            if (!completed.contains(level)) {
                return level;
            }
        }
        return levels.get(levels.size() - 1);
    }

    /** Mejor tiempo en segundos del nivel, o {@code -1} si aun no se completo. */
    public static synchronized float bestTime(String levelName) {
        if (levelName == null) {
            return -1f;
        }
        return prefs().getFloat(KEY_BEST_PREFIX + levelName, -1f);
    }

    /** Borra solo las claves de progreso (respeta audio y calidad de sprites). */
    public static synchronized void reset() {
        Preferences p = prefs();
        p.remove(KEY_COMPLETED);
        p.remove(KEY_LAST);
        for (String level : LevelCatalog.levels()) {
            p.remove(KEY_BEST_PREFIX + level);
        }
        p.flush();
        if (Gdx.app != null) {
            Gdx.app.log("Progress", "progreso borrado");
        }
    }

    /** Formatea segundos como {@code MM:SS} (o {@code --:--} si no hay tiempo). */
    public static String formatTime(float seconds) {
        if (seconds < 0f) {
            return "--:--";
        }
        int total = Math.max(0, Math.round(seconds));
        int minutes = total / 60;
        int secs = total % 60;
        return String.format(Locale.ROOT, "%02d:%02d", minutes, secs);
    }
}
