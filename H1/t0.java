package H1;

import C2.Z;
import I1.e;
import I1.p;
import I1.q;
import I1.r;
import I1.s;
import I1.t;
import I1.w;
import I1.x;
import I1.z;
import N1.L;
import N1.j;
import N1.o;
import b.a;
import j2.c;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import k2.h;
import n1.m;
import o2.g;
import z1.i;
import z2.d;

public abstract class t0 {
    public static final d i;

    static {
        t0.i = new d(2);
    }

    public static final e a(e0 e00, boolean z) {
        k k0;
        Method method2;
        c c0;
        k0 k00 = e00.s();
        D.i.getClass();
        i.e(k00.l, "input");
        if(D.i.i.matcher(k00.l).matches()) {
            return z.a;
        }
        t0 t00 = w0.b(e00.s().s());
        if(t00 instanceof n) {
            j2.e e0 = ((n)t00).l;
            Method method0 = null;
            if(!z) {
                c0 = (e0.j & 8) == 8 ? e0.n : null;
            }
            else if((e0.j & 4) == 4) {
                c0 = e0.m;
            }
            else {
                c0 = null;
            }
            if(c0 != null) {
                k0 k01 = e00.s();
                String s = ((n)t00).m.p(c0.k);
                String s1 = ((n)t00).m.p(c0.l);
                method0 = k01.j.f(s, s1);
            }
            if(method0 == null) {
                if(g.d(e00.s().s()) && i.a(e00.s().s().c(), o.d)) {
                    Class class0 = a.k0(e00.s().s().l());
                    if(class0 == null) {
                        throw new p0("Underlying property of inline class " + e00.s() + " should have a field", 0);
                    }
                    Method method1 = a.I(class0, e00.s().s());
                    return e00.q() ? a.m(new w(method1, t0.m(e00)), e00.r(), false) : a.m(new x(method1, m.j(method1.getDeclaringClass())), e00.r(), false);  // 初始化器: LI1/y;-><init>(Ljava/lang/reflect/Method;Ljava/util/List;)V
                }
                Field field0 = (Field)((m1.d)e00.s().n).getValue();
                if(field0 == null) {
                    throw new p0("No accessors or field is found for property " + e00.s(), 0);
                }
                return a.m(t0.h(e00, z, field0), e00.r(), false);
            }
            if(!Modifier.isStatic(method0.getModifiers())) {
                return e00.q() ? a.m(new p(method0, t0.m(e00)), e00.r(), false) : a.m(new s(0, method0), e00.r(), false);
            }
            if(e00.s().s().s().h(y0.a)) {
                return e00.q() ? a.m(new q(method0), e00.r(), false) : a.m(new s(1, method0), e00.r(), false);
            }
            return e00.q() ? a.m(new r(method0, t0.m(e00)), e00.r(), false) : a.m(new s(2, method0), e00.r(), false);
        }
        if(t00 instanceof l) {
            return a.m(t0.h(e00, z, ((l)t00).j), e00.r(), false);
        }
        if(t00 instanceof H1.m) {
            if(z) {
                method2 = ((H1.m)t00).j;
                return e00.q() ? a.m(new p(method2, t0.m(e00)), e00.r(), false) : a.m(new s(0, method2), e00.r(), false);
            }
            method2 = ((H1.m)t00).k;
            if(method2 == null) {
                throw new p0("No source found for setter of Java method property: " + ((H1.m)t00).j, 0);
            }
            return e00.q() ? a.m(new p(method2, t0.m(e00)), e00.r(), false) : a.m(new s(0, method2), e00.r(), false);
        }
        if(!(t00 instanceof H1.o)) {
            throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
        }
        if(z) {
            k0 = ((H1.o)t00).j;
        }
        else {
            k0 = ((H1.o)t00).k;
            if(k0 == null) {
                throw new p0("No setter found for property " + e00.s(), 0);
            }
        }
        Method method3 = e00.s().j.f(k0.j.n, k0.j.o);
        if(method3 == null) {
            throw new p0("No accessor found for property " + e00.s(), 0);
        }
        Modifier.isStatic(method3.getModifiers());
        return e00.q() ? new p(method3, t0.m(e00)) : new s(0, method3);
    }

    public static final String c(Method method0) {
        Class[] arr_class = method0.getParameterTypes();
        i.d(arr_class, "parameterTypes");
        Class class0 = method0.getReturnType();
        i.d(class0, "returnType");
        return method0.getName() + n1.i.K(arr_class, "(", ")", b.s, 24) + T1.d.b(class0);
    }

    public abstract String f();

    public static final t h(e0 e00, boolean z, Field field0) {
        L l0 = e00.s().s();
        j j0 = l0.l();
        i.d(j0, "containingDeclaration");
        if(o2.e.l(j0)) {
            j j1 = j0.l();
            if((o2.e.n(j1, 2) || o2.e.n(j1, 5)) && (!(l0 instanceof A2.x) || !h.d(((A2.x)l0).I))) {
                goto label_6;
            }
            goto label_7;
        }
    label_6:
        if(!Modifier.isStatic(field0.getModifiers())) {
        label_7:
            if(z) {
                if(e00.q()) {
                    return new I1.h(field0, t0.m(e00));
                }
                i.e(field0, "field");
                return new I1.j(field0, true, 0);
            }
            if(e00.q()) {
                return new I1.l(field0, t0.i(e00), t0.m(e00));
            }
            boolean z1 = t0.i(e00);
            i.e(field0, "field");
            return new I1.n(field0, z1, true, 0);
        }
        if(e00.s().s().s().h(y0.a)) {
            if(z) {
                return e00.q() ? new I1.i(field0, false) : new I1.j(field0, true, 1);  // 初始化器: LI1/k;-><init>(Ljava/lang/reflect/Field;Z)V
            }
            return e00.q() ? new I1.m(field0, t0.i(e00), false) : new I1.n(field0, t0.i(e00), true, 1);  // 初始化器: LI1/o;-><init>(Ljava/lang/reflect/Field;ZZ)V
        }
        return z ? new I1.j(field0, false, 2) : new I1.n(field0, t0.i(e00), false, 2);
    }

    public static final boolean i(e0 e00) {
        return !Z.e(e00.s().s().d());
    }

    public static final Object m(e0 e00) {
        i.e(e00, "<this>");
        k0 k00 = e00.s();
        L l0 = k00.s();
        return a.f(k00.m, l0);
    }

    public static r0 n(N1.c c0, y1.a a0) {
        if(a0 == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter \'initializer\' of kotlin/reflect/jvm/internal/ReflectProperties.lazySoft must not be null");
        }
        return new r0(c0, a0);
    }
}

