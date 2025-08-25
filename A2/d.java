package a2;

import A2.l;
import B2.j;
import E1.s;
import K0.c;
import M2.q;
import N1.g;
import T1.y;
import Z1.a;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import n1.w;
import s3.h;
import v2.f;
import v2.n;
import y1.b;
import z1.i;
import z1.t;

public final class d implements n {
    public final c b;
    public final p c;
    public final u d;
    public final j e;
    public static final s[] f;

    static {
        z1.n n0 = new z1.n(t.a.b(d.class), "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;");
        d.f = new s[]{t.a.f(n0)};
    }

    public d(c c0, y y0, p p0) {
        i.e(p0, "packageFragment");
        super();
        this.b = c0;
        this.c = p0;
        this.d = new u(c0, y0, p0);
        l l0 = new l(this, 22);
        ((a)c0.i).a.getClass();
        this.e = new j(((a)c0.i).a, l0);  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
    }

    @Override  // v2.n
    public final Set a() {
        n[] arr_n = this.h();
        Set set0 = new LinkedHashSet();
        for(int v = 0; v < arr_n.length; ++v) {
            n1.s.w(arr_n[v].a(), set0);
        }
        set0.addAll(this.d.a());
        return set0;
    }

    @Override  // v2.p
    public final Collection b(f f0, b b0) {
        i.e(f0, "kindFilter");
        n[] arr_n = this.h();
        Collection collection0 = this.d.b(f0, b0);
        for(int v = 0; v < arr_n.length; ++v) {
            collection0 = h.j(collection0, arr_n[v].b(f0, b0));
        }
        return collection0 == null ? w.i : collection0;
    }

    @Override  // v2.n
    public final Set c() {
        n[] arr_n = this.h();
        Set set0 = new LinkedHashSet();
        for(int v = 0; v < arr_n.length; ++v) {
            n1.s.w(arr_n[v].c(), set0);
        }
        set0.addAll(this.d.c());
        return set0;
    }

    @Override  // v2.p
    public final g d(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        i.e(b0, "location");
        this.i(f0, b0);
        this.d.getClass();
        g g0 = null;
        g g1 = this.d.v(f0, null);
        if(g1 != null) {
            return g1;
        }
        n[] arr_n = this.h();
        for(int v = 0; v < arr_n.length; ++v) {
            g g2 = arr_n[v].d(f0, b0);
            if(g2 != null) {
                if(!(g2 instanceof N1.h) || !((N1.h)g2).z()) {
                    return g2;
                }
                if(g0 == null) {
                    g0 = g2;
                }
            }
        }
        return g0;
    }

    @Override  // v2.n
    public final Set e() {
        n[] arr_n = this.h();
        i.e(arr_n, "<this>");
        n1.u u0 = arr_n.length == 0 ? n1.u.i : new q(arr_n, 1);
        Set set0 = n1.y.h(u0);
        if(set0 != null) {
            set0.addAll(this.d.e());
            return set0;
        }
        return null;
    }

    @Override  // v2.n
    public final Collection f(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        this.i(f0, b0);
        n[] arr_n = this.h();
        Collection collection0 = this.d.f(f0, b0);
        for(int v = 0; v < arr_n.length; ++v) {
            collection0 = h.j(collection0, arr_n[v].f(f0, b0));
        }
        return collection0 == null ? w.i : collection0;
    }

    @Override  // v2.n
    public final Collection g(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        this.i(f0, b0);
        n[] arr_n = this.h();
        this.d.getClass();
        Collection collection0 = n1.u.i;
        for(int v = 0; v < arr_n.length; ++v) {
            collection0 = h.j(collection0, arr_n[v].g(f0, b0));
        }
        return collection0 == null ? w.i : collection0;
    }

    public final n[] h() {
        return (n[])b.a.J(this.e, d.f[0]);
    }

    public final void i(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        i.e(b0, "location");
        android.support.v4.media.session.a.O(((a)this.b.i).n, b0, this.c, f0);
    }

    @Override
    public final String toString() {
        return "scope for " + this.c;
    }
}

