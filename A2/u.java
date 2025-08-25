package a2;

import A2.j;
import B2.i;
import B2.k;
import K0.c;
import N1.e;
import N1.g;
import T1.o;
import T1.y;
import Z1.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import n1.w;
import v2.f;
import y1.b;

public final class u extends C {
    public final y n;
    public final p o;
    public final i p;
    public final k q;

    public u(c c0, y y0, p p0) {
        z1.i.e(p0, "ownerDescriptor");
        super(c0, null);
        this.n = y0;
        this.o = p0;
        j j0 = new j(c0, this, 16);
        ((a)c0.i).a.getClass();
        this.p = new i(((a)c0.i).a, j0);
        A2.k k0 = new A2.k(this, c0, 6);
        this.q = ((a)c0.i).a.c(k0);
    }

    @Override  // a2.y
    public final Collection b(f f0, b b0) {
        z1.i.e(f0, "kindFilter");
        if(!f0.a(f.l | f.e)) {
            return n1.u.i;
        }
        Iterable iterable0 = (Iterable)this.d.d();
        Collection collection0 = new ArrayList();
        for(Object object0: iterable0) {
            N1.j j0 = (N1.j)object0;
            if(j0 instanceof e) {
                l2.f f1 = ((e)j0).getName();
                z1.i.d(f1, "it.name");
                if(((Boolean)b0.l(f1)).booleanValue()) {
                    ((ArrayList)collection0).add(object0);
                }
            }
        }
        return collection0;
    }

    @Override  // v2.o
    public final g d(l2.f f0, V1.b b0) {
        z1.i.e(f0, "name");
        z1.i.e(b0, "location");
        return this.v(f0, null);
    }

    @Override  // a2.y
    public final Collection g(l2.f f0, V1.b b0) {
        z1.i.e(f0, "name");
        return n1.u.i;
    }

    @Override  // a2.y
    public final Set h(f f0, v2.k k0) {
        z1.i.e(f0, "kindFilter");
        if(!f0.a(f.e)) {
            return w.i;
        }
        Set set0 = (Set)this.p.d();
        if(set0 != null) {
            Set set1 = new HashSet();
            for(Object object0: set0) {
                ((HashSet)set1).add(l2.f.e(((String)object0)));
            }
            return set1;
        }
        this.n.getClass();
        return new LinkedHashSet();
    }

    @Override  // a2.y
    public final Set i(f f0, v2.k k0) {
        z1.i.e(f0, "kindFilter");
        return w.i;
    }

    @Override  // a2.y
    public final a2.c k() {
        return a2.b.a;
    }

    @Override  // a2.y
    public final void m(LinkedHashSet linkedHashSet0, l2.f f0) {
        z1.i.e(f0, "name");
    }

    @Override  // a2.y
    public final Set o(f f0) {
        z1.i.e(f0, "kindFilter");
        return w.i;
    }

    @Override  // a2.y
    public final N1.j q() {
        return this.o;
    }

    public final e v(l2.f f0, o o0) {
        z1.i.e(f0, "name");
        String s = f0.b();
        z1.i.d(s, "name.asString()");
        if(s.length() > 0 && !f0.j) {
            Set set0 = (Set)this.p.d();
            if(o0 != null || set0 == null || set0.contains(f0.b())) {
                q q0 = new q(f0, o0);
                return (e)this.q.l(q0);
            }
        }
        return null;
    }
}

