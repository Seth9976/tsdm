package v2;

import C2.T;
import C2.W;
import N1.P;
import N1.g;
import N1.k;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import m1.j;
import n1.y;
import y1.b;
import z1.i;

public final class t implements n {
    public final n b;
    public final W c;
    public HashMap d;
    public final j e;

    public t(n n0, W w0) {
        i.e(n0, "workerScope");
        i.e(w0, "givenSubstitutor");
        super();
        this.b = n0;
        T t0 = w0.f();
        i.d(t0, "givenSubstitutor.substitution");
        this.c = new W(y.w(t0));
        this.e = new j(new s(this, 0));
    }

    @Override  // v2.n
    public final Set a() {
        return this.b.a();
    }

    @Override  // v2.p
    public final Collection b(f f0, b b0) {
        i.e(f0, "kindFilter");
        return (Collection)this.e.getValue();
    }

    @Override  // v2.n
    public final Set c() {
        return this.b.c();
    }

    @Override  // v2.p
    public final g d(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        i.e(b0, "location");
        g g0 = this.b.d(f0, b0);
        return g0 == null ? null : ((g)this.h(g0));
    }

    @Override  // v2.n
    public final Set e() {
        return this.b.e();
    }

    @Override  // v2.n
    public final Collection f(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        return this.i(this.b.f(f0, b0));
    }

    @Override  // v2.n
    public final Collection g(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        return this.i(this.b.g(f0, b0));
    }

    public final N1.j h(N1.j j0) {
        W w0 = this.c;
        if(w0.a.e()) {
            return j0;
        }
        if(this.d == null) {
            this.d = new HashMap();
        }
        HashMap hashMap0 = this.d;
        i.b(hashMap0);
        k k0 = hashMap0.get(j0);
        if(k0 == null) {
            if(!(j0 instanceof P)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + j0).toString());
            }
            k0 = ((P)j0).f(w0);
            if(k0 == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + j0 + " substitution fails");
            }
            hashMap0.put(j0, k0);
            return k0;
        }
        return k0;
    }

    public final Collection i(Collection collection0) {
        if(this.c.a.e()) {
            return collection0;
        }
        if(collection0.isEmpty()) {
            return collection0;
        }
        int v = collection0.size();
        Collection collection1 = new LinkedHashSet((v < 3 ? 3 : v / 3 + v + 1));
        for(Object object0: collection0) {
            ((AbstractCollection)collection1).add(this.h(((N1.j)object0)));
        }
        return collection1;
    }
}

