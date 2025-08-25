package I2;

import C2.h;
import java.util.Iterator;

public final class k extends a {
    public static final k i;

    static {
        k.i = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // I2.a
    public final int d() {
        return 0;
    }

    @Override  // I2.a
    public final Object get(int v) {
        return null;
    }

    @Override  // I2.a
    public final Iterator iterator() {
        return new j();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // I2.a
    public final void k(int v, h h0) {
        Void void0 = (Void)h0;
        throw new IllegalStateException();
    }
}

