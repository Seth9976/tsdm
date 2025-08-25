package H1;

import E1.e;
import g2.G;
import y1.c;
import y2.s;
import z1.g;
import z1.i;
import z1.t;

public final class z extends g implements c {
    public static final z q;

    static {
        z.q = new z(2);  // 初始化器: Lz1/g;-><init>(I)V
    }

    @Override  // z1.b
    public final e c() {
        return t.a.b(s.class);
    }

    @Override  // z1.b
    public final String f() {
        return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
    }

    @Override  // z1.b, E1.b
    public final String getName() {
        return "loadProperty";
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        i.e(((s)object0), "p0");
        i.e(((G)object1), "p1");
        return ((s)object0).f(((G)object1));
    }
}

