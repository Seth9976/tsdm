package K1;

import B2.c;
import B2.n;
import C2.j;
import E2.i;
import M1.k;
import N1.t;
import Q1.D;
import Q1.S;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import l2.f;
import n1.m;

public abstract class p {
    public static final D a;

    static {
        k k0 = new k(i.b, o.e, 1);
        f f0 = o.f.f();
        c c0 = n.e;
        D d0 = new D(k0, f0, c0);
        d0.p = 4;
        N1.n n0 = N1.o.e;
        if(n0 != null) {
            d0.q = n0;
            List list0 = m.j(S.V0(d0, 2, f.e("T"), 0, c0));
            if(d0.s != null) {
                throw new IllegalStateException("Type parameters are already set for " + d0.getName());
            }
            ArrayList arrayList0 = new ArrayList(list0);
            d0.s = arrayList0;
            d0.r = new j(d0, arrayList0, d0.t, d0.u);
            Set set0 = Collections.EMPTY_SET;
            if(set0 != null) {
                for(Object object0: set0) {
                    ((Q1.k)(((t)object0))).o = d0.q();
                }
                p.a = d0;
                return;
            }
            D.S(13);
            throw null;
        }
        D.S(9);
        throw null;
    }
}

