package S1;

import N2.m;
import f2.b;
import z1.i;

public final class c {
    public final Class a;
    public final b b;

    public c(Class class0, b b0) {
        this.a = class0;
        this.b = b0;
    }

    public final String a() {
        return m.Z(this.a.getName(), '.', '/') + ".class";
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof c && i.a(this.a, ((c)object0).a);
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public final String toString() {
        return c.class.getName() + ": " + this.a;
    }
}

