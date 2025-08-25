package I2;

import C2.h;
import java.util.Iterator;

public final class r extends a {
    public final h i;
    public final int j;

    public r(int v, h h0) {
        this.i = h0;
        this.j = v;
    }

    @Override  // I2.a
    public final int d() {
        return 1;
    }

    @Override  // I2.a
    public final Object get(int v) {
        return v == this.j ? this.i : null;
    }

    @Override  // I2.a
    public final Iterator iterator() {
        return new q(this, 0);
    }

    @Override  // I2.a
    public final void k(int v, h h0) {
        throw new IllegalStateException();
    }
}

