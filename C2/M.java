package C2;

import F2.d;
import N1.Q;
import z1.i;

public final class m extends n implements k, d {
    public final B j;
    public final boolean k;

    static {
    }

    public m(B b0, boolean z) {
        this.j = b0;
        this.k = z;
    }

    @Override  // C2.k
    public final boolean J() {
        this.j.I0();
        return this.j.I0().i() instanceof Q;
    }

    @Override  // C2.n
    public final boolean J0() {
        return false;
    }

    @Override  // C2.B
    public final B P0(boolean z) {
        return z ? this.j.P0(true) : this;
    }

    @Override  // C2.B
    public final B Q0(I i0) {
        i.e(i0, "newAttributes");
        return new m(this.j.Q0(i0), this.k);
    }

    @Override  // C2.n
    public final B R0() {
        return this.j;
    }

    @Override  // C2.n
    public final n T0(B b0) {
        return new m(b0, this.k);
    }

    @Override  // C2.k
    public final b0 m(x x0) {
        i.e(x0, "replacement");
        return c.l(x0.L0(), this.k);
    }

    @Override  // C2.B
    public final String toString() {
        return this.j + " & Any";
    }
}

