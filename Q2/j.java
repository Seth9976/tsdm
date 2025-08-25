package q2;

import C2.x;
import E2.h;
import N1.z;
import m1.m;
import z1.i;

public final class j extends g {
    public final String b;

    public j(String s) {
        super(m.a);
        this.b = s;
    }

    @Override  // q2.g
    public final x a(z z0) {
        i.e(z0, "module");
        return E2.i.c(h.B, new String[]{this.b});
    }

    @Override  // q2.g
    public final Object b() {
        throw new UnsupportedOperationException();
    }

    @Override  // q2.g
    public final String toString() {
        return this.b;
    }
}

