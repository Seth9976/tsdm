package R2;

import S2.c;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class s extends c {
    private volatile Object _state;
    public static final AtomicReferenceFieldUpdater a;

    static {
        s.a = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_state");
    }
}

