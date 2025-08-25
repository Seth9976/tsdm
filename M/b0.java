package M;

import n1.B;
import q1.b;
import q1.g;
import q1.h;
import q1.j;
import y1.c;
import z1.i;

public final class b0 implements g {
    public final b0 i;
    public final N j;

    public b0(b0 b00, N n0) {
        i.e(n0, "instance");
        super();
        this.i = b00;
        this.j = n0;
    }

    @Override  // q1.i
    public final q1.i b(q1.i i0) {
        i.e(i0, "context");
        return i0 == j.i ? this : ((q1.i)i0.k(this, new b(1)));
    }

    public final void d(N n0) {
        if(this.j == n0) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
        }
        b0 b00 = this.i;
        if(b00 != null) {
            b00.d(n0);
        }
    }

    @Override  // q1.i
    public final g e(h h0) {
        return B.i(this, h0);
    }

    @Override  // q1.i
    public final q1.i g(h h0) {
        return B.k(this, h0);
    }

    @Override  // q1.g
    public final h getKey() {
        return a0.i;
    }

    @Override  // q1.i
    public final Object k(Object object0, c c0) {
        return c0.k(object0, this);
    }
}

