package j$.util.stream;

import j..util.b0;
import j..util.e;
import java.util.function.Consumer;

final class k1 extends l1 implements b0 {
    @Override  // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer0) {
        e.c(this, consumer0);
    }

    @Override  // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer0) {
        return e.h(this, consumer0);
    }
}

