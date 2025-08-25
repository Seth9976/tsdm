package y2;

import g2.G;
import java.util.List;
import n1.l;
import n1.u;
import y1.a;
import z1.k;

public final class p extends k implements a {
    public final s j;
    public final boolean k;
    public final G l;

    public p(s s0, boolean z, G g0) {
        this.j = s0;
        this.k = z;
        this.l = g0;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        List list0;
        s s0 = this.j;
        v v0 = s0.a(s0.a.c);
        if(v0 == null) {
            list0 = null;
        }
        else {
            y2.k k0 = s0.a;
            G g0 = this.l;
            list0 = this.k ? l.Z(k0.a.e.O(v0, g0)) : l.Z(k0.a.e.f(v0, g0));
        }
        return list0 == null ? u.i : list0;
    }
}

