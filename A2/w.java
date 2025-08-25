package a2;

import L2.l;
import T1.u;
import V1.b;
import Y1.g;
import java.util.LinkedHashSet;
import java.util.List;
import v2.f;
import v2.n;
import y1.a;
import z1.i;
import z1.k;

public final class w extends k implements a {
    public final int j;
    public final y k;

    public w(y y0, int v) {
        this.j = v;
        this.k = y0;
        super(0);
    }

    public w(y y0, u u0, g g0) {
        this.j = 5;
        this.k = y0;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        switch(this.j) {
            case 0: {
                f f0 = f.m;
                n.a.getClass();
                v2.k k0 = v2.k.k;
                y y0 = this.k;
                y0.getClass();
                i.e(f0, "kindFilter");
                b b0 = b.l;
                LinkedHashSet linkedHashSet0 = new LinkedHashSet();
                if(f0.a(f.l)) {
                    for(Object object0: y0.h(f0, k0)) {
                        k0.l(((l2.f)object0));
                        l.a(linkedHashSet0, y0.d(((l2.f)object0), b0));
                    }
                }
                List list0 = f0.a;
                if(f0.a(f.i) && !list0.contains(v2.b.a)) {
                    for(Object object1: y0.i(f0, k0)) {
                        k0.l(((l2.f)object1));
                        linkedHashSet0.addAll(y0.f(((l2.f)object1), b0));
                    }
                }
                if(f0.a(f.j) && !list0.contains(v2.b.a)) {
                    for(Object object2: y0.o(f0)) {
                        k0.l(((l2.f)object2));
                        linkedHashSet0.addAll(y0.g(((l2.f)object2), b0));
                    }
                }
                return n1.l.Z(linkedHashSet0);
            }
            case 1: {
                return this.k.h(f.o, null);
            }
            case 2: {
                return this.k.k();
            }
            case 3: {
                return this.k.i(f.p, null);
            }
            case 4: {
                return this.k.o(f.q);
            }
            default: {
                ((Z1.a)this.k.b.i).h.getClass();
                return null;
            }
        }
    }
}

