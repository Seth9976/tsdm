package O2;

import n1.B;
import q1.b;
import q1.g;
import q1.h;
import q1.i;
import q1.j;
import y1.c;

public final class l0 implements g, h {
    public static final l0 i;

    static {
        l0.i = new l0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // q1.i
    public final i b(i i0) {
        z1.i.e(i0, "context");
        return i0 == j.i ? this : ((i)i0.k(this, new b(1)));
    }

    @Override  // q1.i
    public final g e(h h0) {
        return B.i(this, h0);
    }

    @Override  // q1.i
    public final i g(h h0) {
        return B.k(this, h0);
    }

    @Override  // q1.g
    public final h getKey() {
        return this;
    }

    @Override  // q1.i
    public final Object k(Object object0, c c0) {
        return c0.k(object0, this);
    }
}

