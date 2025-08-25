package v0;

import D0.a;
import D0.b;

public final class r extends s {
    public final s a;

    public r(s s0) {
        this.a = s0;
    }

    @Override  // v0.s
    public final Object b(a a0) {
        if(a0.y() == 9) {
            a0.u();
            return null;
        }
        return this.a.b(a0);
    }

    @Override  // v0.s
    public final void c(b b0, Object object0) {
        if(object0 == null) {
            b0.j();
            return;
        }
        this.a.c(b0, object0);
    }

    @Override
    public final String toString() {
        return "NullSafeTypeAdapter[" + this.a + "]";
    }
}

