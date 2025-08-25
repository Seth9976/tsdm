package O2;

import E1.C;
import N1.y;
import T2.a;
import T2.e;
import T2.h;
import T2.s;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import m1.g;
import q1.d;
import q1.i;
import q1.j;
import y1.c;

public abstract class w {
    public static final y a;
    public static final y b;
    public static final y c;
    public static final y d;
    public static final y e;
    public static final y f;
    public static final y g;
    public static final F h;
    public static final F i;

    static {
        w.a = new y("RESUME_TOKEN", 2);
        w.b = new y("CLOSED_EMPTY", 2);
        w.c = new y("COMPLETING_ALREADY", 2);
        w.d = new y("COMPLETING_WAITING_CHILDREN", 2);
        w.e = new y("COMPLETING_RETRY", 2);
        w.f = new y("TOO_LATE_TO_CANCEL", 2);
        w.g = new y("SEALED", 2);
        w.h = new F(false);
        w.i = new F(true);
    }

    public static final e a(i i0) {
        if(i0.e(u.j) == null) {
            i0 = i0.b(new U());
        }
        return new e(i0);
    }

    public static final i b(i i0, i i1, boolean z) {
        boolean z1 = ((Boolean)i0.k(Boolean.FALSE, q.l)).booleanValue();
        boolean z2 = ((Boolean)i1.k(Boolean.FALSE, q.l)).booleanValue();
        if(!z1 && !z2) {
            return i0.b(i1);
        }
        j j0 = j.i;
        i i2 = (i)i0.k(j0, new q(2, 2));
        if(z2) {
            i1 = i1.k(j0, q.k);
        }
        return i2.b(i1);
    }

    public static final String c(Object object0) {
        return Integer.toHexString(System.identityHashCode(object0));
    }

