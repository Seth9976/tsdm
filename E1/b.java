package E1;

import y1.b;
import z1.h;
import z1.i;

public final class B extends h implements b {
    public static final B q;

    static {
        B.q = new B(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);  // 初始化器: Lz1/h;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        i.e(((Class)object0), "p0");
        return ((Class)object0).getComponentType();
    }
}

