package W1;

import B2.k;
import E1.e;
import l2.c;
import y1.b;
import z1.g;
import z1.i;
import z1.t;

public final class s extends g implements b {
    public static final s q;

    static {
        s.q = new s(1);  // 初始化器: Lz1/g;-><init>(I)V
    }

    @Override  // z1.b
    public final e c() {
        return t.a.c(q.class, "compiler.common.jvm");
    }

    @Override  // z1.b
    public final String f() {
        return "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;";
    }

    @Override  // z1.b, E1.b
    public final String getName() {
        return "getDefaultReportLevelForAnnotation";
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        i.e(((c)object0), "p0");
        A.e.getClass();
        m1.c c0 = new m1.c(1, 7, 20);
        i.e(z.b, "configuredReportLevels");
        B b0 = (B)((k)z.b.k).l(((c)object0));
        if(b0 != null) {
            return b0;
        }
        q.c.getClass();
        r r0 = (r)((k)q.c.k).l(((c)object0));
        if(r0 == null) {
            return B.i;
        }
        return r0.b == null || r0.b.l - c0.l > 0 ? r0.a : r0.c;
    }
}

