package q2;

import A2.l;
import C2.I;
import C2.L;
import C2.d;
import E2.e;
import N1.g;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import m1.j;
import n1.u;
import z1.i;

public final class m implements L {
    public final Set a;
    public final j b;

    public m(Set set0) {
        I.j.getClass();
        i.e(I.k, "attributes");
        e e0 = E2.i.a(2, true, new String[]{"unknown integer literal type"});
        d.s(I.k, this, u.i, e0, false);
        this.b = new j(new l(this, 27));
        this.a = set0;
    }

    @Override  // C2.L
    public final K1.i g() {
        throw null;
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
        return (List)this.b.getValue();
    }

    @Override  // C2.L
    public final List k() {
        return u.i;
    }

    @Override
    public final String toString() {
        return "IntegerLiteralType" + ("[" + n1.l.K(this.a, ",", null, null, q2.l.j, 30) + ']');
    }
}

