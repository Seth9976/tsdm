package u;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import n1.j;

public final class d extends j {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4) {
        this.a = atomicReferenceFieldUpdater0;
        this.b = atomicReferenceFieldUpdater1;
        this.c = atomicReferenceFieldUpdater2;
        this.d = atomicReferenceFieldUpdater3;
        this.e = atomicReferenceFieldUpdater4;
    }

    @Override  // n1.j
    public final boolean a(g g0, c c0) {
        c c1 = c.b;
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = this.d;
            if(atomicReferenceFieldUpdater0.compareAndSet(g0, c0, c1)) {
                return true;
            }
        }
        while(atomicReferenceFieldUpdater0.get(g0) == c0);
        return false;
    }

    @Override  // n1.j
    public final boolean b(g g0, Object object0, Object object1) {
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = this.e;
            if(atomicReferenceFieldUpdater0.compareAndSet(g0, object0, object1)) {
                return true;
            }
        }
        while(atomicReferenceFieldUpdater0.get(g0) == object0);
        return false;
    }

    @Override  // n1.j
    public final boolean c(g g0, f f0, f f1) {
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = this.c;
            if(atomicReferenceFieldUpdater0.compareAndSet(g0, f0, f1)) {
                return true;
            }
        }
        while(atomicReferenceFieldUpdater0.get(g0) == f0);
        return false;
    }

    @Override  // n1.j
    public final void r(f f0, f f1) {
        this.b.lazySet(f0, f1);
    }

    @Override  // n1.j
    public final void s(f f0, Thread thread0) {
        this.a.lazySet(f0, thread0);
    }
}

