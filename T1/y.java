package T1;

import c2.b;
import java.util.Collection;
import l2.c;
import n1.u;
import z1.i;

public final class y extends s implements b {
    public final c a;

    public y(c c0) {
        i.e(c0, "fqName");
        super();
        this.a = c0;
    }

    @Override  // c2.b
    public final e a(c c0) {
        i.e(c0, "fqName");
        return null;
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof y && i.a(this.a, ((y)object0).a);
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override  // c2.b
    public final Collection s() {
        return u.i;
    }

    @Override
    public final String toString() {
        return y.class.getName() + ": " + this.a;
    }
}

