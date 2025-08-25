package j1;

import R2.d;
import R2.e;
import r1.a;

public final class n implements d {
    public final int i;
    public final d j;
    public final Q.d k;

    public n(d d0, Q.d d1, int v) {
        this.i = v;
        this.j = d0;
        this.k = d1;
        super();
    }

    @Override  // R2.d
    public final Object U(e e0, q1.d d0) {
        switch(this.i) {
            case 0: {
                m m2 = new m(e0, this.k, 0);
                m1.m m3 = this.j.U(m2, d0);
                return m3 == a.i ? m3 : m1.m.a;
            }
            case 1: {
                m m4 = new m(e0, this.k, 1);
                m1.m m5 = this.j.U(m4, d0);
                return m5 == a.i ? m5 : m1.m.a;
            }
            case 2: {
                m m6 = new m(e0, this.k, 2);
                m1.m m7 = this.j.U(m6, d0);
                return m7 == a.i ? m7 : m1.m.a;
            }
            default: {
                m m0 = new m(e0, this.k, 3);
                m1.m m1 = this.j.U(m0, d0);
                return m1 == a.i ? m1 : m1.m.a;
            }
        }
    }
}

