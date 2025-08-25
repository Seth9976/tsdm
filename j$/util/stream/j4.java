package j$.util.stream;

import j..util.Spliterator;
import j..util.V;
import j..util.Y;
import j..util.b0;
import j..util.e0;
import j..util.e;
import java.util.Comparator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

abstract class j4 implements Spliterator {
    final Spliterator a;
    final AtomicBoolean b;
    boolean c;
    int d;

    j4(Spliterator spliterator0) {
        this.c = true;
        this.a = spliterator0;
        this.b = new AtomicBoolean();
    }

    j4(Spliterator spliterator0, j4 j40) {
        this.c = true;
        this.a = spliterator0;
        j40.getClass();
        this.b = j40.b;
    }

    final boolean b() {
        return this.d != 0 || !this.b.get();
    }

    abstract Spliterator c(Spliterator arg1);

    @Override  // j$.util.Spliterator
    public final int characteristics() {
        return this.a.characteristics() & 0xFFFFBFBF;
    }

    @Override  // j$.util.Spliterator
    public final long estimateSize() {
        return this.a.estimateSize();
    }

    @Override  // j$.util.Spliterator
    public void forEachRemaining(Consumer consumer0) {
        while(this.tryAdvance(consumer0)) {
        }
    }

    @Override  // j$.util.Spliterator
    public final Comparator getComparator() {
        return this.a.getComparator();
    }

    @Override  // j$.util.Spliterator
    public final long getExactSizeIfKnown() {
        return -1L;
    }

    @Override  // j$.util.Spliterator
    public final boolean hasCharacteristics(int v) {
        return e.e(this, v);
    }

    @Override  // j$.util.Spliterator
    public Spliterator trySplit() {
        Spliterator spliterator0 = this.a.trySplit();
        return spliterator0 == null ? null : this.c(spliterator0);
    }

    public V trySplit() {
        return (V)this.trySplit();
    }

    public Y trySplit() {
        return (Y)this.trySplit();
    }

    public b0 trySplit() {
        return (b0)this.trySplit();
    }

    public e0 trySplit() {
        return (e0)this.trySplit();
    }
}

