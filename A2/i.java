package a2;

import B2.j;
import C2.L;
import E1.C;
import N1.M;
import N1.S;
import N1.Z;
import N1.c0;
import N1.e;
import N1.f0;
import Q1.k;
import Q1.l;
import R1.b;
import S1.g;
import T1.o;
import T1.q;
import Y1.c;
import Z1.a;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import l2.f;
import n1.u;
import s2.d;
import s3.h;

public final class i extends l implements c {
    public final v2.i A;
    public final B B;
    public final Z1.c C;
    public final j D;
    public final K0.c o;
    public final o p;
    public final e q;
    public final K0.c r;
    public final m1.j s;
    public final int t;
    public final int u;
    public final f0 v;
    public final boolean w;
    public final A2.i x;
    public final n y;
    public final M z;

    static {
        n1.i.O(new String[]{"equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString"});
    }

    public i(K0.c c0, N1.j j0, o o0, e e0) {
        z1.i.e(c0, "outerContext");
        c0 c00;
        int v1;
        z1.i.e(j0, "containingDeclaration");
        z1.i.e(o0, "jClass");
        Class class0 = o0.a;
        f f0 = f.e(class0.getSimpleName());
        g g0 = ((a)c0.i).j.a(o0);
        super(((a)c0.i).a, j0, f0, g0);
        this.o = c0;
        this.p = o0;
        this.q = e0;
        int v = 4;
        K0.c c1 = C.n(c0, this, o0, 4);
        this.r = c1;
        a a0 = (a)c1.i;
        a0.g.getClass();
        this.s = new m1.j(new a2.g(this, 2));
        if(class0.isAnnotation()) {
            v1 = 5;
        }
        else if(class0.isInterface()) {
            v1 = 2;
        }
        else {
            v1 = class0.isEnum() ? 3 : 1;
        }
        this.t = v1;
        if(class0.isAnnotation() || class0.isEnum()) {
            v = 1;
        }
        else {
            boolean z = o0.g();
            boolean z1 = o0.g() || Modifier.isAbstract(class0.getModifiers()) || class0.isInterface();
            boolean z2 = Modifier.isFinal(class0.getModifiers());
            if(z) {
                v = 2;
            }
            else if(!z1) {
                v = z2 ? 1 : 3;
            }
        }
        this.u = v;
        int v2 = class0.getModifiers();
        if(Modifier.isPublic(v2)) {
            c00 = c0.c;
        }
        else if(Modifier.isPrivate(v2)) {
            c00 = Z.c;
        }
        else if(!Modifier.isProtected(v2)) {
            c00 = R1.a.c;
        }
        else if(Modifier.isStatic(v2)) {
            c00 = R1.c.c;
        }
        else {
            c00 = b.c;
        }
        this.v = c00;
        Class class1 = class0.getDeclaringClass();
        this.w = (class1 == null ? null : new o(class1)) != null && !Modifier.isStatic(class0.getModifiers());
        this.x = new A2.i(this);
        n n0 = new n(c1, this, o0, e0 != null, null);
        this.y = n0;
        a0.u.getClass();
        C2.f f1 = new C2.f(this, 17);
        M.d.getClass();
        z1.i.e(a0.a, "storageManager");
        this.z = new M(this, a0.a, f1);
        this.A = new v2.i(n0);
        this.B = new B(c1, o0, this);
        this.C = android.support.v4.media.session.a.Q(c1, o0);
        a2.g g1 = new a2.g(this, 1);
        a0.a.getClass();
        this.D = new j(a0.a, g1);  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
    }

    @Override  // N1.h
    public final boolean A() {
        return this.w;
    }

    @Override  // N1.e
    public final Collection B0() {
        Class[] arr_class;
        Collection collection0 = u.i;
        if(this.u == 2) {
            b2.a a0 = h.J(2, false, null, 7);
            Class class0 = this.p.a;
            z1.i.e(class0, "clazz");
            Method method0 = (Method)b.a.O().k;
            if(method0 == null) {
                arr_class = null;
            }
            else {
                Object object0 = method0.invoke(class0);
                z1.i.c(object0, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
                arr_class = (Class[])object0;
            }
            if(arr_class != null) {
                collection0 = new ArrayList(arr_class.length);
                for(int v = 0; v < arr_class.length; ++v) {
                    ((ArrayList)collection0).add(new q(arr_class[v]));
                }
            }
            ArrayList arrayList0 = new ArrayList();
            for(Object object1: collection0) {
                N1.g g0 = ((I1.u)this.r.m).V(((q)object1), a0).I0().i();
                e e0 = g0 instanceof e ? ((e)g0) : null;
                if(e0 != null) {
                    arrayList0.add(e0);
                }
            }
            return n1.l.W(arrayList0, new a2.h());  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        return collection0;
    }

    @Override  // N1.e
    public final boolean E0() {
        return false;
    }

    @Override  // N1.g
    public final L H() {
        return this.x;
    }

    @Override  // Q1.A
    public final v2.n J(D2.f f0) {
        d.j(this.z.a);
        return (n)(((v2.n)b.a.J(this.z.c, M.e[0])));
    }

    @Override  // N1.e
    public final int L() {
        return this.t;
    }

    @Override  // N1.e
    public final boolean N() {
        return false;
    }

    @Override  // N1.e
    public final Collection T() {
        return (List)this.y.q.d();
    }

    @Override  // Q1.b, N1.e
    public final v2.n U() {
        return this.A;
    }

    @Override  // N1.e
    public final S V() {
        return null;
    }

    @Override  // N1.e
    public final k a0() {
        return null;
    }

    @Override  // N1.e
    public final v2.n b0() {
        return this.B;
    }

    @Override  // N1.e
    public final N1.n c() {
        f0 f00 = this.v;
        if(z1.i.a(f00, N1.o.a)) {
            Class class0 = this.p.a.getDeclaringClass();
            if((class0 == null ? null : new o(class0)) == null) {
                z1.i.d(W1.o.a, "{\n            JavaDescri…KAGE_VISIBILITY\n        }");
                return W1.o.a;
            }
        }
        return android.support.v4.media.session.a.S(f00);
    }

    @Override  // Q1.b, N1.e
    public final v2.n i0() {
        return (n)super.i0();
    }

    @Override  // N1.e
    public final int j() {
        return this.u;
    }

    @Override  // N1.e
    public final boolean k() {
        return false;
    }

    @Override  // N1.e
    public final boolean k0() {
        return false;
    }

    @Override  // N1.x
    public final boolean m0() {
        return false;
    }

    @Override  // N1.e
    public final List r() {
        return (List)this.D.d();
    }

    @Override  // O1.a
    public final O1.i s() {
        return this.C;
    }

    @Override
    public final String toString() {
        return "Lazy Java class " + d.h(this);
    }

    @Override  // N1.e
    public final boolean u() {
        return false;
    }

    public final n v0() {
        return (n)super.i0();
    }

    @Override  // N1.x
    public final boolean z() {
        return false;
    }
}

