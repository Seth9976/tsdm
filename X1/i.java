package X1;

import A2.l;
import B2.j;
import E1.s;
import K0.c;
import T1.e;
import Z1.a;
import java.util.Map;
import z1.n;
import z1.t;

public final class i extends b {
    public final j f;
    public static final s[] g;

    static {
        n n0 = new n(t.a.b(i.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;");
        i.g = new s[]{t.a.f(n0)};
    }

    public i(e e0, c c0) {
        z1.i.e(e0, "annotation");
        z1.i.e(c0, "c");
        super(c0, e0, K1.n.w);
        l l0 = new l(this, 19);
        ((a)c0.i).a.getClass();
        this.f = new j(((a)c0.i).a, l0);  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
    }

    @Override  // X1.b
    public final Map b() {
        return (Map)b.a.J(this.f, i.g[0]);
    }
}

