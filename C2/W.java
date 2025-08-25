package C2;

import F2.f;
import N1.g;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import n1.j;
import n1.l;
import n1.u;
import v2.n;
import y1.b;
import z1.i;

public final class w implements L, f {
    public x a;
    public final LinkedHashSet b;
    public final int c;

    public w(AbstractCollection abstractCollection0) {
        i.e(abstractCollection0, "typesToIntersect");
        super();
        abstractCollection0.isEmpty();
        LinkedHashSet linkedHashSet0 = new LinkedHashSet(abstractCollection0);
        this.b = linkedHashSet0;
        this.c = linkedHashSet0.hashCode();
    }

    public final B b() {
        I.j.getClass();
        n n0 = j.e("member scope for intersection type", this.b);
        C2.f f0 = new C2.f(this, 1);
        return d.t(I.k, this, u.i, false, n0, f0);
    }

    public final String c(b b0) {
        i.e(b0, "getProperTypeRelatedToStringify");
        C2.u u0 = new C2.u(b0);
        return l.K(l.W(this.b, u0), " & ", "{", "}", new C2.f(b0, 2), 24);
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof w ? i.a(this.b, ((w)object0).b) : false;
    }

    @Override  // C2.L
    public final K1.i g() {
        Object object0 = this.b.iterator().next();
        K1.i i0 = ((x)object0).I0().g();
        i.d(i0, "intersectedTypes.iterato…xt().constructor.builtIns");
        return i0;
    }

    @Override  // C2.L
    public final boolean h() {
        return false;
    }

    @Override
    public final int hashCode() {
        return this.c;
    }

    @Override  // C2.L
    public final g i() {
        return null;
    }

    @Override  // C2.L
    public final Collection j() {
        return this.b;
    }

    @Override  // C2.L
    public final List k() {
        return u.i;
    }

    @Override
    public final String toString() {
        return this.c(v.j);
    }
}

