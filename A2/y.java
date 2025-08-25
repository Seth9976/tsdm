package a2;

import B2.d;
import B2.f;
import B2.j;
import B2.k;
import B2.m;
import C2.b0;
import E1.s;
import K0.c;
import M2.q;
import N1.Q;
import Q1.U;
import T1.B;
import T1.C;
import T1.D;
import Z1.a;
import Z1.e;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import n1.l;
import n1.u;
import s3.h;
import v2.o;
import y1.b;
import z1.i;
import z1.t;

public abstract class y extends o {
    public final c b;
    public final n c;
    public final d d;
    public final j e;
    public final f f;
    public final k g;
    public final f h;
    public final j i;
    public final j j;
    public final j k;
    public final f l;
    public static final s[] m;

    static {
        z1.n n0 = new z1.n(t.a.b(y.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;");
        z1.n n1 = new z1.n(t.a.b(y.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;");
        z1.n n2 = new z1.n(t.a.b(y.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;");
        y.m = new s[]{t.a.f(n0), t.a.f(n1), t.a.f(n2)};
    }

    public y(c c0, n n0) {
        i.e(c0, "c");
        super();
        this.b = c0;
        this.c = n0;
        w w0 = new w(this, 0);
        ((a)c0.i).a.getClass();
        this.d = new d(((a)c0.i).a, w0);  // 初始化器: LB2/j;-><init>(LB2/n;Ly1/a;)V
        w w1 = new w(this, 2);
        ((a)c0.i).a.getClass();
        this.e = new j(((a)c0.i).a, w1);  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
        x x0 = new x(this, 1);
        this.f = ((a)c0.i).a.b(x0);
        x x1 = new x(this, 0);
        this.g = ((a)c0.i).a.c(x1);
        x x2 = new x(this, 2);
        this.h = ((a)c0.i).a.b(x2);
        w w2 = new w(this, 3);
        ((a)c0.i).a.getClass();
        this.i = new j(((a)c0.i).a, w2);  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
        w w3 = new w(this, 4);
        ((a)c0.i).a.getClass();
        this.j = new j(((a)c0.i).a, w3);  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
        w w4 = new w(this, 1);
        ((a)c0.i).a.getClass();
        this.k = new j(((a)c0.i).a, w4);  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
        x x3 = new x(this, 3);
        this.l = ((a)c0.i).a.b(x3);
    }

    @Override  // v2.o
    public final Set a() {
        return (Set)b.a.J(this.i, y.m[0]);
    }

    @Override  // v2.o
    public Collection b(v2.f f0, b b0) {
        i.e(f0, "kindFilter");
        return (Collection)this.d.d();
    }

    @Override  // v2.o
    public final Set c() {
        return (Set)b.a.J(this.j, y.m[1]);
    }

    @Override  // v2.o
    public final Set e() {
        return (Set)b.a.J(this.k, y.m[2]);
    }

    @Override  // v2.o
    public Collection f(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        i.e(b0, "location");
        return !this.a().contains(f0) ? u.i : ((Collection)this.h.l(f0));
    }

    @Override  // v2.o
    public Collection g(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        return !this.c().contains(f0) ? u.i : ((Collection)this.l.l(f0));
    }

    public abstract Set h(v2.f arg1, v2.k arg2);

    public abstract Set i(v2.f arg1, v2.k arg2);

    public void j(ArrayList arrayList0, l2.f f0) {
        i.e(f0, "name");
    }

    public abstract a2.c k();

    public static C2.x l(T1.x x0, c c0) {
        i.e(x0, "method");
        Class class0 = ((Method)x0.b()).getDeclaringClass();
        i.d(class0, "member.declaringClass");
        b2.a a0 = h.J(2, class0.isAnnotation(), null, 6);
        B b0 = x0.f();
        return ((I1.u)c0.m).V(b0, a0);
    }

    public abstract void m(LinkedHashSet arg1, l2.f arg2);

    public abstract void n(ArrayList arg1, l2.f arg2);

    public abstract Set o(v2.f arg1);

    public abstract Q1.w p();

    public abstract N1.j q();

    public boolean r(Y1.f f0) {
        return true;
    }

    public abstract v s(T1.x arg1, ArrayList arg2, C2.x arg3, List arg4);

    public final Y1.f t(T1.x x0) {
        int v1;
        i.e(x0, "method");
        Z1.c c0 = android.support.v4.media.session.a.Q(this.b, x0);
        Y1.f f0 = Y1.f.h1(this.q(), c0, x0.c(), ((a)this.b.i).j.a(x0), ((a2.c)this.e.d()).f(x0.c()) != null && ((ArrayList)x0.g()).isEmpty());
        i.e(this.b, "<this>");
        e e0 = new e(this.b, f0, x0, 0);
        c c1 = new c(((a)this.b.i), e0, ((m1.d)this.b.k));
        ArrayList arrayList0 = x0.t();
        ArrayList arrayList1 = new ArrayList(n1.o.u(arrayList0));
        for(Object object0: arrayList0) {
            Q q0 = ((Z1.f)c1.j).a(((C)object0));
            i.b(q0);
            arrayList1.add(q0);
        }
        m m0 = y.u(c1, f0, x0.g());
        v v0 = this.s(x0, arrayList1, y.l(x0, c1), ((List)m0.c));
        Q1.w w0 = this.p();
        u u0 = u.i;
        boolean z = Modifier.isAbstract(((Method)x0.b()).getModifiers());
        boolean z1 = Modifier.isFinal(((Method)x0.b()).getModifiers());
        if(z) {
            v1 = 4;
        }
        else {
            v1 = z1 ? 1 : 3;
        }
        N1.n n0 = android.support.v4.media.session.a.S(x0.e());
        f0.g1(null, w0, u0, v0.c, v0.b, v0.a, v1, n0, n1.v.i);
        f0.i1(false, m0.b);
        if(v0.d.isEmpty()) {
            return f0;
        }
        ((a)c1.i).e.getClass();
        throw new UnsupportedOperationException("Should not be called");
    }

    @Override
    public String toString() {
        return "Lazy scope for " + this.q();
    }

    public static m u(c c0, Q1.v v0, List list0) {
        m1.f f1;
        q q0 = l.c0(list0);
        ArrayList arrayList0 = new ArrayList(n1.o.u(q0));
        Iterator iterator0 = q0.iterator();
        boolean z = false;
        while(((M2.b)iterator0).j.hasNext()) {
            n1.x x0 = (n1.x)((M2.b)iterator0).next();
            int v1 = x0.a;
            D d0 = (D)x0.b;
            Z1.c c1 = android.support.v4.media.session.a.Q(c0, d0);
            l2.f f0 = null;
            b2.a a0 = h.J(2, false, null, 7);
            a a1 = (a)c0.i;
            B b0 = d0.a;
            I1.u u0 = (I1.u)c0.m;
            Q1.C c2 = a1.o;
            if(d0.d) {
                T1.i i0 = b0 instanceof T1.i ? ((T1.i)b0) : null;
                if(i0 == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + d0);
                }
                b0 b00 = u0.T(i0, a0, true);
                f1 = new m1.f(b00, c2.l.f(b00));
            }
            else {
                f1 = new m1.f(u0.V(b0, a0), null);
            }
            C2.x x1 = (C2.x)f1.i;
            C2.x x2 = (C2.x)f1.j;
            if(!i.a(v0.getName().b(), "equals") || list0.size() != 1 || !c2.l.o().equals(x1)) {
                String s = d0.c;
                if(s != null) {
                    f0 = l2.f.d(s);
                }
                if(f0 == null) {
                    z = true;
                }
                if(f0 == null) {
                    f0 = l2.f.e(("p" + v1));
                }
            }
            else {
                f0 = l2.f.e("other");
            }
            arrayList0.add(new U(v0, null, v1, c1, f0, x1, false, false, false, x2, a1.j.a(d0)));
        }
        return new m(l.Z(arrayList0), z, 3);
    }
}

