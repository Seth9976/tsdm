package f0;

import d2.b;
import s3.h;
import z1.i;

public final class g extends h {
    public final Object h;
    public final int i;
    public final a j;

    public g(Object object0, int v, a a0) {
        i.e(object0, "value");
        b.i(v, "verificationMode");
        super();
        this.h = object0;
        this.i = v;
        this.j = a0;
    }

    @Override  // s3.h
    public final h D(String s, y1.b b0) {
        Object object0 = this.h;
        return ((Boolean)b0.l(object0)).booleanValue() ? this : new f(object0, s, this.j, this.i);
    }

    @Override  // s3.h
    public final Object d() {
        return this.h;
    }
}

