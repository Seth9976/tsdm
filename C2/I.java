package C2;

import E1.c;
import E1.s;
import I2.p;
import z1.n;
import z1.t;

public abstract class i {
    public static final s[] a;
    public static final p b;

    static {
        n n0 = new n(t.a.c(i.class, "descriptors"), "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;");
        i.a = new s[]{t.a.f(n0)};
        c c0 = t.a.b(h.class);
        I.j.getClass();
        int v = I.j.u(c0);
        p p0 = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
        p0.a = v;
        i.b = p0;
    }

    public static final O1.i a(I i0) {
        z1.i.e(i0, "<this>");
        s s0 = i.a[0];
        i.b.getClass();
        z1.i.e(s0, "property");
        h h0 = (h)i0.i.get(i.b.a);
        if(h0 != null) {
            O1.i i1 = h0.a;
            if(i1 != null) {
                return i1;
            }
        }
        return O1.h.a;
    }
}

