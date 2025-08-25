package j$.util.stream;

import j..util.Objects;
import j..util.Spliterator;
import j..util.e;
import java.util.Comparator;
import java.util.function.Consumer;

final class w3 extends x3 implements Spliterator {
    w3(Spliterator spliterator0, long v, long v1) {
        super(spliterator0, v, v1, 0L, Math.min(spliterator0.estimateSize(), v1));
    }

    @Override  // j$.util.stream.x3
    protected final Spliterator a(Spliterator spliterator0, long v, long v1, long v2, long v3) {
        return new w3(spliterator0, v, v1, v2, v3);  // 初始化器: Lj$/util/stream/x3;-><init>(Lj$/util/Spliterator;JJJJ)V
    }

    @Override  // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer0) {
        Objects.requireNonNull(consumer0);
        long v = this.e;
        long v1 = this.a;
        if(v1 < v) {
            long v2 = this.d;
            if(v2 < v) {
                if(v2 >= v1 && this.c.estimateSize() + v2 <= this.b) {
                    this.c.forEachRemaining(consumer0);
                    this.d = this.e;
                    return;
                }
                while(v1 > this.d) {
                    this.c.tryAdvance(new b2(5));
                    ++this.d;
                }
                while(this.d < this.e) {
                    this.c.tryAdvance(consumer0);
                    ++this.d;
                }
            }
        }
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

    @Override  // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer0) {
        long v1;
        Objects.requireNonNull(consumer0);
        long v = this.a;
        if(v >= this.e) {
            return false;
        }
        while(true) {
            v1 = this.d;
            if(v <= v1) {
                break;
            }
            this.c.tryAdvance(new b2(4));
            ++this.d;
        }
        if(v1 >= this.e) {
            return false;
        }
        this.d = v1 + 1L;
        return this.c.tryAdvance(consumer0);
    }
}

