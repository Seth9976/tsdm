package T1;

import E1.e;
import java.lang.reflect.Field;
import y1.b;
import z1.g;
import z1.i;
import z1.t;

public final class m extends g implements b {
    public static final m q;

    static {
        m.q = new m(1);  // 初始化器: Lz1/g;-><init>(I)V
    }

    @Override  // z1.b
    public final e c() {
        return t.a.b(u.class);
    }

    @Override  // z1.b
    public final String f() {
        return "<init>(Ljava/lang/reflect/Field;)V";
    }

    @Override  // z1.b, E1.b
    public final String getName() {
        return "<init>";
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        i.e(((Field)object0), "p0");
        return new u(((Field)object0));
    }
}

