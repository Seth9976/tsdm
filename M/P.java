package M;

import b.a;
import m1.m;
import q1.d;
import s1.f;
import y1.c;

public final class p extends f implements c {
    public Object m;
    public final Y n;

    public p(Y y0, d d0) {
        this.n = y0;
        super(2, d0);
    }

    @Override  // s1.b
    public final d c(Object object0, d d0) {
        d d1 = new p(this.n, d0);
        d1.m = object0;
        return d1;
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        return ((p)this.c(((Y)object0), ((d)object1))).n(m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        a.i0(object0);
        Y y0 = (Y)this.m;
        return !(y0 instanceof M.c) || y0.a > this.n.a ? false : true;
    }
}

