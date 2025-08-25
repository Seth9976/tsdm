package T1;

import E1.e;
import java.lang.reflect.Member;
import y1.b;
import z1.g;
import z1.i;
import z1.t;

public final class j extends g implements b {
    public static final j q;

    static {
        j.q = new j(1);  // 初始化器: Lz1/g;-><init>(I)V
    }

    @Override  // z1.b
    public final e c() {
        return t.a.b(Member.class);
    }

    @Override  // z1.b
    public final String f() {
        return "isSynthetic()Z";
    }

    @Override  // z1.b, E1.b
    public final String getName() {
        return "isSynthetic";
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        i.e(((Member)object0), "p0");
        return Boolean.valueOf(((Member)object0).isSynthetic());
    }
}

