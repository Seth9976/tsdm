package T2;

import O2.d0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import q1.i;

public abstract class t extends d implements d0 {
    private volatile int cleanedAndPointers;
    public final long k;
    public static final AtomicIntegerFieldUpdater l;

    static {
        t.l = AtomicIntegerFieldUpdater.newUpdater(t.class, "cleanedAndPointers");
    }

    public t(long v, t t0, int v1) {
        super(t0);
        this.k = v;
        this.cleanedAndPointers = v1 << 16;
    }

    @Override  // T2.d
    public final boolean c() {
        return t.l.get(this) == this.f() && this.b() != null;
    }

    public final boolean e() {
        return t.l.addAndGet(this, 0xFFFF0000) == this.f() && this.b() != null;
    }

    public abstract int f();

    public abstract void g(int arg1, i arg2);

    public final void h() {
        if(t.l.incrementAndGet(this) == this.f()) {
            this.d();
        }
    }

    public final boolean i() {
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = t.l;
            int v = atomicIntegerFieldUpdater0.get(this);
            if(v == this.f() && this.b() != null) {
                return false;
            }
        }
        while(!atomicIntegerFieldUpdater0.compareAndSet(this, v, v + 0x10000));
        return true;
    }
}

