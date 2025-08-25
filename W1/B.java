package W1;

import d2.i;
import d2.j;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import l2.c;
import m1.f;
import n1.m;
import n1.n;

public abstract class b {
    public static final c a;
    public static final c b;
    public static final c c;
    public static final c d;
    public static final Object e;
    public static final LinkedHashMap f;
    public static final Set g;

    static {
        b.a = new c("javax.annotation.meta.TypeQualifierNickname");
        b.b = new c("javax.annotation.meta.TypeQualifier");
        b.c = new c("javax.annotation.meta.TypeQualifierDefault");
        b.d = new c("kotlin.annotations.jvm.UnderMigration");
        List list0 = n.q(new a[]{a.l, a.j, a.k, a.n, a.m});
        W1.n n0 = new W1.n(new j(i.k), list0, false);
        f f0 = new f(y.c, n0);
        W1.n n1 = new W1.n(new j(i.k), list0, false);
        Map map0 = n1.y.p(new f[]{f0, new f(y.f, n1)});
        b.e = map0;
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(n1.y.p(new f[]{new f(new c("javax.annotation.ParametersAreNullableByDefault"), new W1.n(new j(i.j), m.j(a.k))), new f(new c("javax.annotation.ParametersAreNonnullByDefault"), new W1.n(new j(i.k), m.j(a.k)))}));
        linkedHashMap0.putAll(map0);
        b.f = linkedHashMap0;
        b.g = n1.i.O(new c[]{y.h, y.i});
    }
}

