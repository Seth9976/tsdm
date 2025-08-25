package S0;

import android.view.KeyEvent;

public final class v implements Runnable {
    public final int i;
    public final w j;
    public final B k;
    public final long l;
    public final KeyEvent m;

    public v(w w0, B b0, long v, KeyEvent keyEvent0, int v1) {
        this.i = v1;
        this.j = w0;
        this.k = b0;
        this.l = v;
        this.m = keyEvent0;
        super();
    }

    @Override
    public final void run() {
        if(this.i != 0) {
            this.j.getClass();
            long v = this.m.getEventTime();
            this.j.c(false, this.k.b, this.l, v);
            return;
        }
        this.j.getClass();
        long v1 = this.m.getEventTime();
        this.j.c(false, this.k.b, this.l, v1);
    }
}

