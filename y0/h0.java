package y0;

import D0.a;
import D0.b;
import java.util.concurrent.atomic.AtomicBoolean;
import v0.s;

public class h0 extends s {
    @Override  // v0.s
    public final Object b(a a0) {
        return new AtomicBoolean(a0.o());
    }

    @Override  // v0.s
    public final void c(b b0, Object object0) {
        b0.t(((AtomicBoolean)object0).get());
    }
}

