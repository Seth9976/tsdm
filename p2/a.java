package p2;

import C2.B;
import C2.I;
import C2.L;
import C2.O;
import C2.b0;
import C2.x;
import D2.f;
import F2.b;
import java.util.List;
import n1.u;
import v2.n;
import z1.i;

public final class a extends B implements b {
    public final O j;
    public final c k;
    public final boolean l;
    public final I m;

    public a(O o0, c c0, boolean z, I i0) {
        i.e(o0, "typeProjection");
        i.e(i0, "attributes");
        super();
        this.j = o0;
        this.k = c0;
        this.l = z;
        this.m = i0;
    }

    @Override  // C2.x
    public final I H0() {
        return this.m;
    }

    @Override  // C2.x
    public final L I0() {
        return this.k;
    }

    @Override  // C2.x
    public final boolean J0() {
        return this.l;
    }

    @Override  // C2.x
    public final x K0(f f0) {
        i.e(f0, "kotlinTypeRefiner");
        return new a(this.j.d(f0), this.k, this.l, this.m);
    }

    @Override  // C2.B
    public final b0 M0(boolean z) {
        return z == this.l ? this : new a(this.j, this.k, z, this.m);
    }

    @Override  // C2.b0
    public final b0 N0(f f0) {
        i.e(f0, "kotlinTypeRefiner");
        return new a(this.j.d(f0), this.k, this.l, this.m);
    }

    @Override  // C2.B
    public final B P0(boolean z) {
        return z == this.l ? this : new a(this.j, this.k, z, this.m);
    }

    @Override  // C2.B
    public final B Q0(I i0) {
        i.e(i0, "newAttributes");
        return new a(this.j, this.k, this.l, i0);
    }

    @Override  // C2.x
    public final n s0() {
        return E2.i.a(1, true, new String[0]);
    }

    // 去混淆评级： 低(20)
    @Override  // C2.B
    public final String toString() {
        return "Captured(" + this.j + ')' + (this.l ? "?" : "");
    }

    @Override  // C2.x
    public final List v0() {
        return u.i;
    }
}

