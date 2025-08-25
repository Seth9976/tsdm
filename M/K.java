package M;

import W2.a;
import W2.d;
import s1.b;
import y1.c;
import z1.i;
import z1.p;
import z1.s;

public final class k {
    public final a a;
    public final p b;
    public final s c;
    public final N d;

    public k(a a0, p p0, s s0, N n0) {
        this.a = a0;
        this.b = p0;
        this.c = s0;
        this.d = n0;
    }

    public final Object a(g g0, b b0) {
        Object object3;
        N n2;
        a a4;
        a a3;
        Object object1;
        s s1;
        p p1;
        a a1;
        N n0;
        j j0;
        if(b0 instanceof j) {
            j0 = (j)b0;
            int v = j0.s;
            if((v & 0x80000000) == 0) {
                j0 = new j(this, b0);
            }
            else {
                j0.s = v ^ 0x80000000;
            }
        }
        else {
            j0 = new j(this, b0);
        }
        Object object0 = j0.q;
        r1.a a0 = r1.a.i;
        switch(j0.s) {
            case 0: {
                b.a.i0(object0);
                j0.l = g0;
                j0.m = this.a;
                p p0 = this.b;
                j0.n = p0;
                s s0 = this.c;
                j0.o = s0;
                n0 = this.d;
                j0.p = n0;
                j0.s = 1;
                a1 = (d)this.a;
                if(((d)a1).c(j0) != a0) {
                    p1 = p0;
                    s1 = s0;
                    goto label_37;
                }
                return a0;
            }
            case 1: {
                N n1 = j0.p;
                s1 = j0.o;
                p1 = (p)j0.n;
                a a2 = (a)j0.m;
                c c0 = (c)j0.l;
                b.a.i0(object0);
                n0 = n1;
                g0 = c0;
                a1 = a2;
                try {
                label_37:
                    if(p1.i) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    j0.l = a1;
                    j0.m = s1;
                    j0.n = n0;
                    j0.o = null;
                    j0.p = null;
                    j0.s = 2;
                    object1 = g0.k(s1.i, j0);
                }
                catch(Throwable throwable0) {
                    a3 = a1;
                    break;
                }
                if(object1 != a0) {
                    a4 = a1;
                    object0 = object1;
                    n2 = n0;
                    goto label_60;
                }
                return a0;
            }
            case 2: {
                n2 = (N)j0.n;
                s1 = (s)j0.m;
                a4 = (a)j0.l;
                try {
                    b.a.i0(object0);
                label_60:
                    if(i.a(object0, s1.i)) {
                        a3 = a4;
                    }
                    else {
                        j0.l = a4;
                        j0.m = s1;
                        j0.n = object0;
                        j0.s = 3;
                        if(n2.i(object0, false, j0) == a0) {
                            return a0;
                        }
                        a3 = a4;
                        s1.i = object0;
                    }
                    object3 = s1.i;
                    goto label_87;
                }
                catch(Throwable throwable0) {
                    a3 = a4;
                    break;
                }
                return a0;
            }
            case 3: {
                Object object2 = j0.n;
                s s2 = (s)j0.m;
                a3 = (a)j0.l;
                try {
                    b.a.i0(object0);
                    s2.i = object2;
                    s1 = s2;
                    object3 = s1.i;
                    goto label_87;
                }
                catch(Throwable throwable0) {
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        ((d)a3).e(null);
        throw throwable0;
    label_87:
        ((d)a3).e(null);
        return object3;
    }
}

