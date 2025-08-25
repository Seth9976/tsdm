package v2;

import A2.l;
import B2.q;
import N1.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import o2.m;
import y1.a;
import y1.b;
import z1.i;

public final class j implements n {
    public final int b;
    public final Object c;

    public j(q q0, a a0) {
        this.b = 0;
        i.e(q0, "storageManager");
        super();
        this.c = new B2.j(((B2.n)q0), new l(a0, 29));  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
    }

    public j(n n0) {
        this.b = 1;
        super();
        this.c = n0;
    }

    @Override  // v2.n
    public final Set a() {
        return this.l().a();
    }

    @Override  // v2.p
    public Collection b(f f0, b b0) {
        if(this.b != 1) {
            return this.i(f0, b0);
        }
        i.e(f0, "kindFilter");
        Collection collection0 = this.i(f0, b0);
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: collection0) {
            if(((N1.j)object0) instanceof N1.b) {
                arrayList0.add(object0);
            }
            else {
                arrayList1.add(object0);
            }
        }
        return n1.l.Q(arrayList1, m.o(arrayList0, k.l));
    }

    @Override  // v2.n
    public final Set c() {
        return this.l().c();
    }

    @Override  // v2.p
    public final g d(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        i.e(b0, "location");
        return this.l().d(f0, b0);
    }

    @Override  // v2.n
    public final Set e() {
        return this.l().e();
    }

    @Override  // v2.n
    public Collection f(l2.f f0, V1.b b0) {
        if(this.b != 1) {
            return this.j(f0, b0);
        }
        i.e(f0, "name");
        return m.o(this.j(f0, b0), k.m);
    }

    @Override  // v2.n
    public Collection g(l2.f f0, V1.b b0) {
        if(this.b != 1) {
            return this.k(f0, b0);
        }
        i.e(f0, "name");
        return m.o(this.k(f0, b0), k.n);
    }

    public final n h() {
        if(this.l() instanceof j) {
            n n0 = this.l();
            i.c(n0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
            return ((j)n0).h();
        }
        return this.l();
    }

    public final Collection i(f f0, b b0) {
        i.e(f0, "kindFilter");
        return this.l().b(f0, b0);
    }

    public final Collection j(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        return this.l().f(f0, b0);
    }

    public final Collection k(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        return this.l().g(f0, b0);
    }

    public final n l() {
        return this.b == 0 ? ((n)((B2.j)this.c).d()) : ((n)this.c);
    }
}

