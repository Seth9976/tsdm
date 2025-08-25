package n;

import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.ViewTreeObserver;

public final class d implements View.OnAttachStateChangeListener {
    public final int i;
    public final k j;

    public d(k k0, int v) {
        this.i = v;
        this.j = k0;
        super();
    }

    private final void a(View view0) {
    }

    private final void b(View view0) {
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view0) {
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view0) {
        if(this.i != 0) {
            r r0 = (r)this.j;
            ViewTreeObserver viewTreeObserver0 = r0.w;
            if(viewTreeObserver0 != null) {
                if(!viewTreeObserver0.isAlive()) {
                    r0.w = view0.getViewTreeObserver();
                }
                r0.w.removeGlobalOnLayoutListener(r0.q);
            }
            view0.removeOnAttachStateChangeListener(this);
            return;
        }
        f f0 = (f)this.j;
        ViewTreeObserver viewTreeObserver1 = f0.F;
        if(viewTreeObserver1 != null) {
            if(!viewTreeObserver1.isAlive()) {
                f0.F = view0.getViewTreeObserver();
            }
            f0.F.removeGlobalOnLayoutListener(f0.q);
        }
        view0.removeOnAttachStateChangeListener(this);
    }
}

