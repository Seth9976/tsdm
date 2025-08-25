package C2;

import N1.Q;
import b2.a;
import z1.i;

public final class N {
    public final Q a;
    public final a b;

    public N(Q q0, a a0) {
        i.e(q0, "typeParameter");
        i.e(a0, "typeAttr");
        super();
        this.a = q0;
        this.b = a0;
    }

    // 去混淆评级： 低(30)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof N ? i.a(((N)object0).a, this.a) && i.a(((N)object0).b, this.b) : false;
    }

    @Override
    public final int hashCode() {
        int v = this.a.hashCode();
        return this.b.hashCode() + v * 0x1F + v;
    }

    @Override
    public final String toString() {
        return "DataToEraseUpperBound(typeParameter=" + this.a + ", typeAttr=" + this.b + ')';
    }
}

