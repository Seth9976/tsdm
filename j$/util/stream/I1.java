package j$.util.stream;

import j..util.V;
import j..util.e;
import java.util.function.Consumer;

final class i1 extends l1 implements V {
    @Override  // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer0) {
        e.a(this, consumer0);
    }

    @Override  // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer0) {
        return e.f(this, consumer0);
    }
}

