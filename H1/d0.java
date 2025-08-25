package H1;

import E1.n;
import Q1.K;
import android.support.v4.media.session.a;
import m1.d;
import m1.e;
import y1.c;
import z1.i;

public class d0 extends k0 implements c {
    public final Object q;

    public d0(D d0, K k0) {
        i.e(d0, "container");
        i.e(k0, "descriptor");
        super(d0, k0);
        c0 c00 = new c0(this, 0);
        this.q = a.K(e.i, c00);
        c0 c01 = new c0(this, 1);
        a.K(e.i, c01);
    }

    @Override  // E1.s
    public final n b() {
        return (b0)((d)this.q).getValue();
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        return ((b0)((d)this.q).getValue()).c(new Object[]{object0, object1});
    }

    @Override  // H1.k0
    public final g0 t() {
        return (b0)((d)this.q).getValue();
    }
}

