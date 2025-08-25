package d2;

import C2.x;
import E2.i;
import N1.N;
import N1.e;
import java.util.Map;
import s2.d;

public final class c implements O1.c {
    public static final c a;

    static {
        c.a = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // O1.c
    public final l2.c a() {
        e e0 = d.d(this);
        if(e0 != null) {
            if(i.f(e0)) {
                e0 = null;
            }
            return e0 == null ? null : d.c(e0);
        }
        return null;
    }

    @Override  // O1.c
    public final Map b() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override  // O1.c
    public final x d() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override  // O1.c
    public final N n() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override
    public final String toString() {
        return "[EnhancedType]";
    }
}

