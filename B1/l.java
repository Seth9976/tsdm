package b1;

import android.util.DisplayMetrics;

public final class l {
    public final int a;
    public final DisplayMetrics b;
    public static int c = 0x80000000;

    public l(DisplayMetrics displayMetrics0) {
        int v = l.c;
        l.c = v + 1;
        this.a = v;
        this.b = displayMetrics0;
    }
}

