package j$.util;

import java.util.Comparator;
import java.util.Spliterator.OfLong;
import java.util.Spliterator.OfPrimitive;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

public final class a0 implements Spliterator.OfLong {
    public final b0 a;

    private a0(b0 b00) {
        this.a = b00;
    }

    public static Spliterator.OfLong a(b0 b00) {
        if(b00 == null) {
            return null;
        }
        return b00 instanceof Z ? ((Z)b00).a : new a0(b00);
    }

    @Override
    public final int characteristics() {
        return this.a.characteristics();
    }

    @Override
    public final boolean equals(Object object0) {
        b0 b00 = this.a;
        if(object0 instanceof a0) {
            object0 = ((a0)object0).a;
        }
        return b00.equals(object0);
    }

    @Override
    public final long estimateSize() {
        return this.a.estimateSize();
    }

    @Override
    public final void forEachRemaining(Object object0) {
        this.a.forEachRemaining(object0);
    }

    @Override
    public final void forEachRemaining(Consumer consumer0) {
        this.a.forEachRemaining(consumer0);
    }

    @Override
    public final void forEachRemaining(LongConsumer longConsumer0) {
        this.a.forEachRemaining(longConsumer0);
    }

    @Override
    public final Comparator getComparator() {
        return this.a.getComparator();
    }

    @Override
    public final long getExactSizeIfKnown() {
        return this.a.getExactSizeIfKnown();
    }

    @Override
    public final boolean hasCharacteristics(int v) {
        return this.a.hasCharacteristics(v);
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public final boolean tryAdvance(Object object0) {
        return this.a.tryAdvance(object0);
    }

    @Override
    public final boolean tryAdvance(Consumer consumer0) {
        return this.a.tryAdvance(consumer0);
    }

    @Override
    public final boolean tryAdvance(LongConsumer longConsumer0) {
        return this.a.tryAdvance(longConsumer0);
    }

    @Override
    public final Spliterator.OfLong trySplit() {
        return a0.a(this.a.trySplit());
    }

    @Override
    public final Spliterator.OfPrimitive trySplit() {
        return d0.a(this.a.trySplit());
    }

    @Override
    public final Spliterator trySplit() {
        return Spliterator.Wrapper.convert(this.a.trySplit());
    }
}

