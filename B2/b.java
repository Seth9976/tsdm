package b2;

import C2.B;
import C2.L;
import I1.u;
import N1.Q;
import N1.g;
import T1.q;
import y1.a;
import z1.k;

public final class b extends k implements a {
    public final u j;
    public final Q k;
    public final b2.a l;
    public final L m;
    public final q n;

    public b(u u0, Q q0, b2.a a0, L l0, q q1) {
        this.j = u0;
        this.k = q0;
        this.l = a0;
        this.m = l0;
        this.n = q1;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        L0.a a0 = (L0.a)this.j.l;
        g g0 = this.m.i();
        B b0 = g0 == null ? null : g0.q();
        b2.a a1 = b2.a.a(b2.a.a(this.l, 0, false, null, b0, 0x1F), 0, this.n.d(), null, null, 59);
        return a0.t(this.k, a1);
    }
}

