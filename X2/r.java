package X2;

import java.util.concurrent.atomic.AtomicReference;
import z1.i;

public abstract class r {
    public static final q a;
    public static final int b;
    public static final AtomicReference[] c;

    static {
        r.a = new q(new byte[0], 0, 0, false);
        int v1 = Integer.highestOneBit(Runtime.getRuntime().availableProcessors() * 2 - 1);
        r.b = v1;
        AtomicReference[] arr_atomicReference = new AtomicReference[v1];
        for(int v = 0; v < v1; ++v) {
            arr_atomicReference[v] = new AtomicReference();
        }
        r.c = arr_atomicReference;
    }

    public static final void a(q q0) {
        i.e(q0, "segment");
        if(q0.f != null || q0.g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if(!q0.d) {
            AtomicReference atomicReference0 = r.c[((int)(Thread.currentThread().getId() & ((long)r.b) - 1L))];
            q q1 = (q)atomicReference0.getAndSet(r.a);
            if(q1 != r.a) {
                int v = q1 == null ? 0 : q1.c;
                if(v >= 0x10000) {
                    atomicReference0.set(q1);
                    return;
                }
                q0.f = q1;
                q0.b = 0;
                q0.c = v + 0x2000;
                atomicReference0.set(q0);
            }
        }
    }

    public static final q b() {
        AtomicReference atomicReference0 = r.c[((int)(Thread.currentThread().getId() & ((long)r.b) - 1L))];
        q q0 = (q)atomicReference0.getAndSet(r.a);
        if(q0 == r.a) {
            return new q();
        }
        if(q0 == null) {
            atomicReference0.set(null);
            return new q();
        }
        atomicReference0.set(q0.f);
        q0.f = null;
        q0.c = 0;
        return q0;
    }
}

