package j1;

import Q.b;
import Q.d;
import b.a;
import m1.m;
import s1.f;
import y1.c;

public final class j extends f implements c {
    public Object m;
    public final d n;
    public final String o;

    public j(d d0, String s, q1.d d1) {
        this.n = d0;
        this.o = s;
        super(2, d1);
    }

    @Override  // s1.b
    public final q1.d c(Object object0, q1.d d0) {
        q1.d d1 = new j(this.n, this.o, d0);
        d1.m = object0;
        return d1;
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        ((j)this.c(((b)object0), ((q1.d)object1))).n(m.a);
        return m.a;
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        a.i0(object0);
        ((b)this.m).d(this.n, this.o);
        return m.a;
    }
}

