package j$.util;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

final class m0 extends e implements V {
    @Override  // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer0) {
        e.a(this, consumer0);
    }

    @Override  // j$.util.V
    public final void forEachRemaining(DoubleConsumer doubleConsumer0) {
        Objects.requireNonNull(doubleConsumer0);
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
        return e.f(this, consumer0);
    }

    @Override  // j$.util.V
    public final boolean tryAdvance(DoubleConsumer doubleConsumer0) {
        Objects.requireNonNull(doubleConsumer0);
        return false;
    }

    @Override  // j$.util.V
    public final V trySplit() {
        return null;
    }

    @Override  // j$.util.e0
    public final e0 trySplit() {
        return null;
    }
}

