package T1;

import E1.e;
import java.lang.reflect.Method;
import y1.b;
import z1.g;
import z1.i;
import z1.t;

public final class n extends g implements b {
    public static final n q;

    static {
        n.q = new n(1);  // 初始化器: Lz1/g;-><init>(I)V
    }

    @Override  // z1.b
    public final e c() {
        return t.a.b(x.class);
    }

    @Override  // z1.b
    public final String f() {
        return "<init>(Ljava/lang/reflect/Method;)V";
    }

    @Override  // z1.b, E1.b
    public final String getName() {
        return "<init>";
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        i.e(((Method)object0), "p0");
        return new x(((Method)object0));
    }
}

