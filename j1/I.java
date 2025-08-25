package j1;

import M.h;
import O2.v;
import android.content.Context;
import java.util.List;
import m1.m;
import q1.d;
import r1.a;
import s1.f;
import y1.c;

public final class i extends f implements c {
    public int m;
    public final I n;
    public final List o;

    public i(I i0, List list0, d d0) {
        this.n = i0;
        this.o = list0;
        super(2, d0);
    }

    @Override  // s1.b
    public final d c(Object object0, d d0) {
        return new i(this.n, this.o, d0);
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        return ((i)this.c(((v)object0), ((d)object1))).n(m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        a a0 = a.i;
        switch(this.m) {
            case 0: {
                b.a.i0(object0);
                Context context0 = this.n.i;
                if(context0 != null) {
                    h h0 = J.a(context0);
                    j1.h h1 = new j1.h(this.o, null);
                    this.m = 1;
                    Object object1 = ((B2.a)h0).l(new Q.f(h1, null), this);
                    return object1 == a0 ? a0 : object1;
                }
                z1.i.h("context");
                throw null;
            }
            case 1: {
                b.a.i0(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

