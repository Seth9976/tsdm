package M1;

import B2.k;
import B2.l;
import B2.n;
import C2.f;
import N1.E;
import N1.H;
import Q1.C;
import S1.b;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import l2.c;
import n1.w;
import n1.y;
import y2.i;
import z2.a;
import z2.d;

public final class o implements H {
    public final n a;
    public final C b;
    public i c;
    public final k d;

    public o(n n0, b b0, C c0) {
        this.a = n0;
        this.b = c0;
        this.d = n0.c(new f(this, 25));
    }

    @Override  // N1.H
    public final boolean a(c c0) {
        z1.i.e(c0, "fqName");
        Object object0 = this.d.j.get(c0);
        return object0 == null || object0 == l.j ? this.c(c0) == null : ((E)this.d.l(c0)) == null;
    }

    @Override  // N1.H
    public final void b(c c0, ArrayList arrayList0) {
        z1.i.e(c0, "fqName");
        L2.l.a(arrayList0, this.d.l(c0));
    }

    public final z2.c c(c c0) {
        z1.i.e(c0, "fqName");
        if(!c0.h(K1.o.i)) {
            return null;
        }
        a.m.getClass();
        InputStream inputStream0 = d.g(a.a(c0));
        return inputStream0 == null ? null : y.b(c0, this.a, this.b, inputStream0);
    }

    @Override  // N1.H
    public final Collection h(c c0, y1.b b0) {
        z1.i.e(c0, "fqName");
        return w.i;
    }
}

