package Z1;

import B2.k;
import C2.f;
import K1.n;
import M2.g;
import M2.l;
import M2.o;
import O1.i;
import T1.e;
import c2.b;
import java.util.Iterator;

public final class c implements i {
    public final K0.c i;
    public final b j;
    public final boolean k;
    public final k l;

    public c(K0.c c0, b b0, boolean z) {
        z1.i.e(c0, "c");
        z1.i.e(b0, "annotationOwner");
        super();
        this.i = c0;
        this.j = b0;
        this.k = z;
        f f0 = new f(this, 14);
        this.l = ((a)c0.i).a.c(f0);
    }

    @Override  // O1.i
    public final O1.c c(l2.c c0) {
        z1.i.e(c0, "fqName");
        b b0 = this.j;
        e e0 = b0.a(c0);
        if(e0 != null) {
            O1.c c1 = (O1.c)this.l.l(e0);
            if(c1 != null) {
                return c1;
            }
        }
        return X1.c.a(c0, b0, this.i);
    }

    @Override  // O1.i
    public final boolean h(l2.c c0) {
        return android.support.v4.media.session.a.H(this, c0);
    }

    @Override  // O1.i
    public final boolean isEmpty() {
        return this.j.s().isEmpty();
    }

    @Override
    public final Iterator iterator() {
        return new M2.f(new g(l.p0(n1.i.y(new M2.k[]{l.r0(n1.l.z(this.j.s()), this.l), n1.i.y(new Object[]{X1.c.a(n.m, this.j, this.i)})})), false, new o(2)));
    }
}

