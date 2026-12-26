package my.carglass;

import android.content.Context;
import android.graphics.Typeface;
import android.util.SparseArray;

/** Exo 2 (variable font, SIL OFL) from assets, falling back to the system font. */
final class Fonts {
    private static final SparseArray<Typeface> CACHE = new SparseArray<>();

    private Fonts() {
    }

    static Typeface get(Context c, int weight) {
        Typeface t = CACHE.get(weight);
        if (t != null) return t;
        try {
            t = new Typeface.Builder(c.getAssets(), "fonts/Exo2.ttf")
                    .setFontVariationSettings("'wght' " + weight).build();
        } catch (Throwable ignored) {
        }
        if (t == null) {
            int style = weight >= 600 ? Typeface.BOLD : Typeface.NORMAL;
            if (android.os.Build.VERSION.SDK_INT >= 28) {
                t = Typeface.create(Typeface.DEFAULT, weight, false);
            } else {
                try {
                    Typeface asset = Typeface.createFromAsset(c.getAssets(), "fonts/Exo2.ttf");
                    if (asset != null) t = Typeface.create(asset, style);
                } catch (RuntimeException ignored) {
                }
                if (t == null) t = Typeface.create(Typeface.DEFAULT, style);
            }
        }
        CACHE.put(weight, t);
        return t;
    }
}
