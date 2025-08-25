package j$.util;

import j..com.android.tools.r8.a;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

final class h0 implements L, z, IntConsumer {
    boolean a;
    int b;
    final Y c;

    h0(Y y0) {
        this.c = y0;
        this.a = false;
    }

    @Override
    public final void accept(int v) {
        this.a = true;
        this.b = v;
    }

    @Override
    public final IntConsumer andThen(IntConsumer intConsumer0) {
        return a.d(this, intConsumer0);
    }

    @Override  // j$.util.Q
    public final void forEachRemaining(Object object0) {
        this.forEachRemaining(((IntConsumer)object0));
    }

    @Override  // j$.util.L, j$.util.z
    public final void forEachRemaining(Consumer consumer0) {
        if(consumer0 instanceof IntConsumer) {
            this.forEachRemaining(((IntConsumer)consumer0));
            return;
        }
        Objects.requireNonNull(consumer0);
        if(!v0.a) {
            Objects.requireNonNull(consumer0);
            this.forEachRemaining(new I(consumer0));
            return;
        }
        v0.a(h0.class, "{0} calling PrimitiveIterator.OfInt.forEachRemainingInt(action::accept)");
        throw null;
    }

    @Override  // j$.util.L
    public final void forEachRemaining(IntConsumer intConsumer0) {
        Objects.requireNonNull(intConsumer0);
        while(this.hasNext()) {
            intConsumer0.accept(this.nextInt());
        }
    }

    @Override
    public final boolean hasNext() {
        if(!this.a) {
            this.c.tryAdvance(this);
        }
        return this.a;
    }

    @Override  // j$.util.L
    public final Integer next() {
        if(!v0.a) {
            return this.nextInt();
        }
        v0.a(h0.class, "{0} calling PrimitiveIterator.OfInt.nextInt()");
        throw null;
    }

    @Override
    public final Object next() {
        return this.next();
    }

    @Override  // j$.util.L
    public final int nextInt() {
        if(!this.a && !this.hasNext()) {
            throw new NoSuchElementException();
        }
        this.a = false;
        return this.b;
    }
}

