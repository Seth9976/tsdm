package j$.util.stream;

import j..util.Y;
import j..util.e;
import java.util.function.Consumer;

final class j1 extends l1 implements Y {
    @Override  // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer0) {
        e.b(this, consumer0);
    }

    @Override  // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer0) {
        return e.g(this, consumer0);
    }
}

