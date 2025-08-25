package j1;

import I1.u;
import M.h;
import O2.v;
import R2.r;
import android.content.Context;
import m1.m;
import q1.d;
import r1.a;
import s1.f;
import y1.c;
import z1.i;
import z1.s;

public final class q extends f implements c {
    public s m;
    public int n;
    public final String o;
    public final I p;
    public final s q;

    public q(String s, I i0, s s1, d d0) {
        this.o = s;
        this.p = i0;
        this.q = s1;
        super(2, d0);
    }

    @Override  // s1.b
    public final d c(Object object0, d d0) {
        return new q(this.o, this.p, this.q, d0);
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        return ((q)this.c(((v)object0), ((d)object1))).n(m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        s s1;
        a a0 = a.i;
        switch(this.n) {
            case 0: {
                b.a.i0(object0);
                Q.d d0 = new Q.d(this.o);
                I i0 = this.p;
                Context context0 = i0.i;
                if(context0 != null) {
                    u u0 = new u(((h)((B2.a)J.a(context0)).j).P(), d0, i0, 15);
                    s s0 = this.q;
                    this.m = s0;
                    this.n = 1;
                    Object object1 = r.c(u0, this);
                    if(object1 == a0) {
                        return a0;
                    }
                    s1 = s0;
                    object0 = object1;
                    break;
                }
                i.h("context");
                throw null;
            }
            case 1: {
                s1 = this.m;
                b.a.i0(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        s1.i = object0;
        return m.a;
    }
}

