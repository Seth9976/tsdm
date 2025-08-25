package C2;

import D2.f;
import N1.Q;
import O2.p;
import b.a;
import n2.g;
import z1.i;

public final class r extends q implements k {
    public r(B b0, B b1) {
        i.e(b0, "lowerBound");
        i.e(b1, "upperBound");
        super(b0, b1);
    }

    // 去混淆评级： 低(20)
    @Override  // C2.k
    public final boolean J() {
        return this.j.I0().i() instanceof Q && i.a(this.j.I0(), this.k.I0());
    }

    @Override  // C2.x
    public final x K0(f f0) {
        i.e(f0, "kotlinTypeRefiner");
        i.e(this.j, "type");
        i.e(this.k, "type");
        return new r(this.j, this.k);
    }

    @Override  // C2.b0
    public final b0 M0(boolean z) {
        return d.j(this.j.P0(z), this.k.P0(z));
    }

    @Override  // C2.b0
    public final b0 N0(f f0) {
        i.e(f0, "kotlinTypeRefiner");
        i.e(this.j, "type");
        i.e(this.k, "type");
        return new r(this.j, this.k);
    }

    @Override  // C2.b0
    public final b0 O0(I i0) {
        i.e(i0, "newAttributes");
        return d.j(this.j.Q0(i0), this.k.Q0(i0));
    }

    @Override  // C2.q
    public final B P0() {
        return this.j;
    }

    @Override  // C2.q
    public final String Q0(g g0, g g1) {
        i.e(g0, "renderer");
        return g1.a.n() ? "(" + g0.Y(this.j) + ".." + g0.Y(this.k) + ')' : g0.F(g0.Y(this.j), g0.Y(this.k), a.u(this));
    }

    @Override  // C2.k
    public final b0 m(x x0) {
        i.e(x0, "replacement");
        b0 b00 = x0.L0();
        if(b00 instanceof q) {
            return c.g(b00, b00);
        }
        if(!(b00 instanceof B)) {
            throw new p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
        }
        return c.g(d.j(((B)b00), ((B)b00).P0(true)), b00);
    }

    @Override  // C2.q
    public final String toString() {
        return "(" + this.j + ".." + this.k + ')';
    }
}

