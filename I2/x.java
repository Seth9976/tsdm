package I2;

import E1.C;
import K1.i;
import Y1.f;
import s2.d;
import y1.b;
import z1.k;

public abstract class x implements e {
    public final k a;
    public final String b;

    public x(String s, b b0) {
        this.a = (k)b0;
        this.b = "must return " + s;
    }

    @Override  // I2.e
    public final String a(f f0) {
        return C.Q(this, f0);
    }

    @Override  // I2.e
    public final boolean b(f f0) {
        C2.x x0 = f0.o;
        i i0 = d.e(f0);
        return z1.i.a(x0, ((b)this.a).l(i0));
    }

    @Override  // I2.e
    public final String c() {
        return this.b;
    }
}

