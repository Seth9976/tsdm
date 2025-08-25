package o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build.VERSION;
import android.util.Log;
import e2.d;

public final class q {
    public r0 a;
    public static final PorterDuff.Mode b;
    public static q c;

    static {
        q.b = PorterDuff.Mode.SRC_IN;
    }

    public final Drawable a(Context context0, int v) {
        synchronized(this) {
            return this.a.f(context0, v);
        }
    }

    public static void b() {
        synchronized(q.class) {
            if(q.c == null) {
                q q0 = new q();  // 初始化器: Ljava/lang/Object;-><init>()V
                q.c = q0;
                q0.a = r0.d();
                q.c.a.l(new d());
            }
        }
    }

    public static void c(Drawable drawable0, z0 z00, int[] arr_v) {
        int[] arr_v1 = drawable0.getState();
        if(drawable0.mutate() == drawable0) {
            if(drawable0 instanceof LayerDrawable && drawable0.isStateful()) {
                drawable0.setState(new int[0]);
                drawable0.setState(arr_v1);
            }
            ColorFilter colorFilter0 = null;
            boolean z = z00.d;
            if(z || z00.c) {
                ColorStateList colorStateList0 = z ? z00.a : null;
                PorterDuff.Mode porterDuff$Mode0 = z00.c ? z00.b : r0.h;
                if(colorStateList0 != null && porterDuff$Mode0 != null) {
                    colorFilter0 = r0.h(colorStateList0.getColorForState(arr_v, 0), porterDuff$Mode0);
                }
                drawable0.setColorFilter(colorFilter0);
            }
            else {
                drawable0.clearColorFilter();
            }
            if(Build.VERSION.SDK_INT <= 23) {
                drawable0.invalidateSelf();
            }
            return;
        }
        Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
    }
}

