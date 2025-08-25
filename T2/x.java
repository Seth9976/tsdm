package T2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public class x {
    private volatile int _size;
    public static final AtomicIntegerFieldUpdater a;

    static {
        x.a = AtomicIntegerFieldUpdater.newUpdater(x.class, "_size");
    }
}

