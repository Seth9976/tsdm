package o;

import androidx.appcompat.widget.ActionBarOverlayLayout;

public final class c implements Runnable {
    public final int i;
    public final ActionBarOverlayLayout j;

    public c(ActionBarOverlayLayout actionBarOverlayLayout0, int v) {
        this.i = v;
        this.j = actionBarOverlayLayout0;
        super();
    }

    @Override
    public final void run() {
        if(this.i != 0) {
            this.j.h();
            this.j.B = this.j.k.animate().translationY(((float)(-this.j.k.getHeight()))).setListener(this.j.C);
            return;
        }
        this.j.h();
        this.j.B = this.j.k.animate().translationY(0.0f).setListener(this.j.C);
    }
}

