package I1;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import n1.u;
import z1.i;

public final class z implements e {
    public static final z a;

    static {
        z.a = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // I1.e
    public final Type o() {
        Type type0 = Void.TYPE;
        i.d(type0, "TYPE");
        return type0;
    }

    @Override  // I1.e
    public final List p() {
        return u.i;
    }

    @Override  // I1.e
    public final Member q() {
        return null;
    }

    @Override  // I1.e
    public final Object r(Object[] arr_object) {
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }
}

