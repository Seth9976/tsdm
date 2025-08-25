package p2;

import C2.O;
import C2.x;
import D2.i;
import N1.g;
import java.util.Collection;
import java.util.List;
import n1.m;
import n1.u;

public final class c implements b {
    public final O a;
    public i b;

    public c(O o0) {
        z1.i.e(o0, "projection");
        super();
        this.a = o0;
        o0.a();
    }

    @Override  // p2.b
    public final O a() {
        return this.a;
    }

    @Override  // C2.L
    public final K1.i g() {
        K1.i i0 = this.a.b().I0().g();
        z1.i.d(i0, "projection.type.constructor.builtIns");
        return i0;
    }

    @Override  // C2.L
    public final boolean h() {
        return false;
    }

    @Override  // C2.L
    public final g i() {
        return null;
    }

    @Override  // C2.L
    public final Collection j() {
        O o0 = this.a;
        x x0 = o0.a() == 3 ? o0.b() : this.g().o();
        z1.i.d(x0, "if (projection.projectio… builtIns.nullableAnyType");
        return m.j(x0);
    }

    @Override  // C2.L
    public final List k() {
        return u.i;
    }

    @Override
    public final String toString() {
        return "CapturedTypeConstructor(" + this.a + ')';
    }
}

