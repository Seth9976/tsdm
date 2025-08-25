package W2;

import T2.t;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class j extends t {
    public final AtomicReferenceArray m;

    public j(long v, j j0, int v1) {
        super(v, j0, v1);
        this.m = new AtomicReferenceArray(i.f);
    }

    @Override  // T2.t
    public final int f() {
        return i.f;
    }

    @Override  // T2.t
    public final void g(int v, q1.i i0) {
        this.m.set(v, i.e);
        this.h();
    }

    @Override
    public final String toString() {
        return "SemaphoreSegment[id=" + this.k + ", hashCode=" + this.hashCode() + ']';
    }
}

