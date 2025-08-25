package v2;

import B2.j;
import E1.s;
import N1.L;
import N1.g;
import Q1.N;
import b.a;
import java.util.Collection;
import java.util.List;
import n1.l;
import y1.b;
import z1.i;
import z1.n;
import z1.t;

public final class r extends o {
    public final A2.o b;
    public final j c;
    public final j d;
    public static final s[] e;

    static {
        n n0 = new n(t.a.b(r.class), "functions", "getFunctions()Ljava/util/List;");
        n n1 = new n(t.a.b(r.class), "properties", "getProperties()Ljava/util/List;");
        r.e = new s[]{t.a.f(n0), t.a.f(n1)};
    }

    public r(B2.n n0, A2.o o0) {
        i.e(n0, "storageManager");
        super();
        this.b = o0;
        this.c = new j(n0, new q(this, 0));  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
        this.d = new j(n0, new q(this, 1));  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
    }

    @Override  // v2.o
    public final Collection b(f f0, b b0) {
        i.e(f0, "kindFilter");
        List list0 = (List)a.J(this.c, r.e[0]);
        return l.Q(((List)a.J(this.d, r.e[1])), list0);
    }

    @Override  // v2.o
    public final g d(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        i.e(b0, "location");
        return null;
    }

    @Override  // v2.o
    public final Collection f(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        List list0 = (List)a.J(this.c, r.e[0]);
        Collection collection0 = new L2.g();
        for(Object object0: list0) {
            if(i.a(((N)object0).getName(), f0)) {
                ((L2.g)collection0).add(object0);
            }
        }
        return collection0;
    }

    @Override  // v2.o
    public final Collection g(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        List list0 = (List)a.J(this.d, r.e[1]);
        Collection collection0 = new L2.g();
        for(Object object0: list0) {
            if(i.a(((L)object0).getName(), f0)) {
                ((L2.g)collection0).add(object0);
            }
        }
        return collection0;
    }
}

