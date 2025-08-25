package T2;

import C2.X;
import O2.B;
import O2.I;
import O2.i0;
import O2.n;
import O2.o;
import O2.t;
import O2.w;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import q1.d;
import q1.i;
import s1.b;
import s1.c;

public final class h extends B implements d, c {
    private volatile Object _reusableCancellableContinuation;
    public final t l;
    public final b m;
    public Object n;
    public final Object o;
    public static final AtomicReferenceFieldUpdater p;

    static {
        h.p = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_reusableCancellableContinuation");
    }

    public h(t t0, b b0) {
        super(-1);
        this.l = t0;
        this.m = b0;
        this.n = a.c;
        this.o = a.k(b0.getContext());
    }

    @Override  // O2.B
    public final void b(Object object0, CancellationException cancellationException0) {
        if(!(object0 instanceof o)) {
            return;
        }
        ((o)object0).getClass();
        throw null;
    }

    @Override  // O2.B
    public final d c() {
        return this;
    }

    @Override  // q1.d
    public final i getContext() {
        return this.m.getContext();
    }

    // 去混淆评级： 低(20)
    @Override  // s1.c
    public final c h() {
        return X.l(this.m) ? this.m : null;
    }

    @Override  // O2.B
    public final Object i() {
        Object object0 = this.n;
        this.n = a.c;
        return object0;
    }

    @Override  // q1.d
    public final void resumeWith(Object object0) {
        b b0 = this.m;
        i i0 = b0.getContext();
        Throwable throwable0 = m1.h.a(object0);
        n n0 = throwable0 == null ? object0 : new n(false, throwable0);
        t t0 = this.l;
        if(t0.h()) {
            this.n = n0;
            this.k = 0;
            t0.f(i0, this);
            return;
        }
        I i1 = i0.a();
        if(i1.k >= 0x100000000L) {
            this.n = n0;
            this.k = 0;
            n1.h h0 = i1.m;
            if(h0 == null) {
                h0 = new n1.h();
                i1.m = h0;
            }
            h0.addLast(this);
            return;
        }
        i1.l(true);
        try {
            i i2 = b0.getContext();
            Object object1 = a.l(i2, this.o);
            try {
                b0.resumeWith(object0);
            }
            finally {
                a.f(i2, object1);
            }
            while(i1.n()) {
            }
        }
        catch(Throwable throwable1) {
            this.g(throwable1, null);
        }
        finally {
            i1.i(true);
        }
    }

    @Override
    public final String toString() {
        return "DispatchedContinuation[" + this.l + ", " + w.k(this.m) + ']';
    }
}

