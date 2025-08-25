package a2;

import L2.b;
import M2.l;
import M2.q;
import N1.e;
import java.util.Collection;
import z1.i;

public final class z implements b {
    public static final z i;

    static {
        z.i = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // L2.b
    public final Iterable v(Object object0) {
        Collection collection0 = ((e)object0).H().j();
        i.d(collection0, "it.typeConstructor.supertypes");
        return new q(l.s0(n1.l.z(collection0), j.o), 0);
    }
}

