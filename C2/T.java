package C2;

import N1.Q;
import N1.g;
import z1.i;

public final class t extends T {
    public final Q[] b;
    public final O[] c;
    public final boolean d;

    public t(Q[] arr_q, O[] arr_o, boolean z) {
        i.e(arr_q, "parameters");
        i.e(arr_o, "arguments");
        super();
        this.b = arr_q;
        this.c = arr_o;
        this.d = z;
    }

    @Override  // C2.T
    public final boolean b() {
        return this.d;
    }

    @Override  // C2.T
    public final O d(x x0) {
        g g0 = x0.I0().i();
        Q q0 = g0 instanceof Q ? ((Q)g0) : null;
        if(q0 != null) {
            int v = q0.A0();
            return v >= this.b.length || !i.a(this.b[v].H(), q0.H()) ? null : this.c[v];
        }
        return null;
    }

    @Override  // C2.T
    public final boolean e() {
        return this.c.length == 0;
    }
}

