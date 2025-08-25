package H1;

import B2.a;
import B2.p;
import D2.j;
import D2.k;
import K1.l;
import M1.n;
import M1.o;
import N1.H;
import Q1.B;
import Q1.C;
import S1.b;
import S1.e;
import S1.f;
import T1.d;
import W1.c;
import W1.t;
import X1.h;
import e2.g;
import j..util.concurrent.ConcurrentHashMap;
import java.lang.ref.WeakReference;
import java.util.List;
import m1.m;
import n1.u;
import z1.i;

public abstract class q0 {
    public static final ConcurrentHashMap a;

    static {
        q0.a = new ConcurrentHashMap();
    }

    public static final f a(Class class0) {
        n n3;
        n n2;
        i.e(class0, "<this>");
        ClassLoader classLoader0 = d.d(class0);
        z0 z00 = new z0(classLoader0);
        ConcurrentHashMap concurrentHashMap0 = q0.a;
        WeakReference weakReference0 = (WeakReference)concurrentHashMap0.get(z00);
        if(weakReference0 != null) {
            f f0 = (f)weakReference0.get();
            if(f0 != null) {
                return f0;
            }
            concurrentHashMap0.remove(z00, weakReference0);
        }
        b b0 = new b(classLoader0);
        ClassLoader classLoader1 = m.class.getClassLoader();
        i.d(classLoader1, "Unit::class.java.classLoader");
        b b1 = new b(classLoader1);
        b b2 = new b(classLoader0);
        e e0 = e.b;
        e e1 = e.c;
        i.e(("runtime module for " + classLoader0), "moduleName");
        B2.n n0 = new B2.n("DeserializationComponentsForJava.ModuleData");
        M1.i i0 = new M1.i(n0);
        C c0 = new C(l2.f.g(("<" + ("runtime module for " + classLoader0) + '>')), n0, i0, 56);
        p p0 = n0.a;
        p0.O();
        try {
            if(i0.a != null) {
                throw new AssertionError("Built-ins module is already set: " + i0.a + " (attempting to reset to " + c0 + ")");
            }
            i0.a = c0;
        }
        catch(Throwable throwable0) {
            try {
                n0.b.getClass();
                throw throwable0;
            }
            catch(Throwable throwable1) {
                p0.H();
                throw throwable1;
            }
        }
        p0.H();
        i0.f = new l(c0, 1);
        e2.f f1 = new e2.f();  // 初始化器: Ljava/lang/Object;-><init>()V
        a a0 = new a(25, false);
        A2.m m0 = new A2.m(n0, c0);
        u u0 = u.i;
        Z.n n1 = new Z.n(n0);
        K1.m m1 = new K1.m(c0, m0);
        c c1 = new c(t.c);
        d2.e e2 = new d2.e();  // 初始化器: Ljava/lang/Object;-><init>()V
        k.b.getClass();
        g g0 = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        Z1.a a1 = new Z1.a(n0, b2, b0, f1, h.c, e0, h.a, n1, e1, a0, g.c, () -> switch(this.i) {
            case 2: {
                throw new IllegalStateException("This method should not be called");
            }
            case 3: {
                throw new IllegalStateException("This method should not be called");
            }
            default: {
                throw new IllegalStateException("This method should not be called");
            }
        }, V1.a.a, c0, m1, c1, e2, W1.m.a, Z1.b.a, j.b, t.c, g0);
        D2.l l0 = j.b;
        Z1.d d0 = new Z1.d(a1);
        i.e(k2.f.g, "jvmMetadataVersion");
        e2.c c2 = new e2.c(b0, f1);
        e2.d d1 = new e2.d(c0, m0, n0, b0);
        d1.n = k2.f.g;
        List list0 = n1.m.j(C2.l.a);
        M1.i i1 = c0.l instanceof M1.i ? ((M1.i)c0.l) : null;
        g g1 = g.b;
        if(i1 == null) {
            n2 = P1.a.b;
        }
        else {
            n2 = i1.J();
            if(n2 == null) {
                n2 = P1.a.b;
            }
        }
        if(i1 == null) {
            n3 = P1.a.d;
        }
        else {
            n3 = i1.J();
            if(n3 == null) {
                n3 = P1.a.d;
            }
        }
        Z.n n4 = new Z.n(n0);
        y2.i i2 = new y2.i(n0, c0, c2, d1, d0, e0, g1, u0, m0, n2, n3, k2.h.a, l0, n4, list0, 0x40000);
        f1.a = i2;
        a0.j = new o.m(d0);
        n n5 = i0.J();
        n n6 = i0.J();
        Z.n n7 = new Z.n(n0);
        i.e(n5, "additionalClassPartsProvider");
        i.e(n6, "platformDependentDeclarationFilter");
        o o0 = new o(n0, b1, c0);
        o.m m2 = new o.m(o0);
        e2.c c3 = new e2.c(c0, m0, z2.a.m);
        List list1 = n1.n.q(new P1.c[]{new L1.a(n0, c0), new M1.g(n0, c0)});
        o0.c = new y2.i(n0, c0, m2, c3, o0, y2.l.a, y2.j.c, list1, m0, n5, n6, z2.a.m.a, l0, n7, null, 0xC0000);
        c0.o = new B(n1.i.N(new C[]{c0}));
        c0.p = new Q1.n("CompositeProvider@RuntimeModuleData for " + c0, n1.n.q(new H[]{d0, o0}));
        f f2 = new f(i2, new I1.u(b0, f1));
        while(true) {
            WeakReference weakReference1 = (WeakReference)concurrentHashMap0.putIfAbsent(z00, new WeakReference(f2));
            if(weakReference1 == null) {
                return f2;
            }
            f f3 = (f)weakReference1.get();
            if(f3 != null) {
                return f3;
            }
            concurrentHashMap0.remove(z00, weakReference1);
        }
    }
}

