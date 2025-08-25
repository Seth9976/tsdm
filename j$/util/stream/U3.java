package j$.util.stream;

import j..util.Spliterator;
import j..util.b0;
import j..util.e;
import java.util.function.Consumer;

final class u3 extends v3 implements b0 {
    @Override  // j$.util.stream.x3
    protected final Spliterator a(Spliterator spliterator0, long v, long v1, long v2, long v3) {
        return new u3(((b0)spliterator0), v, v1, v2, v3);  // 初始化器: Lj$/util/stream/x3;-><init>(Lj$/util/Spliterator;JJJJ)V
    }

    @Override  // j$.util.stream.v3
    protected final Object b() {
        return new G0(1);
    }

    @Override  // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer0) {
        e.c(this, consumer0);
    }

    @Override  // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer0) {
        return e.h(this, consumer0);
    }
}

