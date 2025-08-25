package M;

import m1.m;
import q1.d;
import r1.a;
import s1.f;
import y1.b;

public final class v extends f implements b {
    public int m;
    public final G n;

    public v(G g0, d d0) {
        this.n = g0;
        super(1, d0);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        return new v(this.n, ((d)object0)).n(m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        a a0 = a.i;
        switch(this.m) {
            case 0: {
                b.a.i0(object0);
                this.m = 1;
                Object object1 = this.n.l(this);
                return object1 == a0 ? a0 : object1;
            }
            case 1: {
                b.a.i0(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

