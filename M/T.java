package M;

import O2.w;
import R2.e;
import R2.i;
import R2.q;
import m1.m;
import q1.d;
import r1.a;
import s1.f;
import y1.c;

public final class t extends f implements c {
    public M.c m;
    public int n;
    public Object o;
    public final N p;

    public t(N n0, d d0) {
        this.p = n0;
        super(2, d0);
    }

    @Override  // s1.b
    public final d c(Object object0, d d0) {
        d d1 = new t(this.p, d0);
        d1.o = object0;
        return d1;
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        return ((t)this.c(((e)object0), ((d)object1))).n(m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        Y y0;
        e e1;
        a a0 = a.i;
        m m0 = m.a;
        N n0 = this.p;
        switch(this.n) {
            case 0: {
                b.a.i0(object0);
                e e0 = (e)this.o;
                this.o = e0;
                this.n = 1;
                Object object1 = w.n(n0.k.j(), new H(n0, null), this);
                if(object1 == a0) {
                    return a0;
                }
                e1 = e0;
                object0 = object1;
                goto label_19;
            }
            case 1: {
                e e2 = (e)this.o;
                b.a.i0(object0);
                e1 = e2;
            label_19:
                y0 = (Y)object0;
                if(y0 instanceof M.c) {
                    this.o = e1;
                    this.m = (M.c)y0;
                    this.n = 2;
                    if(e1.a(((M.c)y0).b, this) == a0) {
                        return a0;
                    }
                }
                else {
                    if(y0 instanceof Z) {
                        throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    }
                    if(y0 instanceof Q) {
                        throw ((Q)y0).b;
                    }
                    if(y0 instanceof O) {
                        return m0;
                    }
                    break;
                }
                break;
            }
            case 2: {
                y0 = this.m;
                e1 = (e)this.o;
                b.a.i0(object0);
                break;
            }
            case 3: {
                b.a.i0(object0);
                return m0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        q q0 = (q)n0.p.j;
        i i0 = new i(new B2.a(new L0.a(new L0.a(new L0.a(new n(n0, null), q0, 9), new o(2, null), 11), new p(y0, null), 10), 10), new M.q(n0, null));  // 初始化器: Ls1/f;-><init>(ILq1/d;)V
        this.o = null;
        this.m = null;
        this.n = 3;
        if(e1 instanceof R2.t) {
            throw ((R2.t)e1).i;
        }
        m m1 = i0.U(e1, this);
        if(m1 != a0) {
            m1 = m0;
        }
        return m1 == a0 ? a0 : m0;
    }
}

