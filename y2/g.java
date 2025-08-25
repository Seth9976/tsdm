package y2;

import B2.k;
import C2.f;
import K1.n;
import N1.e;
import java.util.Set;
import l2.b;
import n1.B;

public final class g {
    public final i a;
    public final k b;
    public static final Set c;

    static {
        g.c = B.p(b.j(n.c.g()));
    }

    public g(i i0) {
        z1.i.e(i0, "components");
        super();
        this.a = i0;
        f f0 = new f(this, 26);
        this.b = i0.a.c(f0);
    }

    public final e a(b b0, d d0) {
        z1.i.e(b0, "classId");
        y2.f f0 = new y2.f(b0, d0);
        return (e)this.b.l(f0);
    }
}

