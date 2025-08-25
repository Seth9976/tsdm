package W1;

import C2.W;
import C2.x;
import M2.h;
import M2.t;
import N1.b;
import N1.e;
import Q1.N;
import Q1.w;
import b2.d;
import java.util.List;
import n1.n;
import o2.f;
import o2.k;
import o2.l;
import z1.i;

public final class j implements f {
    @Override  // o2.f
    public final int a(b b0, b b1, e e0) {
        i.e(b0, "superDescriptor");
        i.e(b1, "subDescriptor");
        if(b1 instanceof Y1.f && ((Y1.f)b1).t().isEmpty()) {
            k k0 = l.i(b0, b1);
            if((k0 == null ? 0 : k0.c()) == 0) {
                List list0 = ((Y1.f)b1).y0();
                i.d(list0, "subDescriptor.valueParameters");
                t t0 = M2.l.r0(n1.l.z(list0), W1.e.n);
                x x0 = ((Y1.f)b1).o;
                i.b(x0);
                h h0 = M2.l.p0(n1.i.y(new M2.k[]{t0, n1.i.y(new Object[]{x0})}));
                w w0 = ((Y1.f)b1).q;
                M2.f f0 = new M2.f(M2.l.p0(n1.i.y(new M2.k[]{h0, n1.l.z(n.r((w0 == null ? null : w0.d())))})));
                while(f0.hasNext()) {
                    x x1 = (x)f0.next();
                    if(!x1.v0().isEmpty() && !(x1.L0() instanceof b2.f)) {
                        return 4;
                    }
                    if(false) {
                        break;
                    }
                }
                b b2 = (b)b0.f(new W(new d()));
                if(b2 != null) {
                    if(b2 instanceof N && !((N)b2).t().isEmpty()) {
                        b2 = ((N)b2).h0().M().build();
                        i.b(b2);
                    }
                    int v = l.c.n(b2, b1, false).c();
                    d2.b.k(v, "DEFAULT.isOverridableByW…Descriptor, false).result");
                    return W1.i.a[P.i.b(v)] == 1 ? 1 : 4;
                }
            }
        }
        return 4;
    }

    @Override  // o2.f
    public final int b() {
        return 2;
    }
}

