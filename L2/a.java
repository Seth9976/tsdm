package l2;

import N2.m;
import z1.i;

public final class a {
    public final c a;
    public final f b;

    static {
        c.j(h.f);
    }

    public a(c c0, f f0) {
        i.e(c0, "packageName");
        super();
        this.a = c0;
        this.b = f0;
    }

    // 去混淆评级： 低(30)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 || object0 instanceof a && i.a(this.a, ((a)object0).a) && this.b.equals(((a)object0).b);
    }

    @Override
    public final int hashCode() {
        return (this.b.hashCode() + this.a.hashCode() * 961) * 0x1F;
    }

    @Override
    public final String toString() {
        String s = m.Z(this.a.b(), '.', '/') + "/" + this.b;
        i.d(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }
}