    public static final f d(d d0) {
        f f0;
        Object object0;
        if(!(d0 instanceof h)) {
            return new f(1, d0);
        }
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = h.p;
            object0 = atomicReferenceFieldUpdater0.get(((h)d0));
            y y0 = a.d;
            if(object0 == null) {
                atomicReferenceFieldUpdater0.set(((h)d0), y0);
                f0 = null;
                goto label_12;
            }
            if(object0 instanceof f) {
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(((h)d0), object0, y0)) {
                        f0 = (f)object0;
                    }
                    else {
                        continue;
                    }
                label_12:
                    if(f0 != null) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = f.o;
                        Object object1 = atomicReferenceFieldUpdater1.get(f0);
                        if(object1 instanceof m && ((m)object1).d != null) {
                            f0.o();
                            return new f(2, d0);
                        }
                        f.n.set(f0, 0x1FFFFFFF);
                        atomicReferenceFieldUpdater1.set(f0, b.i);
                        return f0 == null ? new f(2, d0) : f0;
                    }
                    return new f(2, d0);
                }
                while(atomicReferenceFieldUpdater0.get(((h)d0)) == object0);
            }
            else if(object0 != y0 && !(object0 instanceof Throwable)) {
                break;
            }
        }
        throw new IllegalStateException(("Inconsistent state " + object0).toString());
    }

    public static final void e(Throwable throwable0, i i0) {
        try {
            P2.b b0 = (P2.b)i0.e(u.i);
            if(b0 != null) {
                b0.f(throwable0);
                return;
            }
        }
        catch(Throwable throwable1) {
            if(throwable0 != throwable1) {
                RuntimeException runtimeException0 = new RuntimeException("Exception while trying to handle coroutine exception", throwable1);
                C.g(runtimeException0, throwable0);
                throwable0 = runtimeException0;
            }
            a.c(throwable0, i0);
            return;
        }
        a.c(throwable0, i0);
    }

    public static D f(Q q0, V v0, int v1) {
        return ((a0)q0).F((v1 & 1) == 0, (v1 & 2) != 0, v0);
    }

    public static f0 g(v v0, c c0) {
        i i0 = w.b(v0.j(), j.i, true);
        V2.d d0 = O2.C.a;
        if(i0 != d0 && i0.e(q1.e.i) == null) {
            i0 = i0.b(d0);
        }
        f0 f00 = new f0(i0, true);  // 初始化器: LO2/a;-><init>(Lq1/i;Z)V
        f00.T(1, f00, c0);
        return f00;
    }

    public static final Object h(Object object0) {
        return object0 instanceof n ? b.a.k(((n)object0).a) : object0;
    }

    public static final void i(f f0, d d0, boolean z) {
        Object object0 = f.o.get(f0);
        Throwable throwable0 = f0.d(object0);
        g g0 = throwable0 == null ? f0.e(object0) : b.a.k(throwable0);
        if(z) {
            z1.i.c(d0, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
            s1.b b0 = ((h)d0).m;
            i i0 = b0.getContext();
            Object object1 = a.l(i0, ((h)d0).o);
            k0 k00 = object1 == a.f ? null : w.m(b0, i0, object1);
            try {
                b0.resumeWith(g0);
            }
            catch(Throwable throwable1) {
                if(k00 == null || k00.U()) {
                    a.f(i0, object1);
                }
                throw throwable1;
            }
            if(k00 != null && !k00.U()) {
                return;
            }
            a.f(i0, object1);
            return;
        }
        d0.resumeWith(g0);
    }

    public static Object j(c c0) {
        InterruptedException interruptedException0;
        i i1;
        Thread thread0 = Thread.currentThread();
        q1.e e0 = q1.e.i;
        I i0 = i0.a();
        if(((Boolean)i0.k(Boolean.FALSE, q.l)).booleanValue()) {
            i1 = i0.k(j.i, q.k);
            j.i.b(i1);
        }
        else {
            i1 = i0;
        }
        V2.d d0 = O2.C.a;
        if(i1 != d0 && i1.e(e0) == null) {
            i1 = i1.b(d0);
        }
        O2.c c1 = new O2.c(i1, thread0, i0);
        c1.T(1, c1, c0);
        I i2 = c1.m;
        if(i2 != null) {
            i2.l(false);
        }
        try {
            while(!Thread.interrupted()) {
                long v1 = i2 == null ? 0x7FFFFFFFFFFFFFFFL : i2.m();
                if(c1.B() instanceof M) {
                    LockSupport.parkNanos(c1, v1);
                    continue;
                }
                Object object0 = w.l(c1.B());
                n n0 = object0 instanceof n ? ((n)object0) : null;
                if(n0 != null) {
                    throw n0.a;
                }
                return object0;
            }
            interruptedException0 = new InterruptedException();
            c1.p(interruptedException0);
        }
        finally {
            if(i2 != null) {
                i2.i(false);
            }
        }
        throw interruptedException0;
    }

    public static final String k(d d0) {
        if(d0 instanceof h) {
            return d0.toString();
        }
        String s = d0 + '@' + w.c(d0);
        return m1.h.a(s) == null ? s : d0.getClass().getName() + '@' + w.c(d0);
    }

    public static final Object l(Object object0) {
        N n0 = object0 instanceof N ? ((N)object0) : null;
        if(n0 != null) {
            M m0 = n0.a;
            if(m0 != null) {
                return m0;
            }
        }
        return object0;
    }

    public static final k0 m(d d0, i i0, Object object0) {
        k0 k00 = null;
        if(d0 instanceof s1.c && i0.e(l0.i) != null) {
            s1.c c0 = (s1.c)d0;
            while(!(c0 instanceof A)) {
                c0 = c0.h();
                if(c0 == null) {
                    break;
                }
                if(c0 instanceof k0) {
                    k00 = (k0)c0;
                    break;
                }
                if(false) {
                    break;
                }
            }
            if(k00 != null) {
                k00.V(i0, object0);
            }
        }
        return k00;
    }

    public static final Object n(i i0, c c0, s1.f f0) {
        i i1 = f0.j;
        z1.i.b(i1);
        i i2 = ((Boolean)i0.k(Boolean.FALSE, q.l)).booleanValue() ? w.b(i1, i0, false) : i1.b(i0);
        Q q0 = (Q)i2.e(u.j);
        if(q0 != null && !q0.c()) {
            throw ((a0)q0).x();
        }
        if(i2 == i1) {
            s s0 = new s(f0, i2);
            return s3.h.H(s0, s0, c0);
        }
        if(z1.i.a(i2.e(q1.e.i), i1.e(q1.e.i))) {
            k0 k00 = new k0(i2, f0);
            Object object0 = a.l(k00.k, null);
            try {
                return s3.h.H(k00, k00, c0);
            }
            finally {
                a.f(k00.k, object0);
            }
        }
        A a0 = new A(f0, i2);  // 初始化器: LT2/s;-><init>(Lq1/d;Lq1/i;)V
        b.a.h0(c0, a0, a0);
    alab1:
        while(true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = A.m;
            switch(atomicIntegerFieldUpdater0.get(a0)) {
                case 0: {
                    if(!atomicIntegerFieldUpdater0.compareAndSet(a0, 0, 1)) {
                        break;
                    }
                    break alab1;
                }
                case 2: {
                    r1.a a1 = w.l(a0.B());
                    if(a1 instanceof n) {
                        throw ((n)a1).a;
                    }
                    return a1;
                }
                default: {
                    throw new IllegalStateException("Already suspended");
                }
            }
        }
        return r1.a.i;
    }
}

