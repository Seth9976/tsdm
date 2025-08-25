package o;

import android.os.Build.VERSION;
import android.util.Log;
import android.widget.PopupWindow;
import b1.e;
import java.lang.reflect.Method;
import n.i;
import n.j;

public final class o0 extends j0 implements k0 {
    public e H;
    public static final Method I;

    static {
        if(Build.VERSION.SDK_INT <= 28) {
            try {
                o0.I = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
            catch(NoSuchMethodException unused_ex) {
                Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
            }
        }
    }

    @Override  // o.k0
    public final void e(i i0, j j0) {
        e e0 = this.H;
        if(e0 != null) {
            e0.e(i0, j0);
        }
    }

    @Override  // o.k0
    public final void f(i i0, j j0) {
        e e0 = this.H;
        if(e0 != null) {
            e0.f(i0, j0);
        }
    }
}

