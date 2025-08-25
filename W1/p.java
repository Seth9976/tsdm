package W1;

import E1.C;
import N1.b;
import N1.c;
import N1.e;
import N1.t;
import Q1.o;
import b.a;
import o2.f;
import s3.h;
import z1.i;

public final class p implements f {
    @Override  // o2.f
    public final int a(b b0, b b1, e e0) {
        i.e(b0, "superDescriptor");
        i.e(b1, "subDescriptor");
        if(b0 instanceof c && b1 instanceof t && !K1.i.z(b1)) {
            l2.f f0 = ((o)(((t)b1))).getName();
            i.d(f0, "subDescriptor.name");
            if(W1.f.b(f0)) {
            label_9:
                c c0 = C.L(((c)b0));
                t t0 = b0 instanceof t ? ((t)b0) : null;
                if((t0 == null || ((t)b1).I() != t0.I()) && (c0 == null || !((t)b1).I())) {
                    return 3;
                }
                if(e0 instanceof Y1.c && ((t)b1).D() == null && c0 != null && !C.P(e0, c0)) {
                    if(!(c0 instanceof t) || !(b0 instanceof t) || W1.f.a(((t)c0)) == null) {
                        return 3;
                    }
                    String s = h.f(((t)b1), 2);
                    t t1 = ((t)b0).a();
                    i.d(t1, "superDescriptor.original");
                    if(!s.equals(h.f(t1, 2))) {
                        return 3;
                    }
                }
            }
            else {
                l2.f f1 = ((o)(((t)b1))).getName();
                i.d(f1, "subDescriptor.name");
                if(F.j.contains(f1)) {
                    goto label_9;
                }
            }
        }
        return a.o(b0, b1) ? 3 : 4;
    }

    @Override  // o2.f
    public final int b() {
        return 1;
    }
}

