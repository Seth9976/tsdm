package M;

import b.a;
import m1.m;
import q1.d;
import s1.f;
import y1.c;

public final class o extends f implements c {
    public Object m;

    @Override  // s1.b
    public final d c(Object object0, d d0) {
        d d1 = new o(2, d0);  // 初始化器: Ls1/f;-><init>(ILq1/d;)V
        d1.m = object0;
        return d1;
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        return ((o)this.c(((Y)object0), ((d)object1))).n(m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        a.i0(object0);
        return Boolean.valueOf(!(((Y)this.m) instanceof O));
    }
}

