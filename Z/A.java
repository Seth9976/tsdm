package z;

import android.graphics.Color;

public abstract class a {
    public static final int a;

    static {
        new ThreadLocal();
    }

    public static int a(double f, double f1, double f2) {
        double f3 = (-0.4986 * f2 + (-1.5372 * f1 + 3.2406 * f)) / 100.0;
        double f4 = (0.0415 * f2 + (1.8758 * f1 + -0.9689 * f)) / 100.0;
        double f5 = (1.057 * f2 + (-0.204 * f1 + 0.0557 * f)) / 100.0;
        int v = (int)Math.round((f3 > 0.003131 ? Math.pow(f3, 0.416667) * 1.055 - 0.055 : f3 * 12.92) * 255.0);
        int v1 = 0;
        int v2 = v >= 0 ? Math.min(v, 0xFF) : 0;
        int v3 = (int)Math.round((f4 > 0.003131 ? Math.pow(f4, 0.416667) * 1.055 - 0.055 : f4 * 12.92) * 255.0);
        int v4 = v3 >= 0 ? Math.min(v3, 0xFF) : 0;
        int v5 = (int)Math.round((f5 > 0.003131 ? Math.pow(f5, 0.416667) * 1.055 - 0.055 : 12.92 * f5) * 255.0);
        if(v5 >= 0) {
            v1 = Math.min(v5, 0xFF);
        }
        return Color.rgb(v2, v4, v1);
    }

    public static int b(int v, int v1) {
        int v2 = Color.alpha(v1);
        int v3 = Color.alpha(v);
        int v4 = 0xFF - (0xFF - v3) * (0xFF - v2) / 0xFF;
        return Color.argb(v4, a.c(Color.red(v), v3, Color.red(v1), v2, v4), a.c(Color.green(v), v3, Color.green(v1), v2, v4), a.c(Color.blue(v), v3, Color.blue(v1), v2, v4));
    }

    public static int c(int v, int v1, int v2, int v3, int v4) {
        return v4 == 0 ? 0 : ((0xFF - v1) * (v2 * v3) + v * 0xFF * v1) / (v4 * 0xFF);
    }
}

