package y0;

import D0.a;
import D0.b;
import java.util.concurrent.atomic.AtomicInteger;
import v0.i;
import v0.s;

public class g0 extends s {
    @Override  // v0.s
    public final Object b(a a0) {
        try {
            return new AtomicInteger(a0.q());
        }
        catch(NumberFormatException numberFormatException0) {
            throw new i(numberFormatException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V
        }
    }

    @Override  // v0.s
    public final void c(b b0, Object object0) {
        b0.p(((long)((AtomicInteger)object0).get()));
    }
}

