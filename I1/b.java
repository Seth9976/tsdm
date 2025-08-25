package i1;

import c1.u;
import c1.v;
import java.nio.ByteBuffer;

public final class b extends v {
    public static final b d;

    static {
        b.d = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // c1.v
    public final Object f(byte b, ByteBuffer byteBuffer0) {
        if(b != 0xFFFFFF81) {
            return super.f(b, byteBuffer0);
        }
        Object object0 = this.e(byteBuffer0);
        return object0 == null ? null : c.values()[((Long)object0).intValue()];
    }

    @Override  // c1.v
    public final void k(u u0, Object object0) {
        if(object0 instanceof c) {
            u0.write(0x81);
            this.k(u0, (object0 == null ? null : ((c)object0).i));
            return;
        }
        super.k(u0, object0);
    }
}

