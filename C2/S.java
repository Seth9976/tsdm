package C2;

import D2.f;
import n2.g;
import n2.k;
import z1.i;

public final class s extends q implements a0 {
    public final q l;
    public final x m;

    public s(q q0, x x0) {
        i.e(q0, "origin");
        i.e(x0, "enhancement");
        super(q0.j, q0.k);
        this.l = q0;
        this.m = x0;
    }

    @Override  // C2.x
    public final x K0(f f0) {
        i.e(f0, "kotlinTypeRefiner");
        i.e(this.l, "type");
        i.e(this.m, "type");
        return new s(this.l, this.m);
    }

    @Override  // C2.b0
    public final b0 M0(boolean z) {
        return c.A(this.l.M0(z), this.m.L0().M0(z));
    }

    @Override  // C2.b0
    public final b0 N0(f f0) {
        i.e(f0, "kotlinTypeRefiner");
        i.e(this.l, "type");
        i.e(this.m, "type");
        return new s(this.l, this.m);
    }

    @Override  // C2.b0
    public final b0 O0(I i0) {
        i.e(i0, "newAttributes");
        return c.A(this.l.O0(i0), this.m);
    }

    @Override  // C2.q
    public final B P0() {
        return this.l.P0();
    }

    @Override  // C2.q
    public final String Q0(g g0, g g1) {
        i.e(g0, "renderer");
        g1.a.getClass();
        return ((Boolean)g1.a.m.a(k.W[11], g1.a)).booleanValue() ? g0.Y(this.m) : this.l.Q0(g0, g1);
    }

    @Override  // C2.a0
    public final b0 S() {
        return this.l;
    }

    @Override  // C2.a0
    public final x f0() {
        return this.m;
    }

    @Override  // C2.q
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.m + ")] " + this.l;
    }
}

