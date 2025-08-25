package x0;

import C0.a;
import D0.b;
import v0.e;
import v0.s;

public final class g extends s {
    public volatile s a;
    public final boolean b;
    public final boolean c;
    public final e d;
    public final a e;
    public final h f;

    public g(h h0, boolean z, boolean z1, e e0, a a0) {
        this.f = h0;
        this.b = z;
        this.c = z1;
        this.d = e0;
        this.e = a0;
    }

    @Override  // v0.s
    public final Object b(D0.a a0) {
        if(this.b) {
            a0.E();
            return null;
        }
        s s0 = this.a;
        if(s0 == null) {
            s0 = this.d.d(this.f, this.e);
            this.a = s0;
        }
        return s0.b(a0);
    }

    @Override  // v0.s
    public final void c(b b0, Object object0) {
        if(this.c) {
            b0.j();
            return;
        }
        s s0 = this.a;
        if(s0 == null) {
            s0 = this.d.d(this.f, this.e);
            this.a = s0;
        }
        s0.c(b0, object0);
    }
}

