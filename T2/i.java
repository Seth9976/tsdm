package T2;

import D.a;
import O2.t;
import O2.z;
import V2.k;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public final class i extends t implements z {
    public final k k;
    public final int l;
    public final l m;
    public final Object n;
    public static final AtomicIntegerFieldUpdater o;
    private volatile int runningWorkers;

    static {
        i.o = AtomicIntegerFieldUpdater.newUpdater(i.class, "runningWorkers");
    }

    public i(k k0, int v) {
        this.k = k0;
        this.l = v;
        if(k0 instanceof z) {
            z z0 = (z)k0;
        }
        this.m = new l();
        this.n = new Object();
    }

    @Override  // O2.t
    public final void f(q1.i i0, Runnable runnable0) {
        this.m.a(runnable0);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = i.o;
        if(atomicIntegerFieldUpdater0.get(this) < this.l) {
            synchronized(this.n) {
                if(atomicIntegerFieldUpdater0.get(this) >= this.l) {
                    return;
                }
                atomicIntegerFieldUpdater0.incrementAndGet(this);
            }
            Runnable runnable1 = this.i();
            if(runnable1 != null) {
                a a0 = new a(this, runnable1, 2, false);
                this.k.f(this, a0);
            }
        }
    }

    public final Runnable i() {
        Runnable runnable0;
        while((runnable0 = (Runnable)this.m.d()) == null) {
            synchronized(this.n) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = i.o;
                atomicIntegerFieldUpdater0.decrementAndGet(this);
                if(this.m.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater0.incrementAndGet(this);
            }
        }
        return runnable0;
    }
}

