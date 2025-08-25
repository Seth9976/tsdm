package j1;

import Q.b;
import b.a;
import java.util.List;
import m1.m;
import q1.d;
import s1.f;
import y1.c;
import z1.i;

public final class h extends f implements c {
    public Object m;
    public final List n;

    public h(List list0, d d0) {
        this.n = list0;
        super(2, d0);
    }

    @Override  // s1.b
    public final d c(Object object0, d d0) {
        d d1 = new h(this.n, d0);
        d1.m = object0;
        return d1;
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        ((h)this.c(((b)object0), ((d)object1))).n(m.a);
        return m.a;
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        a.i0(object0);
        b b0 = (b)this.m;
        List list0 = this.n;
        if(list0 != null) {
            for(Object object1: list0) {
                i.e(((String)object1), "name");
                Q.d d0 = new Q.d(((String)object1));
                b0.b();
                b0.a.remove(d0);
            }
            return m.a;
        }
        b0.b();
        b0.a.clear();
        return m.a;
    }
}

