package y0;

import C0.a;
import v0.e;
import v0.s;
import v0.t;

public final class a0 implements t {
    public final Class i;
    public final Class j;
    public final s k;

    public a0(Class class0, Class class1, s s0) {
        this.i = class0;
        this.j = class1;
        this.k = s0;
    }

    @Override  // v0.t
    public final s create(e e0, a a0) {
        return a0.a == this.i || a0.a == this.j ? this.k : null;
    }

    @Override
    public final String toString() {
        return "Factory[type=" + this.j.getName() + "+" + this.i.getName() + ",adapter=" + this.k + "]";
    }
}

