package j$.util.stream;

import j..com.android.tools.r8.a;
import java.util.function.LongConsumer;

public final class c0 implements LongConsumer {
    public final o2 a;

    public c0(o2 o20) {
        this.a = o20;
    }

    @Override
    public final void accept(long v) {
        this.a.accept(v);
    }

    @Override
    public final LongConsumer andThen(LongConsumer longConsumer0) {
        return a.e(this, longConsumer0);
    }
}

