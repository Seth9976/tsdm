package j$.util.stream;

import j..util.Spliterator;
import java.util.function.DoubleConsumer;

final class z extends B {
    @Override  // j$.util.stream.b
    final boolean Q() {
        throw new UnsupportedOperationException();
    }

    @Override  // j$.util.stream.b
    final o2 R(int v, o2 o20) {
        throw new UnsupportedOperationException();
    }

    @Override  // j$.util.stream.B
    public final void forEach(DoubleConsumer doubleConsumer0) {
        if(!this.isParallel()) {
            B.Z(this.T()).forEachRemaining(doubleConsumer0);
            return;
        }
        super.forEach(doubleConsumer0);
    }

    @Override  // j$.util.stream.B
    public final void forEachOrdered(DoubleConsumer doubleConsumer0) {
        if(!this.isParallel()) {
            B.Z(this.T()).forEachRemaining(doubleConsumer0);
            return;
        }
        super.forEachOrdered(doubleConsumer0);
    }

    @Override  // j$.util.stream.E
    public final E parallel() {
        this.parallel();
        return this;
    }

    @Override  // j$.util.stream.E
    public final E sequential() {
        this.sequential();
        return this;
    }

    @Override  // j$.util.stream.b, j$.util.stream.h
    public final Spliterator spliterator() {
        return this.spliterator();
    }

    @Override  // j$.util.stream.h
    public final h unordered() {
        return !this.L() ? this : new u(this, c3.r, 1);
    }
}

