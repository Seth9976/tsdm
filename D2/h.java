package d2;

import C2.B;
import C2.I;
import C2.Z;
import C2.b0;
import C2.c;
import C2.d;
import C2.k;
import C2.n;
import C2.q;
import C2.x;
import z1.i;

public final class h extends n implements k {
    public final B j;

    public h(B b0) {
        i.e(b0, "delegate");
        super();
        this.j = b0;
    }

    @Override  // C2.k
    public final boolean J() {
        return true;
    }

    @Override  // C2.n
    public final boolean J0() {
        return false;
    }

    @Override  // C2.B
    public final b0 O0(I i0) {
        i.e(i0, "newAttributes");
        return new h(this.j.Q0(i0));
    }

    @Override  // C2.B
    public final B P0(boolean z) {
        return z ? this.j.P0(true) : this;
    }

    @Override  // C2.B
    public final B Q0(I i0) {
        i.e(i0, "newAttributes");
        return new h(this.j.Q0(i0));
    }

    @Override  // C2.n
    public final B R0() {
        return this.j;
    }

    @Override  // C2.n
    public final n T0(B b0) {
        return new h(b0);
    }

    @Override  // C2.k
    public final b0 m(x x0) {
        i.e(x0, "replacement");
        b0 b00 = x0.L0();
        if(!Z.f(b00) && !Z.e(b00)) {
            return b00;
        }
        if(b00 instanceof B) {
            b0 b01 = ((B)b00).P0(false);
            return !Z.f(((B)b00)) ? b01 : new h(((B)b01));
        }
        if(!(b00 instanceof q)) {
            throw new IllegalStateException(("Incorrect type: " + b00).toString());
        }
        B b0 = ((q)b00).j.P0(false);
        if(Z.f(((q)b00).j)) {
            b0 = new h(b0);
        }
        B b1 = ((q)b00).k.P0(false);
        if(Z.f(((q)b00).k)) {
            b1 = new h(b1);
        }
        return c.A(d.j(b0, b1), c.e(b00));
    }
}

