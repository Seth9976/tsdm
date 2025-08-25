package j$.util;

import java.util.Comparator;
import java.util.Spliterator.OfLong;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

public final class Z implements b0 {
    public final Spliterator.OfLong a;

    private Z(Spliterator.OfLong spliterator$OfLong0) {
        this.a = spliterator$OfLong0;
    }

    public static b0 a(Spliterator.OfLong spliterator$OfLong0) {
        if(spliterator$OfLong0 == null) {
            return null;
        }
        return spliterator$OfLong0 instanceof a0 ? ((a0)spliterator$OfLong0).a : new Z(spliterator$OfLong0);
    }

    @Override  // j$.util.Spliterator
    public final int characteristics() {
        return this.a.characteristics();
    }

    @Override
    public final boolean equals(Object object0) {
        Spliterator.OfLong spliterator$OfLong0 = this.a;
        if(object0 instanceof Z) {
            object0 = ((Z)object0).a;
        }
        return spliterator$OfLong0.equals(object0);
    }

    @Override  // j$.util.Spliterator
    public final long estimateSize() {
        return this.a.estimateSize();
    }

    @Override  // j$.util.e0
    public final void forEachRemaining(Object object0) {
        this.a.forEachRemaining(object0);
    }

    @Override  // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer0) {
        this.a.forEachRemaining(consumer0);
    }

    @Override  // j$.util.b0
    public final void forEachRemaining(LongConsumer longConsumer0) {
        this.a.forEachRemaining(longConsumer0);
    }

    @Override  // j$.util.Spliterator
    public final Comparator getComparator() {
        return this.a.getComparator();
    }

    @Override  // j$.util.Spliterator
    public final long getExactSizeIfKnown() {
        return this.a.getExactSizeIfKnown();
    }

    @Override  // j$.util.Spliterator
    public final boolean hasCharacteristics(int v) {
        return this.a.hasCharacteristics(v);
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override  // j$.util.e0
    public final boolean tryAdvance(Object object0) {
        return this.a.tryAdvance(object0);
    }

    @Override  // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer0) {
        return this.a.tryAdvance(consumer0);
    }

    @Override  // j$.util.b0
    public final boolean tryAdvance(LongConsumer longConsumer0) {
        return this.a.tryAdvance(longConsumer0);
    }

    @Override  // j$.util.Spliterator
    public final Spliterator trySplit() {
        return f0.a(this.a.trySplit());
    }

    @Override  // j$.util.b0
    public final b0 trySplit() {
        return Z.a(this.a.trySplit());
    }

    @Override  // j$.util.e0
    public final e0 trySplit() {
        return c0.a(this.a.trySplit());
    }
}

