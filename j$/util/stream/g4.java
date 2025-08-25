package j$.util.stream;

import j..com.android.tools.r8.a;
import j..util.Spliterator;
import j..util.Y;
import j..util.e0;
import j..util.e;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

final class g4 extends j4 implements Y, IntConsumer {
    int e;
    public final int f;

    public g4(Spliterator spliterator0, int v) {
        this.f = v;
        super(spliterator0);
    }

    public g4(Spliterator spliterator0, j4 j40, int v) {
        this.f = v;
        super(spliterator0, j40);
    }

    @Override
    public final void accept(int v) {
        this.d = this.d + 1 & 0x3F;
        this.e = v;
    }

    @Override
    public final IntConsumer andThen(IntConsumer intConsumer0) {
        return a.d(this, intConsumer0);
    }

    @Override  // j$.util.stream.j4
    final Spliterator c(Spliterator spliterator0) {
        return this.f == 0 ? new g4(((Y)spliterator0), this, 0) : new g4(((Y)spliterator0), this, 1);
    }

    @Override  // j$.util.e0
    public final void forEachRemaining(Object object0) {
        this.forEachRemaining(((IntConsumer)object0));
    }

    @Override  // j$.util.stream.j4, j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer0) {
        e.b(this, consumer0);
    }

    @Override  // j$.util.Y
    public final void forEachRemaining(IntConsumer intConsumer0) {
        while(this.tryAdvance(intConsumer0)) {
        }
    }

    @Override  // j$.util.e0
    public boolean tryAdvance(Object object0) {
        if(this.f != 1) {
            return this.tryAdvance(((IntConsumer)object0));
        }
        this.tryAdvance(((IntConsumer)object0));
        return false;
    }

    @Override  // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer0) {
        return e.g(this, consumer0);
    }

    @Override  // j$.util.Y
    public final boolean tryAdvance(IntConsumer intConsumer0) {
        if(this.f != 0) {
            if(this.c && this.b() && ((Y)this.a).tryAdvance(this)) {
                throw new NullPointerException();
            }
            this.c = false;
            return false;
        }
        Spliterator spliterator0 = this.a;
        if(this.c) {
            this.c = false;
            boolean z = ((Y)spliterator0).tryAdvance(this);
            if(z && this.b()) {
                throw new NullPointerException();
            }
            if(z) {
                intConsumer0.accept(this.e);
                return true;
            }
            return false;
        }
        return ((Y)spliterator0).tryAdvance(intConsumer0);
    }

    @Override  // j$.util.stream.j4, j$.util.Spliterator
    public Spliterator trySplit() {
        return this.f != 1 ? super.trySplit() : this.trySplit();
    }

    @Override  // j$.util.stream.j4, j$.util.Y
    public Y trySplit() {
        if(this.f != 1) {
            return super.trySplit();
        }
        return this.b.get() ? null : ((Y)super.trySplit());
    }

    @Override  // j$.util.stream.j4, j$.util.e0
    public e0 trySplit() {
        return this.f != 1 ? super.trySplit() : this.trySplit();
    }
}

