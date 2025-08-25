package j$.util;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

final class o0 extends e implements b0 {
    @Override  // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer0) {
        e.c(this, consumer0);
    }

    @Override  // j$.util.b0
    public final void forEachRemaining(LongConsumer longConsumer0) {
        Objects.requireNonNull(longConsumer0);
    }

    @Override  // j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    @Override  // j$.util.Spliterator
    public final long getExactSizeIfKnown() {
        return e.d(this);
    }

    @Override  // j$.util.Spliterator
    public final boolean hasCharacteristics(int v) {
        return e.e(this, v);
    }

    @Override  // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer0) {
        return e.h(this, consumer0);
    }

    @Override  // j$.util.b0
    public final boolean tryAdvance(LongConsumer longConsumer0) {
        Objects.requireNonNull(longConsumer0);
        return false;
    }

    @Override  // j$.util.b0
    public final b0 trySplit() {
        return null;
    }

    @Override  // j$.util.e0
    public final e0 trySplit() {
        return null;
    }
}

