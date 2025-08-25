package j$.util.stream;

import j..util.Spliterator;
import java.util.function.LongConsumer;

final class h0 extends j0 {
    @Override  // j$.util.stream.b
    final boolean Q() {
        throw new UnsupportedOperationException();
    }

    @Override  // j$.util.stream.b
    final o2 R(int v, o2 o20) {
        throw new UnsupportedOperationException();
    }

    @Override  // j$.util.stream.j0
    public final void forEach(LongConsumer longConsumer0) {
        if(!this.isParallel()) {
            j0.Z(this.T()).forEachRemaining(longConsumer0);
            return;
        }
        super.forEach(longConsumer0);
    }

    @Override  // j$.util.stream.j0
    public final void forEachOrdered(LongConsumer longConsumer0) {
        if(!this.isParallel()) {
            j0.Z(this.T()).forEachRemaining(longConsumer0);
            return;
        }
        super.forEachOrdered(longConsumer0);
    }

    @Override  // j$.util.stream.m0
    public final m0 parallel() {
        this.parallel();
        return this;
    }

    @Override  // j$.util.stream.m0
    public final m0 sequential() {
        this.sequential();
        return this;
    }

    @Override  // j$.util.stream.b, j$.util.stream.h
    public final Spliterator spliterator() {
        return this.spliterator();
    }

    @Override  // j$.util.stream.h
    public final h unordered() {
        return !this.L() ? this : new w(this, c3.r, 4);
    }
}

