package j$.util.stream;

import j..com.android.tools.r8.a;
import java.util.function.DoubleConsumer;

public final class o implements DoubleConsumer {
    public final o2 a;

    public o(o2 o20) {
        this.a = o20;
    }

    @Override
    public final void accept(double f) {
        this.a.accept(f);
    }

    @Override
    public final DoubleConsumer andThen(DoubleConsumer doubleConsumer0) {
        return a.c(this, doubleConsumer0);
    }
}

