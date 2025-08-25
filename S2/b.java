package s2;

import E1.e;
import Q1.U;
import z1.g;
import z1.i;
import z1.t;

public final class b extends g implements y1.b {
    public static final b q;

    static {
        b.q = new b(1);  // 初始化器: Lz1/g;-><init>(I)V
    }

    @Override  // z1.b
    public final e c() {
        return t.a.b(U.class);
    }

    @Override  // z1.b
    public final String f() {
        return "declaresDefaultValue()Z";
    }

    @Override  // z1.b, E1.b
    public final String getName() {
        return "declaresDefaultValue";
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        i.e(((U)object0), "p0");
        return Boolean.valueOf(((U)object0).T0());
    }
}

