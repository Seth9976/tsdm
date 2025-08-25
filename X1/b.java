package X1;

import B2.j;
import C2.B;
import C2.x;
import E1.s;
import N1.N;
import O1.c;
import S1.g;
import T1.e;
import Y1.h;
import c2.a;
import java.util.Map;
import n1.l;
import n1.v;
import z1.i;
import z1.n;
import z1.t;

public class b implements c, h {
    public final l2.c a;
    public final N b;
    public final j c;
    public final a d;
    public static final s[] e;

    static {
        n n0 = new n(t.a.b(b.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;");
        b.e = new s[]{t.a.f(n0)};
    }

    public b(K0.c c0, e e0, l2.c c1) {
        i.e(c0, "c");
        i.e(c1, "fqName");
        super();
        this.a = c1;
        Z1.a a0 = (Z1.a)c0.i;
        g g0 = e0 == null ? N.c : a0.j.a(e0);
        this.b = g0;
        A2.j j0 = new A2.j(c0, this, 12);
        a0.a.getClass();
        this.c = new j(a0.a, j0);  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
        this.d = e0 == null ? null : ((a)l.F(e0.b()));
    }

    @Override  // O1.c
    public final l2.c a() {
        return this.a;
    }

    @Override  // O1.c
    public Map b() {
        return v.i;
    }

    @Override  // O1.c
    public final x d() {
        return (B)b.a.J(this.c, b.e[0]);
    }

    @Override  // O1.c
    public final N n() {
        return this.b;
    }
}

