package y0;

import C2.X;
import D0.a;
import D0.b;
import P.i;
import v0.q;
import v0.s;

public final class t extends s {
    public final q a;
    public static final y0.s b;

    static {
        t.b = new y0.s(new t(q.j), 0);
    }

    public t(q q0) {
        this.a = q0;
    }

    @Override  // v0.s
    public final Object b(a a0) {
        int v = a0.y();
        switch(i.b(v)) {
            case 5: 
            case 6: {
                return this.a.a(a0);
            }
            case 8: {
                a0.u();
                return null;
            }
            default: {
                throw new v0.i("Expecting number, got: " + X.n(v) + "; at path " + a0.i());  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
        }
    }

    @Override  // v0.s
    public final void c(b b0, Object object0) {
        b0.r(((Number)object0));
    }
}

