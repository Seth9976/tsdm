package R2;

import E1.C;
import M.q;
import N1.y;
import Q2.d;
import Q2.n;
import java.util.concurrent.CancellationException;
import m1.m;
import r1.a;
import s1.b;
import z1.s;

public abstract class r {
    public static final y a;
    public static final y b;

    static {
        r.a = new y("NONE", 2);
        r.b = new y("PENDING", 2);
    }

    public static final Object a(t t0, q q0, Throwable throwable0, b b0) {
        g g0;
        if(b0 instanceof g) {
            g0 = (g)b0;
            int v = g0.n;
            if((v & 0x80000000) == 0) {
                g0 = new g(b0);  // 初始化器: Ls1/b;-><init>(Lq1/d;)V
            }
            else {
                g0.n = v ^ 0x80000000;
            }
        }
        else {
            g0 = new g(b0);  // 初始化器: Ls1/b;-><init>(Lq1/d;)V
        }
        Object object0 = g0.m;
        a a0 = a.i;
        switch(g0.n) {
            case 0: {
                b.a.i0(object0);
                try {
                    g0.l = throwable0;
                    g0.n = 1;
                    return q0.j(t0, throwable0, g0) == a0 ? a0 : m.a;
                label_19:
                    throwable0 = g0.l;
                    b.a.i0(object0);
                    return m.a;
                }
                catch(Throwable throwable1) {
                    goto label_23;
                }
            }
            case 1: {
                goto label_19;
            label_23:
                if(throwable0 != null && throwable0 != throwable1) {
                    C.g(throwable1, throwable0);
                }
                throw throwable1;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final Object b(e e0, n n0, boolean z, b b0) {
        Q2.a a1;
        CancellationException cancellationException0;
        a a0;
        Object object0;
        f f0;
        if(b0 instanceof f) {
            f0 = (f)b0;
            int v = f0.q;
            if((v & 0x80000000) == 0) {
                f0 = new f(b0);  // 初始化器: Ls1/b;-><init>(Lq1/d;)V
            }
            else {
                f0.q = v ^ 0x80000000;
            }
        }
        else {
            f0 = new f(b0);  // 初始化器: Ls1/b;-><init>(Lq1/d;)V
        }
        try {
            object0 = f0.p;
            a0 = a.i;
            cancellationException0 = null;
            switch(f0.q) {
                case 0: {
                    goto label_14;
                }
                case 1: {
                    goto label_20;
                }
                case 2: {
                    goto label_26;
                }
            }
        }
        catch(Throwable throwable0) {
            goto label_58;
        }
        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
    label_14:
        b.a.i0(object0);
        if(!(e0 instanceof t)) {
            try {
                n0.l.getClass();
                a1 = new Q2.a(n0.l);
                goto label_33;
            }
            catch(Throwable throwable0) {
                goto label_58;
            }
        }
        throw ((t)e0).i;
        try {
        label_20:
            z = f0.o;
            Q2.a a2 = f0.n;
            n0 = f0.m;
            e e1 = f0.l;
            b.a.i0(object0);
            goto label_42;
        label_26:
            z = f0.o;
            a2 = f0.n;
            n0 = f0.m;
            e1 = f0.l;
            b.a.i0(object0);
            while(true) {
                a1 = a2;
                e0 = e1;
            label_33:
                f0.l = e0;
                f0.m = n0;
                f0.n = a1;
                f0.o = z;
                f0.q = 1;
                object0 = a1.b(f0);
                if(object0 != a0) {
                    e1 = e0;
                    a2 = a1;
                label_42:
                    if(!((Boolean)object0).booleanValue()) {
                        break;
                    }
                    Object object1 = a2.i;
                    y y0 = d.p;
                    if(object1 == y0) {
                        throw new IllegalStateException("`hasNext()` has not been invoked");
                    }
                    a2.i = y0;
                    if(object1 == d.l) {
                        throw a2.k.n();
                    }
                    f0.l = e1;
                    f0.m = n0;
                    f0.n = a2;
                    f0.o = z;
                    f0.q = 2;
                    if(e1.a(object1, f0) != a0) {
                        continue;
                    }
                }
                return a0;
            }
        }
        catch(Throwable throwable0) {
        label_58:
            if(z) {
                if(throwable0 instanceof CancellationException) {
                    cancellationException0 = (CancellationException)throwable0;
                }
                if(cancellationException0 == null) {
                    cancellationException0 = new CancellationException("Channel was consumed, consumer had failed");
                    cancellationException0.initCause(throwable0);
                }
                n0.a(cancellationException0);
            }
            throw throwable0;
        }
        if(z) {
            n0.a(null);
        }
        return m.a;
    }

    public static final Object c(R2.d d0, b b0) {
        M.y y1;
        S2.a a2;
        s s1;
        o o0;
        if(b0 instanceof o) {
            o0 = (o)b0;
            int v = o0.o;
            if((v & 0x80000000) == 0) {
                o0 = new o(b0);  // 初始化器: Ls1/b;-><init>(Lq1/d;)V
            }
            else {
                o0.o = v ^ 0x80000000;
            }
        }
        else {
            o0 = new o(b0);  // 初始化器: Ls1/b;-><init>(Lq1/d;)V
        }
        Object object0 = o0.n;
        a a0 = a.i;
        switch(o0.o) {
            case 0: {
                b.a.i0(object0);
                s s0 = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
                M.y y0 = new M.y(s0, 1);
                try {
                    o0.l = s0;
                    o0.m = y0;
                    o0.o = 1;
                    if(d0.U(y0, o0) == a0) {
                        return a0;
                    }
                }
                catch(S2.a a1) {
                    s1 = s0;
                    a2 = a1;
                    y1 = y0;
                    goto label_33;
                }
                return s0.i;
            }
            case 1: {
                try {
                    y1 = o0.m;
                    s1 = o0.l;
                    b.a.i0(object0);
                    return s1.i;
                }
                catch(S2.a a2) {
                }
            label_33:
                if(a2.i != y1) {
                    throw a2;
                }
                return s1.i;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

