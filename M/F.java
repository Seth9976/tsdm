package M;

import b.a;
import m1.m;
import q1.d;
import y1.b;

public final class f extends s1.f implements b {
    public int m;

    @Override  // y1.b
    public final Object l(Object object0) {
        new f(1, ((d)object0)).n(m.a);  // 初始化器: Ls1/f;-><init>(ILq1/d;)V
        return m.a;
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        switch(this.m) {
            case 0: {
                a.i0(object0);
                this.m = 1;
                throw null;
            }
            case 1: {
                a.i0(object0);
                return m.a;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

