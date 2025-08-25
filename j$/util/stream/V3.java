package j$.util.stream;

import j..util.Objects;
import j..util.e0;
import j..util.e;
import java.util.Comparator;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

abstract class v3 extends x3 implements e0 {
    v3(e0 e00, long v, long v1) {
        super(e00, v, v1, 0L, Math.min(e00.estimateSize(), v1));
    }

    protected abstract Object b();

    @Override  // j$.util.e0
    public final void forEachRemaining(Object object0) {
        Objects.requireNonNull(object0);
        long v = this.e;
        long v1 = this.a;
        if(v1 < v) {
            long v2 = this.d;
            if(v2 < v) {
                if(v2 >= v1 && ((e0)this.c).estimateSize() + v2 <= this.b) {
                    ((e0)this.c).forEachRemaining(object0);
                    this.d = this.e;
                    return;
                }
                while(v1 > this.d) {
                    ((e0)this.c).tryAdvance(this.b());
                    ++this.d;
                }
                while(this.d < this.e) {
                    ((e0)this.c).tryAdvance(object0);
                    ++this.d;
                }
            }
        }
    }

    public void forEachRemaining(DoubleConsumer doubleConsumer0) {
        this.forEachRemaining(doubleConsumer0);
    }

    public void forEachRemaining(IntConsumer intConsumer0) {
        this.forEachRemaining(intConsumer0);
    }

    public void forEachRemaining(LongConsumer longConsumer0) {
        this.forEachRemaining(longConsumer0);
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

    @Override  // j$.util.e0
    public final boolean tryAdvance(Object object0) {
        long v1;
        Objects.requireNonNull(object0);
        long v = this.a;
        if(v < this.e) {
            while(true) {
                v1 = this.d;
                if(v <= v1) {
                    break;
                }
                ((e0)this.c).tryAdvance(this.b());
                ++this.d;
            }
            if(v1 < this.e) {
                this.d = v1 + 1L;
                return ((e0)this.c).tryAdvance(object0);
            }
        }
        return false;
    }

    public boolean tryAdvance(DoubleConsumer doubleConsumer0) {
        return this.tryAdvance(doubleConsumer0);
    }

    public boolean tryAdvance(IntConsumer intConsumer0) {
        return this.tryAdvance(intConsumer0);
    }

    public boolean tryAdvance(LongConsumer longConsumer0) {
        return this.tryAdvance(longConsumer0);
    }
}

