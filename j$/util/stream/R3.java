package j$.util.stream;

import j..util.Objects;
import j..util.Spliterator;
import j..util.b0;
import j..util.e0;
import j..util.e;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

final class r3 extends e3 implements b0 {
    @Override  // j$.util.stream.e3
    final void d() {
        V2 v20 = new V2();  // 初始化器: Lj$/util/stream/X2;-><init>()V
        this.h = v20;
        Objects.requireNonNull(v20);
        q3 q30 = new q3(v20, 0);
        this.e = this.b.W(q30);
        this.f = new a(4, this);
    }

    @Override  // j$.util.stream.e3
    final e3 e(Spliterator spliterator0) {
        return new r3(this.b, spliterator0, this.a);  // 初始化器: Lj$/util/stream/e3;-><init>(Lj$/util/stream/b;Lj$/util/Spliterator;Z)V
    }

    @Override  // j$.util.e0
    public final void forEachRemaining(Object object0) {
        this.forEachRemaining(((LongConsumer)object0));
    }

    @Override  // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer0) {
        e.c(this, consumer0);
    }

    @Override  // j$.util.b0
    public final void forEachRemaining(LongConsumer longConsumer0) {
        if(this.h == null && !this.i) {
            Objects.requireNonNull(longConsumer0);
            this.c();
            Objects.requireNonNull(longConsumer0);
            q3 q30 = new q3(longConsumer0, 1);
            this.b.V(this.d, q30);
            this.i = true;
            return;
        }
        while(this.tryAdvance(longConsumer0)) {
        }
    }

    @Override  // j$.util.e0
    public final boolean tryAdvance(Object object0) {
        return this.tryAdvance(((LongConsumer)object0));
    }

    @Override  // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer0) {
        return e.h(this, consumer0);
    }

    @Override  // j$.util.b0
    public final boolean tryAdvance(LongConsumer longConsumer0) {
        Objects.requireNonNull(longConsumer0);
        boolean z = this.a();
        if(z) {
            V2 v20 = (V2)this.h;
            long v = this.g;
            int v1 = v20.u(v);
            longConsumer0.accept((v20.c != 0 || v1 != 0 ? ((long[][])v20.f)[v1][((int)(v - v20.d[v1]))] : ((long[])v20.e)[((int)v)]));
        }
        return z;
    }

    @Override  // j$.util.stream.e3, j$.util.Spliterator
    public final Spliterator trySplit() {
        return (b0)super.trySplit();
    }

    @Override  // j$.util.b0
    public final b0 trySplit() {
        return (b0)super.trySplit();
    }

    @Override  // j$.util.e0
    public final e0 trySplit() {
        return (b0)super.trySplit();
    }
}

