package Q1;

import L2.l;
import N1.z;
import b.a;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import l2.c;
import n1.u;
import n1.w;
import v2.f;
import v2.o;
import y1.b;
import z1.i;

public final class O extends o {
    public final z b;
    public final c c;

    public O(z z0, c c0) {
        i.e(z0, "moduleDescriptor");
        i.e(c0, "fqName");
        super();
        this.b = z0;
        this.c = c0;
    }

    @Override  // v2.o
    public final Collection b(f f0, b b0) {
        i.e(f0, "kindFilter");
        Collection collection0 = u.i;
        if(f0.a(f.h)) {
            c c0 = this.c;
            if(!c0.d() || !f0.a.contains(v2.c.a)) {
                z z0 = this.b;
                Collection collection1 = z0.h(c0, b0);
                Collection collection2 = new ArrayList(collection1.size());
                Iterator iterator0 = collection1.iterator();
                while(iterator0.hasNext()) {
                    y y0 = null;
                    Object object0 = iterator0.next();
                    l2.f f1 = ((c)object0).f();
                    i.d(f1, "subFqName.shortName()");
                    if(((Boolean)b0.l(f1)).booleanValue()) {
                        if(!f1.j) {
                            y y1 = (y)z0.O(c0.c(f1));
                            if(!((Boolean)a.J(y1.n, y.p[1])).booleanValue()) {
                                y0 = y1;
                            }
                        }
                        l.a(((AbstractCollection)collection2), y0);
                    }
                }
                return collection2;
            }
        }
        return collection0;
    }

    @Override  // v2.o
    public final Set e() {
        return w.i;
    }

    @Override
    public final String toString() {
        return "subpackages of " + this.c + " from " + this.b;
    }
}

