package W2;

import N1.y;
import T2.a;

public abstract class i {
    public static final int a;
    public static final y b;
    public static final y c;
    public static final y d;
    public static final y e;
    public static final int f;

    static {
        i.a = a.j("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 12);
        i.b = new y("PERMIT", 2);
        i.c = new y("TAKEN", 2);
        i.d = new y("BROKEN", 2);
        i.e = new y("CANCELLED", 2);
        i.f = a.j("kotlinx.coroutines.semaphore.segmentSize", 16, 12);
    }
}

