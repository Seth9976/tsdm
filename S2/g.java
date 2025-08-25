package S2;

import R2.e;
import m1.m;
import q1.d;
import r1.a;
import s1.f;
import y1.c;

public final class g extends f implements c {
    public int m;
    public Object n;
    public final h o;

    public g(h h0, d d0) {
        this.o = h0;
        super(2, d0);
    }

    @Override  // s1.b
    public final d c(Object object0, d d0) {
        d d1 = new g(this.o, d0);
        d1.n = object0;
        return d1;
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        return ((g)this.c(((e)object0), ((d)object1))).n(m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        a a0 = a.i;
        m m0 = m.a;
        switch(this.m) {
            case 0: {
                b.a.i0(object0);
                this.m = 1;
                m m1 = this.o.l.U(((e)this.n), this);
                if(m1 != a0) {
                    m1 = m0;
                }
                return m1 == a0 ? a0 : m0;
            }
            case 1: {
                b.a.i0(object0);
                return m0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

