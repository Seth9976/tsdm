package M;

import O2.v;
import m1.m;
import q1.d;
import r1.a;
import s1.f;
import y1.c;

public final class H extends f implements c {
    public int m;
    public final N n;

    public H(N n0, d d0) {
        this.n = n0;
        super(2, d0);
    }

    @Override  // s1.b
    public final d c(Object object0, d d0) {
        return new H(this.n, d0);
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        return ((H)this.c(((v)object0), ((d)object1))).n(m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        a a0 = a.i;
        N n0 = this.n;
        switch(this.m) {
            case 0: {
                b.a.i0(object0);
                if(n0.p.V() instanceof O) {
                    return n0.p.V();
                }
                try {
                    this.m = 1;
                    if(n0.g(this) == a0) {
                        return a0;
                    }
                    break;
                label_12:
                    b.a.i0(object0);
                    break;
                }
                catch(Throwable throwable0) {
                }
                return new Q(throwable0, -1);
            }
            case 1: {
                goto label_12;
            }
            case 2: {
                b.a.i0(object0);
                return (Y)object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        this.m = 2;
        object0 = N.d(n0, false, this);
        return object0 == a0 ? a0 : ((Y)object0);
    }
}

