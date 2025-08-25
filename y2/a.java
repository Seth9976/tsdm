package y2;

import E1.e;
import y1.b;
import z1.g;
import z1.i;
import z1.t;

public final class A extends g implements b {
    public static final A q;

    static {
        A.q = new A(1);  // 初始化器: Lz1/g;-><init>(I)V
    }

    @Override  // z1.b
    public final e c() {
        return t.a.b(l2.b.class);
    }

    @Override  // z1.b
    public final String f() {
        return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
    }

    @Override  // z1.b, E1.b
    public final String getName() {
        return "getOuterClassId";
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        i.e(((l2.b)object0), "p0");
        return ((l2.b)object0).f();
    }
}

