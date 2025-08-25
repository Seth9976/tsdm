package W2;

import C2.f;
import N1.y;
import O2.e;
import T2.a;
import T2.t;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import m1.m;

public class h {
    private volatile int _availablePermits;
    public final f a;
    public static final AtomicReferenceFieldUpdater b;
    public static final AtomicLongFieldUpdater c;
    public static final AtomicReferenceFieldUpdater d;
    private volatile long deqIdx;
    public static final AtomicLongFieldUpdater e;
    private volatile long enqIdx;
    public static final AtomicIntegerFieldUpdater f;
    private volatile Object head;
    private volatile Object tail;

    static {
        h.b = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "head");
        h.c = AtomicLongFieldUpdater.newUpdater(h.class, "deqIdx");
        h.d = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "tail");
        h.e = AtomicLongFieldUpdater.newUpdater(h.class, "enqIdx");
        h.f = AtomicIntegerFieldUpdater.newUpdater(h.class, "_availablePermits");
    }

    public h() {
        j j0 = new j(0L, null, 2);
        this.head = j0;
        this.tail = j0;
        this._availablePermits = 1;
        this.a = new f(this, 13);
    }

    public final void a(c c0) {
        O2.f f2;
        t t1;
        t t0;
        Object object0;
        do {
            do {
                int v = h.f.getAndDecrement(this);
            }
            while(v > 1);
            m m0 = m.a;
            O2.f f0 = c0.i;
            d d0 = c0.j;
            if(v > 0) {
                d.g.set(d0, null);
                f0.z(m0, new b(d0, c0, 0));
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = h.d;
            j j0 = (j)atomicReferenceFieldUpdater0.get(this);
            long v1 = h.e.getAndIncrement(this);
            W2.f f1 = W2.f.q;
            long v2 = v1 / ((long)i.f);
            while(true) {
                object0 = a.a(j0, v2, f1);
                if(a.d(object0)) {
                    goto label_32;
                }
                t0 = a.b(object0);
            label_17:
                t1 = (t)atomicReferenceFieldUpdater0.get(this);
                f2 = f0;
                if(t1.k >= t0.k) {
                    goto label_33;
                }
                if(t0.i()) {
                    break;
                }
                f0 = f2;
            }
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, t1, t0)) {
                    if(t1.e()) {
                        t1.d();
                    }
                    goto label_33;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == t1);
            if(t0.e()) {
                t0.d();
            }
            f0 = f2;
            goto label_17;
        label_32:
            f2 = f0;
        label_33:
            j j1 = (j)a.b(object0);
            int v3 = (int)(v1 % ((long)i.f));
            AtomicReferenceArray atomicReferenceArray0 = j1.m;
            do {
                if(atomicReferenceArray0.compareAndSet(v3, null, c0)) {
                    c0.a(j1, v3);
                    return;
                }
            }
            while(atomicReferenceArray0.get(v3) == null);
            y y0 = i.b;
            y y1 = i.c;
        label_42:
            if(atomicReferenceArray0.compareAndSet(v3, y0, y1)) {
                d.g.set(d0, null);
                f2.z(m0, new b(d0, c0, 0));
                return;
            }
        }
        while(atomicReferenceArray0.get(v3) != y0);
        goto label_42;
    }

    // This method was un-flattened
    public final void b() {
        y y2;
        int v5;
        Object object1;
        j j1;
        Object object0;
        long v1;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0;
        while(true) {
            while(true) {
                while(true) {
                    do {
                    label_0:
                        atomicIntegerFieldUpdater0 = h.f;
                        int v = atomicIntegerFieldUpdater0.getAndIncrement(this);
                        if(v >= 1) {
                            goto label_50;
                        }
                        if(v >= 0) {
                            return;
                        }
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = h.b;
                        j j0 = (j)atomicReferenceFieldUpdater0.get(this);
                        v1 = h.c.getAndIncrement(this);
                        long v2 = v1 / ((long)i.f);
                        g g0 = g.q;
                    alab1:
                        while(true) {
                            object0 = a.a(j0, v2, g0);
                            if(a.d(object0)) {
                                break;
                            }
                            t t0 = a.b(object0);
                            while(true) {
                                t t1 = (t)atomicReferenceFieldUpdater0.get(this);
                                if(t1.k >= t0.k) {
                                    break alab1;
                                }
                                if(!t0.i()) {
                                    break;
                                }
                                do {
                                    if(atomicReferenceFieldUpdater0.compareAndSet(this, t1, t0)) {
                                        if(t1.e()) {
                                            t1.d();
                                        }
                                        break alab1;
                                    }
                                }
                                while(atomicReferenceFieldUpdater0.get(this) == t1);
                                if(t0.e()) {
                                    t0.d();
                                }
                            }
                        }
                        j1 = (j)a.b(object0);
                        j1.a();
                    }
                    while(j1.k > v2);
                    int v3 = (int)(v1 % ((long)i.f));
                    AtomicReferenceArray atomicReferenceArray0 = j1.m;
                    object1 = atomicReferenceArray0.getAndSet(v3, i.b);
                    if(object1 == null) {
                        int v4 = i.a;
                        v5 = 0;
                    label_33:
                        if(v5 >= v4) {
                            y y0 = i.b;
                            y y1 = i.d;
                        label_36:
                            if(atomicReferenceArray0.compareAndSet(v3, y0, y1)) {
                                goto label_0;
                            }
                            break;
                        }
                        else {
                            goto label_39;
                        }
                    }
                    else {
                        goto label_42;
                    }
                    return;
                }
                if(atomicReferenceArray0.get(v3) == y0) {
                    goto label_36;
                }
                return;
            label_39:
                if(atomicReferenceArray0.get(v3) != i.c) {
                    ++v5;
                    goto label_33;
                label_42:
                    if(object1 == i.e) {
                        goto label_0;
                    }
                    break;
                }
                return;
            }
            if(!(object1 instanceof e)) {
                throw new IllegalStateException(("unexpected: " + object1).toString());
            }
            y2 = ((e)object1).f(m.a, this.a);
            if(y2 == null) {
                goto label_0;
            }
            break;
        }
        ((e)object1).m(y2);
        return;
        do {
        label_50:
            int v6 = atomicIntegerFieldUpdater0.get(this);
        }
        while(v6 > 1 && !atomicIntegerFieldUpdater0.compareAndSet(this, v6, 1));
        throw new IllegalStateException("The number of released permits cannot be greater than 1");
    }
}

