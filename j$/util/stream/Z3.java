package j$.util.stream;

import j..com.android.tools.r8.a;
import j..util.Spliterator;
import j..util.Y;
import j..util.e;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

final class z3 extends B3 implements Y, IntConsumer {
    int f;

    @Override
    public final void accept(int v) {
        this.f = v;
    }

    @Override
    public final IntConsumer andThen(IntConsumer intConsumer0) {
        return a.d(this, intConsumer0);
    }

    @Override  // j$.util.stream.E3
    protected final Spliterator c(Spliterator spliterator0) {
        return new z3(((Y)spliterator0), this);  // 初始化器: Lj$/util/stream/E3;-><init>(Lj$/util/Spliterator;Lj$/util/stream/E3;)V
    }

    @Override  // j$.util.stream.B3
    protected final void e(Object object0) {
        ((IntConsumer)object0).accept(this.f);
    }

    @Override  // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer0) {
        e.b(this, consumer0);
    }

    @Override  // j$.util.stream.B3
    protected final i3 h(int v) {
        return new g3(v);
    }

    @Override  // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer0) {
        return e.g(this, consumer0);
    }
}

