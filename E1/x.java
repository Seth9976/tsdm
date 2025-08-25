package E1;

import java.lang.reflect.Type;
import y1.b;
import z1.h;
import z1.i;

public final class x extends h implements b {
    public static final x q;

    static {
        x.q = new x(1, C.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);  // 初始化器: Lz1/h;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        i.e(((Type)object0), "p0");
        return C.f(((Type)object0));
    }
}

