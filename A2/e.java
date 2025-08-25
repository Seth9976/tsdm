package a2;

import E2.h;
import E2.i;
import N1.w;
import T1.d;
import T1.o;
import W1.x;
import java.util.ArrayList;
import l2.b;
import l2.c;
import n1.j;
import n1.y;
import o.m;
import q2.g;
import y1.a;
import z1.k;

public final class e extends k implements a {
    public final int j;
    public final f k;

    public e(f f0, int v) {
        this.j = v;
        this.k = f0;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        switch(this.j) {
            case 0: {
                f f1 = this.k;
                ArrayList arrayList0 = f1.b.b();
                ArrayList arrayList1 = new ArrayList();
                for(Object object0: arrayList0) {
                    l2.f f2 = ((T1.f)(((c2.a)object0))).a;
                    if(f2 == null) {
                        f2 = x.b;
                    }
                    g g0 = f1.c(((c2.a)object0));
                    m1.f f3 = g0 == null ? null : new m1.f(f2, g0);
                    if(f3 != null) {
                        arrayList1.add(f3);
                    }
                }
                return y.t(arrayList1);
            }
            case 1: {
                return d.a(j.m(j.l(this.k.b.a))).b();
            }
            default: {
                f f0 = this.k;
                c c0 = f0.a();
                T1.e e0 = f0.b;
                if(c0 == null) {
                    return i.c(h.M, new String[]{e0.toString()});
                }
                K0.c c1 = f0.a;
                N1.e e1 = M1.e.b(c0, ((Z1.a)c1.i).o.l);
                if(e1 == null) {
                    o o0 = new o(j.m(j.l(e0.a)));
                    Z1.a a0 = (Z1.a)c1.i;
                    a0.k.getClass();
                    m m0 = (m)a0.k.j;
                    if(m0 == null) {
                        z1.i.h("resolver");
                        throw null;
                    }
                    e1 = m0.e(o0);
                    if(e1 == null) {
                        b b0 = b.j(c0);
                        y2.i i0 = a0.d.c();
                        return w.f(a0.o, b0, i0.l).q();
                    }
                }
                return e1.q();
            }
        }
    }
}

