package C2;

import F2.c;
import java.util.List;
import n2.g;
import v2.n;
import z1.i;

public abstract class q extends b0 implements c {
    public final B j;
    public final B k;

    public q(B b0, B b1) {
        i.e(b0, "lowerBound");
        i.e(b1, "upperBound");
        super();
        this.j = b0;
        this.k = b1;
    }

    @Override  // C2.x
    public final I H0() {
        return this.P0().H0();
    }

    @Override  // C2.x
    public final L I0() {
        return this.P0().I0();
    }

    @Override  // C2.x
    public final boolean J0() {
        return this.P0().J0();
    }

    public abstract B P0();

    public abstract String Q0(g arg1, g arg2);

    @Override  // C2.x
    public n s0() {
        return this.P0().s0();
    }

    @Override
    public String toString() {
        return g.e.Y(this);
    }

    @Override  // C2.x
    public final List v0() {
        return this.P0().v0();
    }
}

