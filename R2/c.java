package R2;

import Q2.n;
import Q2.o;
import S2.f;
import i0.i;
import m1.m;
import q1.d;
import r1.a;

public final class c extends f {
    public final i l;
    public final i m;

    public c(i i0, q1.i i1, int v, int v1) {
        super(i1, v, v1);
        this.l = i0;
        this.m = i0;
    }

    @Override  // S2.f
    public final Object a(o o0, d d0) {
        b b0;
        if(d0 instanceof b) {
            b0 = (b)d0;
            int v = b0.o;
            if((v & 0x80000000) == 0) {
                b0 = new b(this, ((s1.b)d0));
            }
            else {
                b0.o = v ^ 0x80000000;
            }
        }
        else {
            b0 = new b(this, ((s1.b)d0));
        }
        Object object0 = b0.m;
        a a0 = a.i;
        m m0 = m.a;
        switch(b0.o) {
            case 0: {
                b.a.i0(object0);
                b0.l = o0;
                b0.o = 1;
                m m1 = this.l.k(o0, b0);
                if(m1 != a0) {
                    m1 = m0;
                }
                if(m1 == a0) {
                    return a0;
                }
                break;
            }
            case 1: {
                o0 = b0.l;
                b.a.i0(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(!((n)o0).l.s()) {
            throw new IllegalStateException("\'awaitClose { yourCallbackOrListener.cancel() }\' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
        }
        return m0;
    }

    @Override  // S2.f
    public final f b(q1.i i0, int v, int v1) {
        return new c(this.m, i0, v, v1);
    }

    @Override  // S2.f
    public final String toString() {
        return "block[" + this.l + "] -> " + super.toString();
    }
}

