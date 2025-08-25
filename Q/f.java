package Q;

import java.util.LinkedHashMap;
import m1.m;
import q1.d;
import r1.a;
import y1.c;

public final class f extends s1.f implements c {
    public int m;
    public Object n;
    public final s1.f o;

    public f(c c0, d d0) {
        this.o = (s1.f)c0;
        super(2, d0);
    }

    @Override  // s1.b
    public final d c(Object object0, d d0) {
        d d1 = new f(((c)this.o), d0);
        d1.n = object0;
        return d1;
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        return ((f)this.c(((b)object0), ((d)object1))).n(m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        a a0 = a.i;
        switch(this.m) {
            case 0: {
                b.a.i0(object0);
                b b0 = new b(new LinkedHashMap(((b)this.n).a()), false);
                this.n = b0;
                this.m = 1;
                return ((c)this.o).k(b0, this) == a0 ? a0 : b0;
            }
            case 1: {
                b b1 = (b)this.n;
                b.a.i0(object0);
                return b1;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

