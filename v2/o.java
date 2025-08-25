package v2;

import L2.c;
import N1.g;
import Q1.N;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import n1.u;
import y1.b;
import z1.i;

public abstract class o implements n {
    @Override  // v2.n
    public Set a() {
        Collection collection0 = this.b(f.p, c.j);
        Set set0 = new LinkedHashSet();
        for(Object object0: collection0) {
            if(object0 instanceof N) {
                l2.f f0 = ((N)object0).getName();
                i.d(f0, "it.name");
                set0.add(f0);
            }
        }
        return set0;
    }

    @Override  // v2.p
    public Collection b(f f0, b b0) {
        i.e(f0, "kindFilter");
        return u.i;
    }

    @Override  // v2.n
    public Set c() {
        Collection collection0 = this.b(f.q, c.j);
        Set set0 = new LinkedHashSet();
        for(Object object0: collection0) {
            if(object0 instanceof N) {
                l2.f f0 = ((N)object0).getName();
                i.d(f0, "it.name");
                set0.add(f0);
            }
        }
        return set0;
    }

    @Override  // v2.p
    public g d(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        i.e(b0, "location");
        return null;
    }

    @Override  // v2.n
    public Set e() {
        return null;
    }

    @Override  // v2.n
    public Collection f(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        return u.i;
    }

    @Override  // v2.n
    public Collection g(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        return u.i;
    }
}

