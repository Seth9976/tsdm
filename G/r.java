package G;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.View.OnApplyWindowInsetsListener;
import android.view.View;
import android.view.WindowInsets;
import z.b;

public abstract class r {
    public static void a(WindowInsets windowInsets0, View view0) {
        View.OnApplyWindowInsetsListener view$OnApplyWindowInsetsListener0 = (View.OnApplyWindowInsetsListener)view0.getTag(0x7F0800CB);  // id:tag_window_insets_animation_callback
        if(view$OnApplyWindowInsetsListener0 != null) {
            view$OnApplyWindowInsetsListener0.onApplyWindowInsets(view0, windowInsets0);
        }
    }

    public static N b(View view0, N n0, Rect rect0) {
        WindowInsets windowInsets0 = n0.b();
        if(windowInsets0 != null) {
            return N.c(view0.computeSystemWindowInsets(windowInsets0, rect0), view0);
        }
        rect0.setEmpty();
        return n0;
    }

    public static ColorStateList c(View view0) {
        return view0.getBackgroundTintList();
    }

    public static PorterDuff.Mode d(View view0) {
        return view0.getBackgroundTintMode();
    }

    public static N e(View view0) {
        C c0;
        if(z.d && view0.isAttachedToWindow()) {
            View view1 = view0.getRootView();
            try {
                Object object0 = z.a.get(view1);
                if(object0 != null) {
                    Rect rect0 = (Rect)z.b.get(object0);
                    Rect rect1 = (Rect)z.c.get(object0);
                    if(rect0 != null && rect1 != null) {
                        int v = Build.VERSION.SDK_INT;
                        if(v >= 30) {
                            c0 = new D();
                        }
                        else if(v >= 29) {
                            c0 = new C();
                        }
                        else {
                            c0 = new A();
                        }
                        c0.c(b.a(rect0.left, rect0.top, rect0.right, rect0.bottom));
                        c0.d(b.a(rect1.left, rect1.top, rect1.right, rect1.bottom));
                        N n0 = c0.b();
                        n0.a.p(n0);
                        View view2 = view0.getRootView();
                        n0.a.d(view2);
                        return n0;
                    }
                }
            }
            catch(IllegalAccessException illegalAccessException0) {
                Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + illegalAccessException0.getMessage(), illegalAccessException0);
            }
        }
        return null;
    }

    public static void f(View view0, ColorStateList colorStateList0) {
        view0.setBackgroundTintList(colorStateList0);
    }

    public static void g(View view0, PorterDuff.Mode porterDuff$Mode0) {
        view0.setBackgroundTintMode(porterDuff$Mode0);
    }

    public static void h(View view0, i i0) {
        if(Build.VERSION.SDK_INT < 30) {
            view0.setTag(0x7F0800C3, i0);  // id:tag_on_apply_window_listener
        }
        if(i0 == null) {
            view0.setOnApplyWindowInsetsListener(((View.OnApplyWindowInsetsListener)view0.getTag(0x7F0800CB)));  // id:tag_window_insets_animation_callback
            return;
        }
        view0.setOnApplyWindowInsetsListener(new q(view0, i0));
    }

    public static void i(View view0) {
        view0.stopNestedScroll();
    }
}

