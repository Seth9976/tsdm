package O2;

import T2.a;
import T2.s;
import q1.d;
import q1.e;
import q1.i;
import s1.f;

public final class k0 extends s {
    public final ThreadLocal m;
    private volatile boolean threadLocalIsSet;

    public k0(i i0, f f0) {
        super(f0, (i0.e(l0.i) == null ? i0.b(l0.i) : i0));
        this.m = new ThreadLocal();
        z1.i.b(f0.j);
        if(!(f0.j.e(e.i) instanceof t)) {
            Object object0 = a.l(i0, null);
            a.f(i0, object0);
            this.V(i0, object0);
        }
    }

    public final boolean U() {
        int v = !this.threadLocalIsSet || this.m.get() != null ? 0 : 1;
        this.m.remove();
        return v ^ 1;
    }

    public final void V(i i0, Object object0) {
        this.threadLocalIsSet = true;
        m1.f f0 = new m1.f(i0, object0);
        this.m.set(f0);
    }

    @Override  // T2.s
    public final void o(Object object0) {
        if(this.threadLocalIsSet) {
            m1.f f0 = (m1.f)this.m.get();
            if(f0 != null) {
                a.f(((i)f0.i), f0.j);
            }
            this.m.remove();
        }
        Object object1 = w.h(object0);
        d d0 = this.l;
        i i0 = d0.getContext();
        k0 k00 = null;
        Object object2 = a.l(i0, null);
        if(object2 != a.f) {
            k00 = w.m(d0, i0, object2);
        }
        try {
            this.l.resumeWith(object1);
        }
        catch(Throwable throwable0) {
            if(k00 == null || k00.U()) {
                a.f(i0, object2);
            }
            throw throwable0;
        }
        if(k00 != null && !k00.U()) {
            return;
        }
        a.f(i0, object2);
    }
}

