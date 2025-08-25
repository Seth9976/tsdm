package e2;

import y1.b;
import z1.i;
import z1.k;

public final class q extends k implements b {
    public static final q j;

    static {
        q.j = new q(1);  // 初始化器: Lz1/k;-><init>(I)V
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        i.e(((String)object0), "it");
        return ((String)object0).length() <= 1 ? ((String)object0) : "L" + ((String)object0) + ';';
    }
}

