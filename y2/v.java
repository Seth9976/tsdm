package y2;

import N1.N;
import Q1.B;
import i2.f;
import l2.c;

public abstract class v {
    public final f a;
    public final B b;
    public final N c;

    public v(f f0, B b0, N n0) {
        this.a = f0;
        this.b = b0;
        this.c = n0;
    }

    public abstract c a();

    @Override
    public final String toString() {
        return this.getClass().getSimpleName() + ": " + this.a();
    }
}

