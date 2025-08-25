package y2;

import N1.N;
import Q1.B;
import g2.i;
import g2.j;
import i2.e;
import i2.f;
import l2.b;
import l2.c;
import n1.m;

public final class t extends v {
    public final j d;
    public final t e;
    public final b f;
    public final i g;
    public final boolean h;

    public t(j j0, f f0, B b0, N n0, t t0) {
        z1.i.e(j0, "classProto");
        z1.i.e(f0, "nameResolver");
        super(f0, b0, n0);
        this.d = j0;
        this.e = t0;
        this.f = m.g(f0, j0.m);
        i i0 = (i)e.f.c(j0.l);
        if(i0 == null) {
            i0 = i.j;
        }
        this.g = i0;
        this.h = e.g.c(j0.l).booleanValue();
    }

    @Override  // y2.v
    public final c a() {
        return this.f.b();
    }
}

