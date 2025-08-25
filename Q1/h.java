package Q1;

import B2.n;
import C2.I;
import C2.L;
import C2.W;
import C2.d;
import L2.g;
import N1.t;
import java.util.Collections;
import java.util.List;
import y1.a;
import z1.i;

public final class h implements a {
    public final int i;
    public final Object j;
    public final p k;

    public h(p p0, Object object0, int v) {
        this.i = v;
        this.k = p0;
        this.j = object0;
        super();
    }

    @Override  // y1.a
    public final Object d() {
        if(this.i != 0) {
            g g0 = new g();
            for(Object object0: ((v)this.k).p()) {
                g0.add(((t)object0).f(((W)this.j)));
            }
            return g0;
        }
        I.j.getClass();
        L l0 = ((j)this.k).H();
        List list0 = Collections.EMPTY_LIST;
        Q1.g g1 = new Q1.g(this, 0);
        i.d(n.e, "NO_LOCKS");
        v2.j j0 = new v2.j(n.e, g1);
        return d.s(I.k, l0, list0, j0, false);
    }
}

