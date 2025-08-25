package M;

import R2.e;
import m1.m;
import q1.d;
import r1.a;
import s1.f;
import y1.c;

public final class n extends f implements c {
    public int m;
    public final N n;

    public n(N n0, d d0) {
        this.n = n0;
        super(2, d0);
    }

    @Override  // s1.b
    public final d c(Object object0, d d0) {
        return new n(this.n, d0);
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        return ((n)this.c(((e)object0), ((d)object1))).n(m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        a a0 = a.i;
        switch(this.m) {
            case 0: {
                b.a.i0(object0);
                this.m = 1;
                return N.c(this.n, this) == a0 ? a0 : m.a;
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

