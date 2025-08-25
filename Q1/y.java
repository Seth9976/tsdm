package Q1;

import B2.j;
import E1.s;
import N1.I;
import N1.l;
import O1.h;
import l2.c;
import l2.f;
import z1.i;
import z1.n;
import z1.t;

public final class y extends o implements I {
    public final C k;
    public final c l;
    public final j m;
    public final j n;
    public final v2.j o;
    public static final s[] p;

    static {
        n n0 = new n(t.a.b(y.class), "fragments", "getFragments()Ljava/util/List;");
        n n1 = new n(t.a.b(y.class), "empty", "getEmpty()Z");
        y.p = new s[]{t.a.f(n0), t.a.f(n1)};
    }

    public y(C c0, c c1, B2.n n0) {
        i.e(c0, "module");
        i.e(c1, "fqName");
        i.e(n0, "storageManager");
        f f0 = c1.g();
        super(h.a, f0);
        this.k = c0;
        this.l = c1;
        this.m = new j(n0, new x(this, 1));  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
        this.n = new j(n0, new x(this, 0));  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
        this.o = new v2.j(n0, new x(this, 2));
    }

    // 去混淆评级： 低(25)
    @Override
    public final boolean equals(Object object0) {
        I i0 = object0 instanceof I ? ((I)object0) : null;
        return i0 == null ? false : i.a(this.l, ((y)i0).l) && i.a(this.k, ((y)i0).k);
    }

    @Override
    public final int hashCode() {
        return this.l.hashCode() + this.k.hashCode() * 0x1F;
    }

    @Override  // N1.j
    public final N1.j l() {
        c c0 = this.l;
        if(c0.d()) {
            return null;
        }
        c c1 = c0.e();
        i.d(c1, "fqName.parent()");
        return this.k.O(c1);
    }

    @Override  // N1.j
    public final Object x0(l l0, Object object0) {
        return l0.F(this, object0);
    }
}

