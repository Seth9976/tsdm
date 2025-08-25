package j$.util.stream;

import j..util.Spliterator;
import j..util.V;
import j..util.e;
import java.util.function.Consumer;

final class s3 extends v3 implements V {
    @Override  // j$.util.stream.x3
    protected final Spliterator a(Spliterator spliterator0, long v, long v1, long v2, long v3) {
        return new s3(((V)spliterator0), v, v1, v2, v3);  // 初始化器: Lj$/util/stream/x3;-><init>(Lj$/util/Spliterator;JJJJ)V
    }

    @Override  // j$.util.stream.v3
    protected final Object b() {
        return new C0(1);
    }

    @Override  // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer0) {
        e.a(this, consumer0);
    }

    @Override  // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer0) {
        return e.f(this, consumer0);
    }
}

