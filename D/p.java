package D;

import F0.l;
import G0.e;
import G0.o;
import android.os.Handler;

public final class p implements Runnable {
    public final int i;
    public Object j;
    public Object k;
    public Object l;

    public p() {
        this.i = 0;
        super();
    }

    public p(o o0, e e0, l l0) {
        this.i = 1;
        super();
        this.l = o0;
        this.j = e0;
        this.k = l0;
    }

    @Override
    public final void run() {
        Object object0;
        if(this.i != 0) {
            synchronized(o.n) {
                o.a(((o)this.l), ((e)this.j));
            }
            ((l)this.k).b(null);
            return;
        }
        try {
            object0 = null;
            object0 = ((h)this.j).call();
        }
        catch(Exception unused_ex) {
        }
        a a0 = new a(((i)this.k), object0, 1);
        ((Handler)this.l).post(a0);
    }
}

