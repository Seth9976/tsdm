package l0;

import android.app.Activity;
import android.os.IBinder;
import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import java.lang.ref.WeakReference;

public final class h implements View.OnAttachStateChangeListener {
    public final i i;
    public final WeakReference j;

    public h(i i0, Activity activity0) {
        z1.i.e(i0, "sidecarCompat");
        super();
        this.i = i0;
        this.j = new WeakReference(activity0);
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view0) {
        IBinder iBinder0;
        z1.i.e(view0, "view");
        view0.removeOnAttachStateChangeListener(this);
        Activity activity0 = (Activity)this.j.get();
        if(activity0 == null) {
            iBinder0 = null;
        }
        else {
            Window window0 = activity0.getWindow();
            if(window0 == null) {
                iBinder0 = null;
            }
            else {
                WindowManager.LayoutParams windowManager$LayoutParams0 = window0.getAttributes();
                iBinder0 = windowManager$LayoutParams0 == null ? null : windowManager$LayoutParams0.token;
            }
        }
        if(activity0 == null || iBinder0 == null) {
            return;
        }
        this.i.c(iBinder0, activity0);
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view0) {
        z1.i.e(view0, "view");
    }
}

