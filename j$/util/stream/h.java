package j$.util.stream;

import j..com.android.tools.r8.a;
import j..util.C;
import java.util.function.IntConsumer;

final class H extends K implements m2 {
    static final F c;
    static final F d;

    static {
        r r0 = new r(2);
        p p0 = new p(5);
        H.c = new F(true, d3.INT_VALUE, C.a(), r0, p0);
        r r1 = new r(2);
        p p1 = new p(5);
        H.d = new F(false, d3.INT_VALUE, C.a(), r1, p1);
    }

    @Override  // j$.util.stream.K, j$.util.stream.m2
    public final void accept(int v) {
        this.accept(v);
    }

    @Override
    public final IntConsumer andThen(IntConsumer intConsumer0) {
        return a.d(this, intConsumer0);
    }

    @Override
    public final Object get() {
        return this.a ? C.d(((int)(((Integer)this.b)))) : null;
    }
}

