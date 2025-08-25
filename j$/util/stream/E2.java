package j$.util.stream;

import java.util.function.Consumer;

final class e2 extends g2 {
    @Override  // j$.util.stream.b
    final boolean Q() {
        throw new UnsupportedOperationException();
    }

    @Override  // j$.util.stream.b
    final o2 R(int v, o2 o20) {
        throw new UnsupportedOperationException();
    }

    @Override  // j$.util.stream.g2
    public final void forEach(Consumer consumer0) {
        if(!this.isParallel()) {
            this.T().forEachRemaining(consumer0);
            return;
        }
        super.forEach(consumer0);
    }

    @Override  // j$.util.stream.g2
    public final void forEachOrdered(Consumer consumer0) {
        if(!this.isParallel()) {
            this.T().forEachRemaining(consumer0);
            return;
        }
        super.forEachOrdered(consumer0);
    }

    @Override  // j$.util.stream.h
    public final h unordered() {
        return !this.L() ? this : new d2(this, c3.r, 1);  // 初始化器: Lj$/util/stream/f2;-><init>(Lj$/util/stream/b;II)V
    }
}

