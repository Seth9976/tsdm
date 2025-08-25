package v0;

import D0.a;
import D0.b;
import y0.B;

public class d extends B {
    public s a;

    public d() {
        this.a = null;
    }

    @Override  // v0.s
    public final Object b(a a0) {
        s s0 = this.a;
        if(s0 == null) {
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
        return s0.b(a0);
    }

    @Override  // v0.s
    public final void c(b b0, Object object0) {
        s s0 = this.a;
        if(s0 == null) {
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
        s0.c(b0, object0);
    }

    @Override  // y0.B
    public final s d() {
        s s0 = this.a;
        if(s0 == null) {
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
        return s0;
    }
}

