package a2;

import B2.i;
import B2.j;
import C2.B;
import C2.O;
import C2.x;
import E1.s;
import I1.u;
import N1.N;
import N1.Q;
import O1.c;
import Q1.U;
import S1.g;
import T1.E;
import T1.d;
import T1.e;
import T1.p;
import T1.q;
import T1.v;
import T1.z;
import Y1.h;
import Z1.a;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Map;
import l2.b;
import n1.l;
import n1.o;
import q2.r;
import q2.w;
import z1.n;
import z1.t;

public final class f implements c, h {
    public final K0.c a;
    public final e b;
    public final i c;
    public final j d;
    public final g e;
    public final j f;
    public final boolean g;
    public static final s[] h;

    static {
        n n0 = new n(t.a.b(f.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;");
        n n1 = new n(t.a.b(f.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;");
        n n2 = new n(t.a.b(f.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;");
        f.h = new s[]{t.a.f(n0), t.a.f(n1), t.a.f(n2)};
    }

    public f(K0.c c0, e e0, boolean z) {
        z1.i.e(c0, "c");
        z1.i.e(e0, "javaAnnotation");
        super();
        this.a = c0;
        this.b = e0;
        a2.e e1 = new a2.e(this, 1);
        ((a)c0.i).a.getClass();
        this.c = new i(((a)c0.i).a, e1);
        a2.e e2 = new a2.e(this, 2);
        ((a)c0.i).a.getClass();
        this.d = new j(((a)c0.i).a, e2);  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
        this.e = ((a)c0.i).j.a(e0);
        a2.e e3 = new a2.e(this, 0);
        ((a)c0.i).a.getClass();
        this.f = new j(((a)c0.i).a, e3);  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
        this.g = z;
    }

    @Override  // O1.c
    public final l2.c a() {
        s s0 = f.h[0];
        z1.i.e(this.c, "<this>");
        z1.i.e(s0, "p");
        return (l2.c)this.c.d();
    }

    @Override  // O1.c
    public final Map b() {
        return (Map)b.a.J(this.f, f.h[2]);
    }

    public final q2.g c(c2.a a0) {
        z z0;
        E2.f f1;
        x x0;
        if(a0 instanceof v) {
            return q2.h.a.b(null, ((v)a0).b);
        }
        if(a0 instanceof T1.t) {
            Class class0 = ((T1.t)a0).b.getClass();
            if(!class0.isEnum()) {
                class0 = class0.getEnclosingClass();
            }
            z1.i.d(class0, "enumClass");
            return new q2.i(d.a(class0), l2.f.e(((T1.t)a0).b.name()));
        }
        K0.c c0 = this.a;
        if(a0 instanceof T1.h) {
            l2.f f0 = ((T1.h)a0).a;
            if(f0 == null) {
                f0 = W1.x.b;
            }
            z1.i.d(f0, "argument.name ?: DEFAULT_ANNOTATION_MEMBER_NAME");
            ArrayList arrayList0 = ((T1.h)a0).a();
            B b0 = (B)b.a.J(this.d, f.h[1]);
            z1.i.d(b0, "type");
            if(!C2.c.i(b0)) {
                N1.e e0 = s2.d.d(this);
                z1.i.b(e0);
                U u0 = b.a.t(f0, e0);
                if(u0 == null) {
                    f1 = E2.i.c(E2.h.L, new String[0]);
                    x0 = ((a)c0.i).o.l.h(f1);
                }
                else {
                    x0 = u0.d();
                    if(x0 == null) {
                        f1 = E2.i.c(E2.h.L, new String[0]);
                        x0 = ((a)c0.i).o.l.h(f1);
                    }
                }
                ArrayList arrayList1 = new ArrayList(o.u(arrayList0));
                for(Object object0: arrayList0) {
                    q2.g g0 = this.c(((c2.a)object0));
                    if(g0 == null) {
                        g0 = new q2.t(null);  // 初始化器: Lq2/g;-><init>(Ljava/lang/Object;)V
                    }
                    arrayList1.add(g0);
                }
                return new w(arrayList1, x0);
            }
        }
        else {
            if(a0 instanceof T1.g) {
                return new q2.a(new f(c0, new e(((T1.g)a0).b), false));  // 初始化器: Lq2/g;-><init>(Ljava/lang/Object;)V
            }
            if(a0 instanceof p) {
                Class class1 = ((p)a0).b;
                if(class1.isPrimitive()) {
                    z0 = new z(class1);
                }
                else if(class1 instanceof GenericArrayType || class1.isArray()) {
                    z0 = new T1.i(class1);
                }
                else if(class1 instanceof WildcardType) {
                    z0 = new E(((WildcardType)class1));
                }
                else {
                    z0 = new q(class1);
                }
                b2.a a1 = s3.h.J(2, false, null, 7);
                x x1 = ((u)c0.m).V(z0, a1);
                if(!C2.c.i(x1)) {
                    x x2 = x1;
                    int v;
                    for(v = 0; K1.i.y(x2); ++v) {
                        x2 = ((O)l.T(x2.v0())).b();
                        z1.i.d(x2, "type.arguments.single().type");
                    }
                    N1.g g1 = x2.I0().i();
                    if(g1 instanceof N1.e) {
                        b b1 = s2.d.f(g1);
                        return b1 == null ? new r(new q2.o(x1)) : new r(b1, v);  // 初始化器: Lq2/g;-><init>(Ljava/lang/Object;)V
                    }
                    if(g1 instanceof Q) {
                        return new r(b.j(K1.n.a.g()), 0);
                    }
                }
            }
        }
        return null;
    }

    @Override  // O1.c
    public final x d() {
        return (B)b.a.J(this.d, f.h[1]);
    }

    @Override  // O1.c
    public final N n() {
        return this.e;
    }

    @Override
    public final String toString() {
        return n2.g.c.x(this, null);
    }
}

