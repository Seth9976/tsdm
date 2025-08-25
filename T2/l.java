package T2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class l {
    private volatile Object _cur;
    public static final AtomicReferenceFieldUpdater a;

    static {
        l.a = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_cur");
    }

    public l() {
        this._cur = new n(8, false);
    }

    public final boolean a(Runnable runnable0) {
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = l.a;
            n n0 = (n)atomicReferenceFieldUpdater0.get(this);
            int v = n0.a(runnable0);
            switch(v) {
                case 0: {
                    return true;
                label_6:
                    if(v != 2) {
                        continue;
                    }
                    return false;
                }
                case 1: {
                    n n1 = n0.c();
                    break;
                }
                default: {
                    goto label_6;
                }
            }
        label_9:
            if(!atomicReferenceFieldUpdater0.compareAndSet(this, n0, n1) && atomicReferenceFieldUpdater0.get(this) == n0) {
                break;
            }
        }
        goto label_9;
    }

    public final void b() {
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = l.a;
            n n0 = (n)atomicReferenceFieldUpdater0.get(this);
            if(n0.b()) {
                break;
            }
            n n1 = n0.c();
            while(!atomicReferenceFieldUpdater0.compareAndSet(this, n0, n1) && atomicReferenceFieldUpdater0.get(this) == n0) {
            }
        }
    }

    public final int c() {
        n n0 = (n)l.a.get(this);
        n0.getClass();
        long v = n.f.get(n0);
        return 0x3FFFFFFF & ((int)((v & 0xFFFFFFFC0000000L) >> 30)) - ((int)(0x3FFFFFFFL & v));
    }

    public final Object d() {
        Object object0;
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = l.a;
            n n0 = (n)atomicReferenceFieldUpdater0.get(this);
            object0 = n0.d();
            if(object0 != n.g) {
                break;
            }
            n n1 = n0.c();
            while(!atomicReferenceFieldUpdater0.compareAndSet(this, n0, n1) && atomicReferenceFieldUpdater0.get(this) == n0) {
            }
        }
        return object0;
    }
}

