package S2;

import O2.v;
import Q2.o;
import m1.m;
import q1.d;
import r1.a;
import s1.f;
import y1.c;

public final class e extends f implements c {
    public int m;
    public v n;
    public final S2.f o;

    public e(S2.f f0, d d0) {
        this.o = f0;
        super(2, d0);
    }

    @Override  // s1.b
    public final d c(Object object0, d d0) {
        d d1 = new e(this.o, d0);
        d1.n = (v)object0;
        return d1;
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        return ((e)this.c(((o)object0), ((d)object1))).n(m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        a a0 = a.i;
        switch(this.m) {
            case 0: {
                b.a.i0(object0);
                this.m = 1;
                return this.o.a(((o)this.n), this) == a0 ? a0 : m.a;
            }
            case 1: {
                b.a.i0(object0);
                return m.a;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

