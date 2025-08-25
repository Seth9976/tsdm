package j1;

import M.o;
import Q.b;
import Q.d;
import R2.e;
import R2.n;
import r1.a;

public final class m implements e {
    public final int i;
    public final e j;
    public final Object k;

    public m(o o0, e e0) {
        this.i = 4;
        super();
        this.k = o0;
        this.j = e0;
    }

    public m(e e0, d d0, int v) {
        this.i = v;
        this.j = e0;
        this.k = d0;
        super();
    }

    @Override  // R2.e
    public final Object a(Object object0, q1.d d0) {
        m m0;
        Object object4;
        Object object3;
        n n0;
        x x0;
        v v3;
        r r0;
        l l0;
        switch(this.i) {
            case 0: {
                if(d0 instanceof l) {
                    l0 = (l)d0;
                    int v1 = l0.m;
                    if((v1 & 0x80000000) == 0) {
                        l0 = new l(this, d0);
                    }
                    else {
                        l0.m = v1 ^ 0x80000000;
                    }
                }
                else {
                    l0 = new l(this, d0);
                }
                Object object6 = l0.l;
                a a1 = a.i;
                switch(l0.m) {
                    case 0: {
                        b.a.i0(object6);
                        Object object7 = ((b)object0).c(((d)this.k));
                        l0.m = 1;
                        return this.j.a(object7, l0) != a1 ? m1.m.a : a1;
                    }
                    case 1: {
                        b.a.i0(object6);
                        return m1.m.a;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
            case 1: {
                if(d0 instanceof r) {
                    r0 = (r)d0;
                    int v2 = r0.m;
                    if((v2 & 0x80000000) == 0) {
                        r0 = new r(this, d0);
                    }
                    else {
                        r0.m = v2 ^ 0x80000000;
                    }
                }
                else {
                    r0 = new r(this, d0);
                }
                Object object8 = r0.l;
                a a2 = a.i;
                switch(r0.m) {
                    case 0: {
                        b.a.i0(object8);
                        Object object9 = ((b)object0).c(((d)this.k));
                        r0.m = 1;
                        return this.j.a(object9, r0) != a2 ? m1.m.a : a2;
                    }
                    case 1: {
                        b.a.i0(object8);
                        return m1.m.a;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
            case 2: {
                if(d0 instanceof v) {
                    v3 = (v)d0;
                    int v4 = v3.m;
                    if((v4 & 0x80000000) == 0) {
                        v3 = new v(this, d0);
                    }
                    else {
                        v3.m = v4 ^ 0x80000000;
                    }
                }
                else {
                    v3 = new v(this, d0);
                }
                Object object10 = v3.l;
                a a3 = a.i;
                switch(v3.m) {
                    case 0: {
                        b.a.i0(object10);
                        Object object11 = ((b)object0).c(((d)this.k));
                        v3.m = 1;
                        return this.j.a(object11, v3) != a3 ? m1.m.a : a3;
                    }
                    case 1: {
                        b.a.i0(object10);
                        return m1.m.a;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
            case 3: {
                if(d0 instanceof x) {
                    x0 = (x)d0;
                    int v5 = x0.m;
                    if((v5 & 0x80000000) == 0) {
                        x0 = new x(this, d0);
                    }
                    else {
                        x0.m = v5 ^ 0x80000000;
                    }
                }
                else {
                    x0 = new x(this, d0);
                }
                Object object12 = x0.l;
                a a4 = a.i;
                switch(x0.m) {
                    case 0: {
                        b.a.i0(object12);
                        Object object13 = ((b)object0).c(((d)this.k));
                        x0.m = 1;
                        return this.j.a(object13, x0) != a4 ? m1.m.a : a4;
                    }
                    case 1: {
                        b.a.i0(object12);
                        return m1.m.a;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
            default: {
                if(d0 instanceof n) {
                    n0 = (n)d0;
                    int v = n0.n;
                    if((v & 0x80000000) == 0) {
                        n0 = new n(this, d0);
                    }
                    else {
                        n0.n = v ^ 0x80000000;
                    }
                }
                else {
                    n0 = new n(this, d0);
                }
                Object object1 = n0.m;
                a a0 = a.i;
                boolean z = true;
                switch(n0.n) {
                    case 0: {
                        b.a.i0(object1);
                        n0.l = this;
                        n0.p = object0;
                        n0.n = 1;
                        Object object2 = ((o)this.k).k(object0, n0);
                        if(object2 != a0) {
                            object3 = object2;
                            object4 = object0;
                            m0 = this;
                            goto label_32;
                        }
                        return a0;
                    }
                    case 1: {
                        Object object5 = n0.p;
                        m m1 = n0.l;
                        b.a.i0(object1);
                        object4 = object5;
                        m0 = m1;
                        object3 = object1;
                    label_32:
                        if(((Boolean)object3).booleanValue()) {
                            n0.l = m0;
                            n0.p = null;
                            n0.n = 2;
                            if(m0.j.a(object4, n0) == a0) {
                                return a0;
                            }
                        }
                        else {
                            z = false;
                        }
                        break;
                    }
                    case 2: {
                        m0 = n0.l;
                        b.a.i0(object1);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(!z) {
                    throw new S2.a(m0);
                }
                return m1.m.a;
            }
        }
    }
}

