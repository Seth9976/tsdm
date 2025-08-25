package a2;

import B2.j;
import E1.C;
import E1.s;
import K0.c;
import N1.N;
import O1.g;
import O1.h;
import O1.i;
import Q1.E;
import T1.y;
import Z1.a;
import b1.e;
import z1.n;
import z1.t;

public final class p extends E {
    public final y o;
    public final c p;
    public final j q;
    public final d r;
    public final B2.d s;
    public final i t;
    public static final s[] u;

    static {
        n n0 = new n(t.a.b(p.class), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;");
        n n1 = new n(t.a.b(p.class), "partToFacade", "getPartToFacade()Ljava/util/HashMap;");
        p.u = new s[]{t.a.f(n0), t.a.f(n1)};
    }

    public p(c c0, y y0) {
        z1.i.e(c0, "outerContext");
        super(((a)c0.i).o, y0.a);
        this.o = y0;
        c c1 = C.n(c0, this, null, 6);
        this.p = c1;
        z1.i.e(((a)c0.i).d.c().c, "<this>");
        B2.n n0 = ((a)c1.i).a;
        o o0 = new o(this, 0);
        n0.getClass();
        this.q = new j(n0, o0);  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
        this.r = new d(c1, y0, this);
        o o1 = new o(this, 2);
        n0.getClass();
        this.s = new B2.d(n0, o1);  // 初始化器: LB2/j;-><init>(LB2/n;Ly1/a;)V
        g g0 = ((a)c1.i).v.b ? h.a : android.support.v4.media.session.a.Q(c1, y0);
        this.t = g0;
        n0.a(new o(this, 1));
    }

    @Override  // Q1.E
    public final N n() {
        return new e(this);
    }

    @Override  // O1.b, O1.a
    public final i s() {
        return this.t;
    }

    @Override  // N1.E
    public final v2.n s0() {
        return this.r;
    }

    @Override  // Q1.E
    public final String toString() {
        return "Lazy Java package fragment: " + this.m + " of module " + ((a)this.p.i).o;
    }
}

