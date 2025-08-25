package v2;

import A2.z;
import N1.e;
import N1.g;
import N1.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import n1.u;
import y1.b;

public final class i extends o {
    public final n b;

    public i(n n0) {
        z1.i.e(n0, "workerScope");
        super();
        this.b = n0;
    }

    @Override  // v2.o
    public final Set a() {
        return this.b.a();
    }

    @Override  // v2.o
    public final Collection b(f f0, b b0) {
        z1.i.e(f0, "kindFilter");
        int v = f.l & f0.b;
        f f1 = v == 0 ? null : new f(v, f0.a);
        if(f1 == null) {
            return u.i;
        }
        Collection collection0 = this.b.b(f1, b0);
        Collection collection1 = new ArrayList();
        for(Object object0: collection0) {
            if(object0 instanceof h) {
                ((ArrayList)collection1).add(object0);
            }
        }
        return collection1;
    }

    @Override  // v2.o
    public final Set c() {
        return this.b.c();
    }

    @Override  // v2.o
    public final g d(l2.f f0, V1.b b0) {
        z1.i.e(f0, "name");
        z1.i.e(b0, "location");
        g g0 = this.b.d(f0, b0);
        if(g0 != null) {
            g g1 = g0 instanceof e ? ((e)g0) : null;
            if(g1 != null) {
                return g1;
            }
            if(g0 instanceof z) {
                return (z)g0;
            }
        }
        return null;
    }

    @Override  // v2.o
    public final Set e() {
        return this.b.e();
    }

    @Override
    public final String toString() {
        return "Classes from " + this.b;
    }
}

