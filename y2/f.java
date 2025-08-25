package y2;

import l2.b;
import z1.i;

public final class f {
    public final b a;
    public final d b;

    public f(b b0, d d0) {
        i.e(b0, "classId");
        super();
        this.a = b0;
        this.b = d0;
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof f && i.a(this.a, ((f)object0).a);
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }
}

