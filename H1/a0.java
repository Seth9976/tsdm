package H1;

import E1.n;
import E1.q;
import E1.r;
import Q1.K;
import android.support.v4.media.session.a;
import m1.d;
import m1.e;
import z1.i;

public class a0 extends k0 implements r {
    public final Object q;

    public a0(D d0, K k0) {
        i.e(d0, "container");
        i.e(k0, "descriptor");
        super(d0, k0);
        Z z0 = new Z(this, 0);
        this.q = a.K(e.i, z0);
        Z z1 = new Z(this, 1);
        a.K(e.i, z1);
    }

    public a0(D d0, String s, String s1, Object object0) {
        i.e(d0, "container");
        i.e(s, "name");
        i.e(s1, "signature");
        super(d0, s, s1, object0);
        Z z0 = new Z(this, 0);
        this.q = a.K(e.i, z0);
        Z z1 = new Z(this, 1);
        a.K(e.i, z1);
    }

    @Override  // E1.s
    public final n b() {
        return (Y)((d)this.q).getValue();
    }

    @Override  // E1.r
    public final q b() {
        return (Y)((d)this.q).getValue();
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        return ((Y)((d)this.q).getValue()).c(new Object[]{object0});
    }

    @Override  // H1.k0
    public final g0 t() {
        return (Y)((d)this.q).getValue();
    }
}

