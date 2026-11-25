package org.haxcess.turmite;

import android.content.Context;
import android.content.SharedPreferences;

final class SaverSettings {
    static final String ANTS = "ants", MINUTES = "minutes_tenths", DIVISOR = "token_rate_divisor",
            PIXEL_SIZE = "pixel_size", MUTATION = "collision_mutation";
    static final int MAX_DIVISOR = 1000, MAX_PIXEL_SIZE = 16;
    static final boolean DEFAULT_MUTATION = false;
    final int ants, minutesTenths, divisor, pixelSize;
    final boolean mutation;
    private SaverSettings(int ants, int minutesTenths, int divisor, int pixelSize, boolean mutation) {
        this.ants = ants;
        this.minutesTenths = minutesTenths;
        this.divisor = divisor;
        this.pixelSize = pixelSize;
        this.mutation = mutation;
    }
    static SharedPreferences preferences(Context context) {
        return context.getSharedPreferences("screensaver", Context.MODE_PRIVATE);
    }
    private static int bounded(SharedPreferences p, String key, int fallback, int min, int max) {
        try { return Math.max(min, Math.min(max, p.getInt(key, fallback))); }
        catch (ClassCastException invalid) { return fallback; }
    }
    static boolean flag(SharedPreferences p, String key, boolean fallback) {
        try { return p.getBoolean(key, fallback); }
        catch (ClassCastException invalid) { return fallback; }
    }
    static SaverSettings load(Context context) {
        SharedPreferences p = preferences(context);
        return new SaverSettings(bounded(p, ANTS, 3, 2, 8),
                bounded(p, MINUTES, 50, 1, 50), bounded(p, DIVISOR, 250, 1, MAX_DIVISOR),
                bounded(p, PIXEL_SIZE, 3, 1, MAX_PIXEL_SIZE), flag(p, MUTATION, DEFAULT_MUTATION));
    }
    long lifetimeMillis() { return minutesTenths * 6000L; }
}
