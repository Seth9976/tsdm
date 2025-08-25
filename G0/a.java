package g0;

import M.y;
import O2.v;
import R2.d;
import S0.m;
import s1.f;
import y1.c;

public final class a extends f implements c {
    public int m;
    public final d n;
    public final m o;

    public a(d d0, m m0, q1.d d1) {
        this.n = d0;
        this.o = m0;
        super(2, d1);
    }

    @Override  // s1.b
    public final q1.d c(Object object0, q1.d d0) {
        return new a(this.n, this.o, d0);
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        return ((a)this.c(((v)object0), ((q1.d)object1))).n(m1.m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        r1.a a0 = r1.a.i;
        switch(this.m) {
            case 0: {
                b.a.i0(object0);
                y y0 = new y(this.o, 2);
                this.m = 1;
                return this.n.U(y0, this) == a0 ? a0 : m1.m.a;
            }
            case 1: {
                b.a.i0(object0);
                return m1.m.a;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

