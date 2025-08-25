package y0;

import C2.X;
import D0.a;
import D0.b;
import v0.i;
import v0.s;

public class e0 extends s {
    @Override  // v0.s
    public final Object b(a a0) {
        int v;
        if(a0.y() == 9) {
            a0.u();
            return null;
        }
        try {
            v = a0.q();
        }
        catch(NumberFormatException numberFormatException0) {
            throw new i(numberFormatException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V
        }
        if(v <= 0xFFFF && v >= 0xFFFF8000) {
            return (short)v;
        }
        StringBuilder stringBuilder0 = X.j("Lossy conversion from ", v, " to short; at path ");
        stringBuilder0.append(a0.k());
        throw new i(stringBuilder0.toString());  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
    }

    @Override  // v0.s
    public final void c(b b0, Object object0) {
        if(((Number)object0) == null) {
            b0.j();
            return;
        }
        b0.p(((long)((Number)object0).shortValue()));
    }
}

