package M;

import java.util.List;
import m1.m;
import r1.a;
import s1.f;
import y1.c;

public final class d extends f implements c {
    public int m;
    public Object n;
    public final List o;

    public d(List list0, q1.d d0) {
        this.o = list0;
        super(2, d0);
    }

    @Override  // s1.b
    public final q1.d c(Object object0, q1.d d0) {
        q1.d d1 = new d(this.o, d0);
        d1.n = object0;
        return d1;
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        return ((d)this.c(((k)object0), ((q1.d)object1))).n(m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        a a0 = a.i;
        switch(this.m) {
            case 0: {
                b.a.i0(object0);
                this.m = 1;
                return android.support.v4.media.session.a.a(this.o, ((k)this.n), this) == a0 ? a0 : m.a;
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

