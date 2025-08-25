package R2;

import Q.b;
import Q.d;
import S2.t;
import T2.a;
import j1.I;
import j1.J;
import m1.m;
import q1.i;
import z1.p;

public final class l implements e {
    public final int i;
    public final Object j;
    public final Object k;
    public final Object l;

    public l(e e0, d d0, I i0) {
        this.i = 2;
        super();
        this.k = e0;
        this.j = d0;
        this.l = i0;
    }

    public l(e e0, i i0) {
        this.i = 1;
        super();
        this.j = i0;
        this.k = a.k(i0);
        this.l = new t(e0, null);
    }

    public l(p p0, e e0, M.p p1) {
        this.i = 0;
        super();
        this.j = p0;
        this.k = e0;
        this.l = p1;
    }

    @Override  // R2.e
    public final Object a(Object object0, q1.d d0) {
        j1.p p0;
        l l0;
        k k0;
        switch(this.i) {
            case 0: {
                if(d0 instanceof k) {
                    k0 = (k)d0;
                    int v1 = k0.p;
                    if((v1 & 0x80000000) == 0) {
                        k0 = new k(this, d0);
                    }
                    else {
                        k0.p = v1 ^ 0x80000000;
                    }
                }
                else {
                    k0 = new k(this, d0);
                }
                Object object2 = k0.n;
                r1.a a1 = r1.a.i;
                m m0 = m.a;
                switch(k0.p) {
                    case 0: {
                        b.a.i0(object2);
                        if(((p)this.j).i) {
                            k0.p = 1;
                            if(((e)this.k).a(object0, k0) == a1) {
                                return a1;
                            }
                        }
                        else {
                            k0.l = this;
                            k0.m = object0;
                            k0.p = 2;
                            object2 = ((M.p)this.l).k(object0, k0);
                            if(object2 == a1) {
                                return a1;
                            }
                            l0 = this;
                            goto label_53;
                        }
                        break;
                    }
                    case 2: {
                        object0 = k0.m;
                        l0 = k0.l;
                        b.a.i0(object2);
                    label_53:
                        if(!((Boolean)object2).booleanValue()) {
                            ((p)l0.j).i = true;
                            k0.l = null;
                            k0.m = null;
                            k0.p = 3;
                            if(((e)l0.k).a(object0, k0) == a1) {
                                return a1;
                            }
                        }
                        break;
                    }
                    case 1: 
                    case 3: {
                        b.a.i0(object2);
                        return m0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return m0;
            }
            case 1: {
                m m1 = S2.l.b(((i)this.j), object0, this.k, ((t)this.l), d0);
                return m1 == r1.a.i ? m1 : m.a;
            }
            default: {
                if(d0 instanceof j1.p) {
                    p0 = (j1.p)d0;
                    int v = p0.m;
                    if((v & 0x80000000) == 0) {
                        p0 = new j1.p(this, d0);
                    }
                    else {
                        p0.m = v ^ 0x80000000;
                    }
                }
                else {
                    p0 = new j1.p(this, d0);
                }
                Object object1 = p0.l;
                r1.a a0 = r1.a.i;
                switch(p0.m) {
                    case 0: {
                        b.a.i0(object1);
                        Double double0 = (Double)J.c(((b)object0).c(((d)this.j)), ((I)this.l).k);
                        p0.m = 1;
                        return ((e)this.k).a(double0, p0) != a0 ? m.a : a0;
                    }
                    case 1: {
                        b.a.i0(object1);
                        return m.a;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }
    }
}

