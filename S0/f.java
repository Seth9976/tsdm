package S0;

import android.view.ViewTreeObserver.OnPreDrawListener;

public final class f implements ViewTreeObserver.OnPreDrawListener {
    public final p i;
    public final g j;

    public f(g g0, p p0) {
        this.j = g0;
        this.i = p0;
    }

    @Override  // android.view.ViewTreeObserver$OnPreDrawListener
    public final boolean onPreDraw() {
        g g0 = this.j;
        if(g0.g && g0.e != null) {
            this.i.getViewTreeObserver().removeOnPreDrawListener(this);
            g0.e = null;
        }
        return g0.g;
    }
}

