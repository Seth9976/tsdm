package j$.util;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

final class n0 extends e implements Y {
    @Override  // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer0) {
        e.b(this, consumer0);
    }

    @Override  // j$.util.Y
    public final void forEachRemaining(IntConsumer intConsumer0) {
        Objects.requireNonNull(intConsumer0);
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
        return e.g(this, consumer0);
    }

    @Override  // j$.util.Y
    public final boolean tryAdvance(IntConsumer intConsumer0) {
        Objects.requireNonNull(intConsumer0);
        return false;
    }

    @Override  // j$.util.Y
    public final Y trySplit() {
        return null;
    }

    @Override  // j$.util.e0
    public final e0 trySplit() {
        return null;
    }
}

