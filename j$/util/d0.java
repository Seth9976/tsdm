package j$.util;

import java.util.Comparator;
import java.util.Spliterator.OfPrimitive;
import java.util.Spliterator;
import java.util.function.Consumer;

public final class d0 implements Spliterator.OfPrimitive {
    public final e0 a;

    private d0(e0 e00) {
        this.a = e00;
    }

    public static Spliterator.OfPrimitive a(e0 e00) {
        if(e00 == null) {
            return null;
        }
        if(e00 instanceof c0) {
            return ((c0)e00).a;
        }
        if(e00 instanceof V) {
            return U.a(((V)e00));
        }
        if(e00 instanceof Y) {
            return X.a(((Y)e00));
        }
        return e00 instanceof b0 ? a0.a(((b0)e00)) : new d0(e00);
    }

    @Override
    public final int characteristics() {
        return this.a.characteristics();
    }

    @Override
    public final boolean equals(Object object0) {
        e0 e00 = this.a;
        if(object0 instanceof d0) {
            object0 = ((d0)object0).a;
        }
        return e00.equals(object0);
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
    public final Spliterator.OfPrimitive trySplit() {
        return d0.a(this.a.trySplit());
    }

    @Override
    public final Spliterator trySplit() {
        return Spliterator.Wrapper.convert(this.a.trySplit());
    }
}

