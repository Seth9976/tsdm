package b2;

import y1.b;
import z1.i;
import z1.k;

public final class e extends k implements b {
    public static final e j;

    static {
        e.j = new e(1);  // 初始化器: Lz1/k;-><init>(I)V
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        i.e(((String)object0), "it");
        return "(raw) " + ((String)object0);
    }
}

