package j$.util.stream;

import j..com.android.tools.r8.a;
import j..util.Spliterator;
import j..util.V;
import j..util.e;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

final class y3 extends B3 implements V, DoubleConsumer {
    double f;

    @Override
    public final void accept(double f) {
        this.f = f;
    }

    @Override
    public final DoubleConsumer andThen(DoubleConsumer doubleConsumer0) {
        return a.c(this, doubleConsumer0);
    }

    @Override  // j$.util.stream.E3
    protected final Spliterator c(Spliterator spliterator0) {
        return new y3(((V)spliterator0), this);  // 初始化器: Lj$/util/stream/E3;-><init>(Lj$/util/Spliterator;Lj$/util/stream/E3;)V
    }

    @Override  // j$.util.stream.B3
    protected final void e(Object object0) {
        ((DoubleConsumer)object0).accept(this.f);
    }

    @Override  // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer0) {
        e.a(this, consumer0);
    }

    @Override  // j$.util.stream.B3
    protected final i3 h(int v) {
        return new f3(v);
    }

    @Override  // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer0) {
        return e.f(this, consumer0);
    }
}

