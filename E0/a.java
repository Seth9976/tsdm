package E0;

import I1.u;
import S0.d;
import Y0.b;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import c1.g;
import c1.h;
import o.M0;

public class a implements b, Z0.a, ViewTreeObserver.OnGlobalLayoutListener, h {
    public g i;
    public View j;
    public boolean k;

    @Override  // c1.h
    public final void K() {
        this.i = null;
    }

    @Override  // c1.h
    public final void N(g g0) {
        this.i = g0;
    }

    @Override  // Z0.a
    public final void onAttachedToActivity(Z0.b b0) {
        View view0 = ((d)((M0)b0).j).findViewById(0x1020002);
        this.j = view0;
        view0.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @Override  // Y0.b
    public final void onAttachedToEngine(Y0.a a0) {
        new u(a0.b, "flutter_keyboard_visibility").R(this);
    }

    @Override  // Z0.a
    public final void onDetachedFromActivity() {
        View view0 = this.j;
        if(view0 != null) {
            view0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.j = null;
        }
    }

    @Override  // Z0.a
    public final void onDetachedFromActivityForConfigChanges() {
        View view0 = this.j;
        if(view0 != null) {
            view0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.j = null;
        }
    }

    @Override  // Y0.b
    public final void onDetachedFromEngine(Y0.a a0) {
        View view0 = this.j;
        if(view0 != null) {
            view0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.j = null;
        }
    }

    @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if(this.j != null) {
            Rect rect0 = new Rect();
            this.j.getWindowVisibleDisplayFrame(rect0);
            boolean z = ((double)rect0.height()) / ((double)this.j.getRootView().getHeight()) < 0.82;
            if(z != this.k) {
                this.k = z;
                g g0 = this.i;
                if(g0 != null) {
                    g0.a(((int)z));
                }
            }
        }
    }

    @Override  // Z0.a
    public final void onReattachedToActivityForConfigChanges(Z0.b b0) {
        View view0 = ((d)((M0)b0).j).findViewById(0x1020002);
        this.j = view0;
        view0.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }
}

