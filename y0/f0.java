package y0;

import D0.a;
import D0.b;
import v0.i;
import v0.s;

public class f0 extends s {
    @Override  // v0.s
    public final Object b(a a0) {
        if(a0.y() == 9) {
            a0.u();
            return null;
        }
        try {
            return a0.q();
        }
        catch(NumberFormatException numberFormatException0) {
            throw new i(numberFormatException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V
        }
    }

    @Override  // v0.s
    public final void c(b b0, Object object0) {
        if(((Number)object0) == null) {
            b0.j();
            return;
        }
        b0.p(((long)((Number)object0).intValue()));
    }
}

