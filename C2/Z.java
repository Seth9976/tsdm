package C2;

import B2.j;
import B2.l;
import B2.n;
import D2.f;
import java.util.List;
import y1.a;
import z1.i;
import z1.k;

public final class z extends x {
    public final n j;
    public final k k;
    public final j l;

    public z(n n0, a a0) {
        i.e(n0, "storageManager");
        super();
        this.j = n0;
        this.k = (k)a0;
        this.l = new j(n0, a0);  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
    }

    @Override  // C2.x
    public final I H0() {
        return this.M0().H0();
    }

    @Override  // C2.x
    public final L I0() {
        return this.M0().I0();
    }

    @Override  // C2.x
    public final boolean J0() {
        return this.M0().J0();
    }

    @Override  // C2.x
    public final x K0(f f0) {
        i.e(f0, "kotlinTypeRefiner");
        A2.j j0 = new A2.j(f0, this, 1);
        return new z(this.j, j0);
    }

    @Override  // C2.x
    public final b0 L0() {
        x x0;
        for(x0 = this.M0(); x0 instanceof z; x0 = ((z)x0).M0()) {
        }
        i.c(x0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (b0)x0;
    }

    public final x M0() {
        return (x)this.l.d();
    }

    @Override  // C2.x
    public final v2.n s0() {
        return this.M0().s0();
    }

    @Override
    public final String toString() {
        return this.l.k == l.i || this.l.k == l.j ? "<Not computed yet>" : this.M0().toString();
    }

    @Override  // C2.x
    public final List v0() {
        return this.M0().v0();
    }
}

