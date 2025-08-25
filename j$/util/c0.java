package j$.util;

import java.util.Comparator;
import java.util.Spliterator.OfDouble;
import java.util.Spliterator.OfInt;
import java.util.Spliterator.OfLong;
import java.util.Spliterator.OfPrimitive;
import java.util.function.Consumer;

public final class c0 implements e0 {
    public final Spliterator.OfPrimitive a;

    private c0(Spliterator.OfPrimitive spliterator$OfPrimitive0) {
        this.a = spliterator$OfPrimitive0;
    }

    public static e0 a(Spliterator.OfPrimitive spliterator$OfPrimitive0) {
        if(spliterator$OfPrimitive0 == null) {
            return null;
        }
        if(spliterator$OfPrimitive0 instanceof d0) {
            return ((d0)spliterator$OfPrimitive0).a;
        }
        if(spliterator$OfPrimitive0 instanceof Spliterator.OfDouble) {
            return T.a(((Spliterator.OfDouble)spliterator$OfPrimitive0));
        }
        if(spliterator$OfPrimitive0 instanceof Spliterator.OfInt) {
            return W.a(((Spliterator.OfInt)spliterator$OfPrimitive0));
        }
        return spliterator$OfPrimitive0 instanceof Spliterator.OfLong ? Z.a(((Spliterator.OfLong)spliterator$OfPrimitive0)) : new c0(spliterator$OfPrimitive0);
    }

    @Override  // j$.util.Spliterator
    public final int characteristics() {
        return this.a.characteristics();
    }

    @Override
    public final boolean equals(Object object0) {
        Spliterator.OfPrimitive spliterator$OfPrimitive0 = this.a;
        if(object0 instanceof c0) {
            object0 = ((c0)object0).a;
        }
        return spliterator$OfPrimitive0.equals(object0);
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

    @Override  // j$.util.Spliterator
    public final Spliterator trySplit() {
        return f0.a(this.a.trySplit());
    }

    @Override  // j$.util.e0
    public final e0 trySplit() {
        return c0.a(this.a.trySplit());
    }
}

