package S2;

import O2.q;
import O2.w;
import Q2.o;
import R2.d;
import R2.e;
import R2.l;
import m1.m;
import q1.i;
import r1.a;

public final class h extends f {
    public final d l;

    public h(d d0, i i0, int v, int v1) {
        super(i0, v, v1);
        this.l = d0;
    }

    @Override  // S2.f
    public final Object U(e e0, q1.d d0) {
        m m0 = m.a;
        a a0 = a.i;
        if(this.j == -3) {
            i i0 = d0.getContext();
            i i1 = ((Boolean)this.i.k(Boolean.FALSE, q.l)).booleanValue() ? w.b(i0, this.i, false) : i0.b(this.i);
            if(z1.i.a(i1, i0)) {
                m m1 = this.l.U(e0, d0);
                if(m1 != a0) {
                    m1 = m0;
                }
                return m1 == a0 ? m1 : m0;
            }
            if(z1.i.a(i1.e(q1.e.i), i0.e(q1.e.i))) {
                i i2 = d0.getContext();
                if(!(e0 instanceof r)) {
                    e0 = new l(e0, i2);
                }
                g g0 = new g(this, null);
                m m2 = S2.l.b(i1, e0, T2.a.k(i1), g0, d0);
                if(m2 != a0) {
                    m2 = m0;
                }
                return m2 == a0 ? m2 : m0;
            }
        }
        Object object0 = super.U(e0, d0);
        return object0 == a0 ? object0 : m0;
    }

    @Override  // S2.f
    public final Object a(o o0, q1.d d0) {
        r r0 = new r(o0);
        m m0 = this.l.U(r0, d0);
        a a0 = a.i;
        m m1 = m.a;
        if(m0 != a0) {
            m0 = m1;
        }
        return m0 == a0 ? m0 : m1;
    }

    @Override  // S2.f
    public final f b(i i0, int v, int v1) {
        return new h(this.l, i0, v, v1);
    }

    @Override  // S2.f
    public final String toString() {
        return this.l + " -> " + super.toString();
    }
}

