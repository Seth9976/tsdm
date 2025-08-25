package W2;

import N1.y;
import O2.f;
import O2.w;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import m1.m;
import n1.j;
import s1.b;

public final class d extends h implements a {
    public static final AtomicReferenceFieldUpdater g;
    private volatile Object owner;

    static {
        d.g = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "owner");
    }

    public d() {
        this.owner = e.a;
    }

    public final Object c(b b0) {
        boolean z = this.d();
        m m0 = m.a;
        if(!z) {
            f f0 = w.d(j.q(b0));
            try {
                this.a(new c(this, f0));
            }
            catch(Throwable throwable0) {
                f0.y();
                throw throwable0;
            }
            m m1 = f0.r();
            r1.a a0 = r1.a.i;
            if(m1 != a0) {
                m1 = m0;
            }
            return m1 == a0 ? m1 : m0;
        }
        return m0;
    }

    public final boolean d() {
        while(true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = h.f;
            int v = atomicIntegerFieldUpdater0.get(this);
            if(v > 1) {
                do {
                    int v1 = atomicIntegerFieldUpdater0.get(this);
                }
                while(v1 > 1 && !atomicIntegerFieldUpdater0.compareAndSet(this, v1, 1));
            }
            else {
                if(v <= 0) {
                    return false;
                }
                if(atomicIntegerFieldUpdater0.compareAndSet(this, v, v - 1)) {
                    break;
                }
            }
        }
        d.g.set(this, null);
        return true;
    }

    public final void e(Object object0) {
        while(Math.max(h.f.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = d.g;
            Object object1 = atomicReferenceFieldUpdater0.get(this);
            y y0 = e.a;
            if(object1 != y0) {
                if(object1 != object0 && object0 != null) {
                    throw new IllegalStateException(("This mutex is locked by " + object1 + ", but " + object0 + " is expected").toString());
                }
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, object1, y0)) {
                        this.b();
                        return;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == object1);
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    @Override
    public final String toString() {
        return "Mutex@" + w.c(this) + "[isLocked=" + (Math.max(h.f.get(this), 0) == 0) + ",owner=" + d.g.get(this) + ']';
    }
}

