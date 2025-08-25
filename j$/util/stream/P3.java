package j$.util.stream;

import j..util.Objects;
import j..util.Spliterator;
import j..util.Y;
import j..util.e0;
import j..util.e;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

final class p3 extends e3 implements Y {
    @Override  // j$.util.stream.e3
    final void d() {
        T2 t20 = new T2();  // 初始化器: Lj$/util/stream/X2;-><init>()V
        this.h = t20;
        Objects.requireNonNull(t20);
        o3 o30 = new o3(t20, 0);
        this.e = this.b.W(o30);
        this.f = new a(3, this);
    }

    @Override  // j$.util.stream.e3
    final e3 e(Spliterator spliterator0) {
        return new p3(this.b, spliterator0, this.a);  // 初始化器: Lj$/util/stream/e3;-><init>(Lj$/util/stream/b;Lj$/util/Spliterator;Z)V
    }

    @Override  // j$.util.e0
    public final void forEachRemaining(Object object0) {
        this.forEachRemaining(((IntConsumer)object0));
    }

    @Override  // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer0) {
        e.b(this, consumer0);
    }

    @Override  // j$.util.Y
    public final void forEachRemaining(IntConsumer intConsumer0) {
        if(this.h == null && !this.i) {
            Objects.requireNonNull(intConsumer0);
            this.c();
            Objects.requireNonNull(intConsumer0);
            o3 o30 = new o3(intConsumer0, 1);
            this.b.V(this.d, o30);
            this.i = true;
            return;
        }
        while(this.tryAdvance(intConsumer0)) {
        }
    }

    @Override  // j$.util.e0
    public final boolean tryAdvance(Object object0) {
        return this.tryAdvance(((IntConsumer)object0));
    }

    @Override  // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer0) {
        return e.g(this, consumer0);
    }

    @Override  // j$.util.Y
    public final boolean tryAdvance(IntConsumer intConsumer0) {
        Objects.requireNonNull(intConsumer0);
        boolean z = this.a();
        if(z) {
            T2 t20 = (T2)this.h;
            long v = this.g;
            int v1 = t20.u(v);
            intConsumer0.accept((t20.c != 0 || v1 != 0 ? ((int[][])t20.f)[v1][((int)(v - t20.d[v1]))] : ((int[])t20.e)[((int)v)]));
        }
        return z;
    }

    @Override  // j$.util.stream.e3, j$.util.Spliterator
    public final Spliterator trySplit() {
        return (Y)super.trySplit();
    }

    @Override  // j$.util.Y
    public final Y trySplit() {
        return (Y)super.trySplit();
    }

    @Override  // j$.util.e0
    public final e0 trySplit() {
        return (Y)super.trySplit();
    }
}

