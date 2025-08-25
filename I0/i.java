package i0;

import A2.j;
import O2.v;
import Q2.o;
import android.app.Activity;
import m1.m;
import q1.d;
import r1.a;
import s1.f;
import y1.c;

public final class i extends f implements c {
    public int m;
    public v n;
    public final b o;
    public final Activity p;

    public i(b b0, Activity activity0, d d0) {
        this.o = b0;
        this.p = activity0;
        super(2, d0);
    }

    @Override  // s1.b
    public final d c(Object object0, d d0) {
        d d1 = new i(this.o, this.p, d0);
        d1.n = (v)object0;
        return d1;
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        return ((i)this.c(((o)object0), ((d)object1))).n(m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        a a0 = a.i;
        switch(this.m) {
            case 0: {
                b.a.i0(object0);
                o o0 = (o)this.n;
                S0.m m0 = new S0.m(o0, 1);
                X.c c0 = new X.c();  // 初始化器: Ljava/lang/Object;-><init>()V
                ((j0.a)this.o.j).b(this.p, c0, m0);
                j j0 = new j(this.o, m0, 17);
                this.m = 1;
                return Q2.i.b(o0, j0, this) == a0 ? a0 : m.a;
            }
            case 1: {
                b.a.i0(object0);
                return m.a;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

