package o;

import E1.C;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import h.a;

public abstract class x0 {
    public static final ThreadLocal a;
    public static final int[] b;
    public static final int[] c;
    public static final int[] d;
    public static final int[] e;
    public static final int[] f;
    public static final int[] g;

    static {
        x0.a = new ThreadLocal();
        x0.b = new int[]{0xFEFEFF62};
        x0.c = new int[]{0x101009C};
        x0.d = new int[]{0x10100A7};
        x0.e = new int[]{0x10100A0};
        x0.f = new int[0];
        x0.g = new int[1];
    }

    public static void a(View view0, Context context0) {
        TypedArray typedArray0 = context0.obtainStyledAttributes(a.h);
        try {
            if(!typedArray0.hasValue(0x75)) {
                Log.e("ThemeUtils", "View " + view0.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        }
        finally {
            typedArray0.recycle();
        }
    }

    public static int b(Context context0, int v) {
        ColorStateList colorStateList0 = x0.d(context0, v);
        if(colorStateList0 != null && colorStateList0.isStateful()) {
            int v1 = colorStateList0.getDefaultColor();
            return colorStateList0.getColorForState(x0.b, v1);
        }
        ThreadLocal threadLocal0 = x0.a;
        TypedValue typedValue0 = (TypedValue)threadLocal0.get();
        if(typedValue0 == null) {
            typedValue0 = new TypedValue();
            threadLocal0.set(typedValue0);
        }
        context0.getTheme().resolveAttribute(0x1010033, typedValue0, true);
        float f = typedValue0.getFloat();
        int v2 = x0.c(context0, v);
        int v3 = Math.round(((float)Color.alpha(v2)) * f);
        if(v3 < 0 || v3 > 0xFF) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return v2 & 0xFFFFFF | v3 << 24;
    }

    public static int c(Context context0, int v) {
        x0.g[0] = v;
        TypedArray typedArray0 = context0.obtainStyledAttributes(null, x0.g);
        try {
            return typedArray0.getColor(0, 0);
        }
        finally {
            typedArray0.recycle();
        }
    }

    public static ColorStateList d(Context context0, int v) {
        ColorStateList colorStateList0;
        x0.g[0] = v;
        TypedArray typedArray0 = context0.obtainStyledAttributes(null, x0.g);
        try {
            if(typedArray0.hasValue(0)) {
                int v2 = typedArray0.getResourceId(0, 0);
                if(v2 == 0) {
                    colorStateList0 = typedArray0.getColorStateList(0);
                }
                else {
                    colorStateList0 = C.z(context0, v2);
                    if(colorStateList0 == null) {
                        colorStateList0 = typedArray0.getColorStateList(0);
                    }
                }
            }
            else {
                colorStateList0 = typedArray0.getColorStateList(0);
            }
            return colorStateList0;
        }
        finally {
            typedArray0.recycle();
        }
    }
}

