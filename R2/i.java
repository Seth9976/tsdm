package R2;

import B2.a;
import M.q;
import S2.n;
import m1.m;

public final class i implements d {
    public final a i;
    public final q j;

    public i(a a0, q q0) {
        this.i = a0;
        this.j = q0;
    }

    @Override  // R2.d
    public final Object U(e e0, q1.d d0) {
        n n1;
        Throwable throwable2;
        i i0;
        h h0;
        if(d0 instanceof h) {
            h0 = (h)d0;
            int v = h0.m;
            if((v & 0x80000000) == 0) {
                h0 = new h(this, d0);
            }
            else {
                h0.m = v ^ 0x80000000;
            }
        }
        else {
            h0 = new h(this, d0);
        }
        Object object0 = h0.l;
        r1.a a0 = r1.a.i;
        switch(h0.m) {
            case 0: {
                b.a.i0(object0);
                try {
                    h0.o = this;
                    h0.p = e0;
                    h0.m = 1;
                    if(this.i.U(e0, h0) == a0) {
                        return a0;
                    }
                }
                catch(Throwable throwable0) {
                    i0 = this;
                    goto label_29;
                }
                i0 = this;
                goto label_35;
            }
            case 1: {
                e0 = h0.p;
                i0 = (i)h0.o;
                try {
                    b.a.i0(object0);
                    goto label_35;
                }
                catch(Throwable throwable0) {
                }
            label_29:
                t t0 = new t(throwable0);
                h0.o = throwable0;
                h0.p = null;
                h0.m = 2;
                if(r.a(t0, i0.j, throwable0, h0) != a0) {
                    throw throwable0;
                }
                return a0;
            label_35:
                z1.i.b(h0.j);
                n n0 = new n(e0, h0.j);
                try {
                    h0.o = n0;
                    h0.p = null;
                    h0.m = 3;
                    if(i0.j.j(n0, null, h0) != a0) {
                        n1 = n0;
                        break;
                    }
                    return a0;
                }
                catch(Throwable throwable1) {
                    throwable2 = throwable1;
                    n1 = n0;
                    n1.o();
                    throw throwable2;
                }
                n1 = n0;
                break;
            }
            case 2: {
                throwable0 = (Throwable)h0.o;
                b.a.i0(object0);
                throw throwable0;
            }
            case 3: {
                n1 = (n)h0.o;
                try {
                    b.a.i0(object0);
                    break;
                }
                catch(Throwable throwable2) {
                }
                n1.o();
                throw throwable2;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        n1.o();
        return m.a;
    }
}

