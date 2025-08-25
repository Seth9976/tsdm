package M;

import O2.l;
import O2.v;
import S2.h;
import S2.j;
import m1.m;
import q1.d;
import r1.a;
import s1.f;
import y1.c;

public final class z extends f implements c {
    public int m;
    public final N n;

    public z(N n0, d d0) {
        this.n = n0;
        super(2, d0);
    }

    @Override  // s1.b
    public final d c(Object object0, d d0) {
        return new z(this.n, d0);
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        return ((z)this.c(((v)object0), ((d)object1))).n(m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        a a0 = a.i;
        m m0 = m.a;
        N n0 = this.n;
        switch(this.m) {
            case 0: {
                b.a.i0(object0);
                this.m = 1;
                m m1 = ((l)n0.q.k).R(this);
                if(m1 != a0) {
                    m1 = m0;
                }
                if(m1 == a0) {
                    return a0;
                }
                break;
            }
            case 1: {
                b.a.i0(object0);
                break;
            }
            case 2: {
                b.a.i0(object0);
                return m0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        B2.a a1 = n0.f().c;
        R2.d d0 = a1 instanceof j ? S2.l.a(((j)a1), null, 0, 2, 1) : new h(a1, q1.j.i, 0, 2);
        y y0 = new y(n0, 0);
        this.m = 2;
        return d0.U(y0, this) == a0 ? a0 : m0;
    }
}

