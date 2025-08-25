package j$.util.stream;

import j..util.Objects;
import j..util.Spliterator;
import j..util.V;
import j..util.e0;
import j..util.e;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

final class n3 extends e3 implements V {
    @Override  // j$.util.stream.e3
    final void d() {
        R2 r20 = new R2();  // 初始化器: Lj$/util/stream/X2;-><init>()V
        this.h = r20;
        Objects.requireNonNull(r20);
        m3 m30 = new m3(r20, 0);
        this.e = this.b.W(m30);
        this.f = new a(2, this);
    }

    @Override  // j$.util.stream.e3
    final e3 e(Spliterator spliterator0) {
        return new n3(this.b, spliterator0, this.a);  // 初始化器: Lj$/util/stream/e3;-><init>(Lj$/util/stream/b;Lj$/util/Spliterator;Z)V
    }

    @Override  // j$.util.e0
    public final void forEachRemaining(Object object0) {
        this.forEachRemaining(((DoubleConsumer)object0));
    }

    @Override  // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer0) {
        e.a(this, consumer0);
    }

    @Override  // j$.util.V
    public final void forEachRemaining(DoubleConsumer doubleConsumer0) {
        if(this.h == null && !this.i) {
            Objects.requireNonNull(doubleConsumer0);
            this.c();
            Objects.requireNonNull(doubleConsumer0);
            m3 m30 = new m3(doubleConsumer0, 1);
            this.b.V(this.d, m30);
            this.i = true;
            return;
        }
        while(this.tryAdvance(doubleConsumer0)) {
        }
    }

    @Override  // j$.util.e0
    public final boolean tryAdvance(Object object0) {
        return this.tryAdvance(((DoubleConsumer)object0));
    }

    @Override  // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer0) {
        return e.f(this, consumer0);
    }

    @Override  // j$.util.V
    public final boolean tryAdvance(DoubleConsumer doubleConsumer0) {
        Objects.requireNonNull(doubleConsumer0);
        boolean z = this.a();
        if(z) {
            R2 r20 = (R2)this.h;
            long v = this.g;
            int v1 = r20.u(v);
            doubleConsumer0.accept((r20.c != 0 || v1 != 0 ? ((double[][])r20.f)[v1][((int)(v - r20.d[v1]))] : ((double[])r20.e)[((int)v)]));
        }
        return z;
    }

    @Override  // j$.util.stream.e3, j$.util.Spliterator
    public final Spliterator trySplit() {
        return (V)super.trySplit();
    }

    @Override  // j$.util.V
    public final V trySplit() {
        return (V)super.trySplit();
    }

    @Override  // j$.util.e0
    public final e0 trySplit() {
        return (V)super.trySplit();
    }
}

