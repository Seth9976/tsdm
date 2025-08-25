package S2;

import q1.g;
import q1.h;
import y1.c;

public final class i implements q1.i {
    public final Throwable i;
    public final q1.i j;

    public i(Throwable throwable0, q1.i i0) {
        this.i = throwable0;
        this.j = i0;
    }

    @Override  // q1.i
    public final q1.i b(q1.i i0) {
        return this.j.b(i0);
    }

    @Override  // q1.i
    public final g e(h h0) {
        return this.j.e(h0);
    }

    @Override  // q1.i
    public final q1.i g(h h0) {
        return this.j.g(h0);
    }

    @Override  // q1.i
    public final Object k(Object object0, c c0) {
        return this.j.k(object0, c0);
    }
}

