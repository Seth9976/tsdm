package O2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public class n {
    private volatile int _handled;
    public final Throwable a;
    public static final AtomicIntegerFieldUpdater b;

    static {
        n.b = AtomicIntegerFieldUpdater.newUpdater(n.class, "_handled");
    }

    public n(boolean z, Throwable throwable0) {
        this.a = throwable0;
        this._handled = z;
    }

    @Override
    public final String toString() {
        return this.getClass().getSimpleName() + '[' + this.a + ']';
    }
}

