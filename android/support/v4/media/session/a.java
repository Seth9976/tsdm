package android.support.v4.media.session;

import C2.L;
import C2.O;
import C2.P;
import C2.W;
import C2.Z;
import C2.x;
import E1.C;
import E1.f;
import E1.s;
import G.J;
import H1.k0;
import H1.y0;
import I1.e;
import M.g;
import N1.E;
import N1.Q;
import N1.f0;
import O2.p;
import X2.t;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build.VERSION;
import android.provider.MediaStore;
import android.util.Log;
import com.google.protobuf.G0;
import com.google.protobuf.H;
import com.google.protobuf.S;
import com.google.protobuf.t0;
import com.google.protobuf.w0;
import e2.m;
import h1.o;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import l2.b;
import l2.c;
import m1.d;
import m1.j;
import m1.l;
import m1.n;
import n1.B;
import z1.i;
import z1.k;

public abstract class a {
    public static T1.a a;

    public static final int A(e e0) {
        i.e(e0, "<this>");
        return e0.p().size();
    }

    public abstract Constructor B(Class arg1);

    public static String C(Context context0) {
        return Build.VERSION.SDK_INT < 24 ? context0.getApplicationInfo().dataDir : context0.getDataDir().getPath();
    }

    public static final Field D(s s0) {
        i.e(s0, "<this>");
        k0 k00 = y0.c(s0);
        return k00 == null ? null : ((Field)((d)k00.n).getValue());
    }

    public static final Method E(f f0) {
        i.e(f0, "<this>");
        H1.s s0 = y0.a(f0);
        if(s0 != null) {
            e e0 = s0.f();
            if(e0 != null) {
                Member member0 = e0.q();
                return member0 instanceof Method ? ((Method)member0) : null;
            }
        }
        return null;
    }

    public static int F(o o0) {
        Long long0 = o0.c;
        int v = Build.VERSION.SDK_INT < 33 && (Build.VERSION.SDK_INT < 30 || J.C() < 2) ? 0x7FFFFFFF : MediaStore.getPickImagesMaxLimit();
        if(long0 != null && ((long)long0) < ((long)v)) {
            long v1 = (long)long0;
            if(v1 != ((long)(((int)v1)))) {
                throw new ArithmeticException();
            }
            return (int)v1;
        }
        return v;
    }

    public abstract String[] G(Class arg1);

    public static boolean H(O1.i i0, c c0) {
        i.e(c0, "fqName");
        return i0.c(c0) != null;
    }

    public abstract boolean I(Class arg1);

    public static final boolean J(int v, String s) {
        int v1 = s.charAt(v);
        return 65 <= v1 && v1 < 91;
    }

    public static d K(m1.e e0, y1.a a0) {
        int v = e0.ordinal();
        if(v != 0) {
            l l0 = l.a;
            switch(v) {
                case 1: {
                    d d0 = new m1.i();  // 初始化器: Ljava/lang/Object;-><init>()V
                    d0.i = (k)a0;
                    d0.j = l0;
                    return d0;
                }
                case 2: {
                    d d1 = new n();  // 初始化器: Ljava/lang/Object;-><init>()V
                    d1.i = (k)a0;
                    d1.j = l0;
                    return d1;
                }
                default: {
                    throw new p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
                }
            }
        }
        return new j(a0);
    }

    public static int L(Object object0, t0 t00, byte[] arr_b, int v, int v1, int v2, com.google.protobuf.f f0) {
        int v3 = ((com.google.protobuf.k0)t00).I(object0, arr_b, v, v1, v2, f0);
        f0.c = object0;
        return v3;
    }

    public static int M(Object object0, t0 t00, byte[] arr_b, int v, int v1, com.google.protobuf.f f0) {
        int v2 = v + 1;
        int v3 = arr_b[v];
        if(v3 < 0) {
            v2 = a.s(v3, arr_b, v2, f0);
            v3 = f0.a;
        }
        if(v3 < 0 || v3 > v1 - v2) {
            throw S.g();
        }
        int v4 = v2 + v3;
        t00.g(object0, arr_b, v2, v4, f0);
        f0.c = object0;
        return v4;
    }

    public static void N(m m0, Annotation annotation0, Class class0) {
        Object object0;
        Method[] arr_method = class0.getDeclaredMethods();
        i.d(arr_method, "annotationType.declaredMethods");
        for(int v = 0; v < arr_method.length; ++v) {
            Method method0 = arr_method[v];
            try {
                object0 = method0.invoke(annotation0);
                i.b(object0);
            }
            catch(IllegalAccessException unused_ex) {
                continue;
            }
            l2.f f0 = l2.f.e(method0.getName());
            Class class1 = object0.getClass();
            Class class2 = Class.class;
            if(class1.equals(class2)) {
                m0.n(f0, a.f(((Class)object0)));
            }
            else if(S1.d.a.contains(class1)) {
                m0.q(f0, object0);
            }
            else if(Enum.class.isAssignableFrom(class1)) {
                if(!class1.isEnum()) {
                    class1 = class1.getEnclosingClass();
                }
                i.d(class1, "if (clazz.isEnum) clazz else clazz.enclosingClass");
                m0.o(f0, T1.d.a(class1), l2.f.e(((Enum)object0).name()));
            }
            else {
                Class class3 = Annotation.class;
                if(class3.isAssignableFrom(class1)) {
                    Class[] arr_class = class1.getInterfaces();
                    i.d(arr_class, "clazz.interfaces");
                    Class class4 = (Class)n1.i.M(arr_class);
                    i.d(class4, "annotationClass");
                    m m1 = m0.r(T1.d.a(class4), f0);
                    if(m1 != null) {
                        a.N(m1, ((Annotation)object0), class4);
                    }
                }
                else {
                    if(!class1.isArray()) {
                        throw new UnsupportedOperationException("Unsupported annotation argument value (" + class1 + "): " + object0);
                    }
                    e2.n n0 = m0.p(f0);
                    if(n0 != null) {
                        Class class5 = class1.getComponentType();
                        if(class5.isEnum()) {
                            b b0 = T1.d.a(class5);
                            Object[] arr_object = (Object[])object0;
                            for(int v1 = 0; v1 < arr_object.length; ++v1) {
                                Object object1 = arr_object[v1];
                                i.c(object1, "null cannot be cast to non-null type kotlin.Enum<*>");
                                n0.f0(b0, l2.f.e(((Enum)object1).name()));
                            }
                        }
                        else if(class5.equals(class2)) {
                            Object[] arr_object1 = (Object[])object0;
                            for(int v2 = 0; v2 < arr_object1.length; ++v2) {
                                Object object2 = arr_object1[v2];
                                i.c(object2, "null cannot be cast to non-null type java.lang.Class<*>");
                                n0.S(a.f(((Class)object2)));
                            }
                        }
                        else if(class3.isAssignableFrom(class5)) {
                            Object[] arr_object2 = (Object[])object0;
                            for(int v3 = 0; v3 < arr_object2.length; ++v3) {
                                Object object3 = arr_object2[v3];
                                m m2 = n0.J(T1.d.a(class5));
                                if(m2 != null) {
                                    i.c(object3, "null cannot be cast to non-null type kotlin.Annotation");
                                    a.N(m2, ((Annotation)object3), class5);
                                }
                            }
                        }
                        else {
                            Object[] arr_object3 = (Object[])object0;
                            for(int v4 = 0; v4 < arr_object3.length; ++v4) {
                                n0.v0(arr_object3[v4]);
                            }
                        }
                        n0.m();
                    }
                }
            }
        }
        m0.m();
    }

    public static final void O(V1.a a0, V1.b b0, E e0, l2.f f0) {
        i.e(a0, "<this>");
        i.e(b0, "from");
        i.e(e0, "scopeOwner");
        i.e(f0, "name");
        ((Q1.E)e0).m.b();
        i.d(f0.b(), "name.asString()");
    }

    public static final x P(x x0, ArrayList arrayList0) {
        P p0;
        x0.v0().size();
        arrayList0.size();
        ArrayList arrayList1 = new ArrayList(n1.o.u(arrayList0));
        for(Object object0: arrayList0) {
            H2.d d0 = (H2.d)object0;
            d0.getClass();
            x x1 = d0.b;
            x x2 = d0.c;
            D2.d.a.b(x1, x2);
            if(i.a(x1, x2)) {
                p0 = new P(x1);
            }
            else {
                int v = 1;
                Q q0 = d0.a;
                int v1 = 2;
                if(q0.B() != 2) {
                    if(!K1.i.E(x1) || q0.B() == 2) {
                        if(x2 != null) {
                            if(!K1.i.x(x2) || !x2.J0()) {
                                if(3 != q0.B()) {
                                    v = 3;
                                }
                                p0 = new P(v, x2);
                            }
                            else {
                                if(2 == q0.B()) {
                                    v1 = 1;
                                }
                                p0 = new P(v1, x1);
                            }
                            goto label_34;
                        }
                        K1.i.a(140);
                        throw null;
                    }
                    else {
                        if(3 != q0.B()) {
                            v = 3;
                        }
                        p0 = new P(v, x2);
                    }
                }
            }
        label_34:
            arrayList1.add(p0);
        }
        return C2.c.o(x0, arrayList1, null, 6);
    }

    public static final Z1.c Q(K0.c c0, c2.b b0) {
        i.e(c0, "<this>");
        i.e(b0, "annotationsOwner");
        return new Z1.c(c0, b0, false);
    }

    public static final Object R(Set set0, Enum enum0, Enum enum1, Enum enum2, boolean z) {
        Enum enum3;
        if(z) {
            if(set0.contains(enum0)) {
                enum3 = enum0;
            }
            else if(set0.contains(enum1)) {
                enum3 = enum1;
            }
            else {
                enum3 = null;
            }
            if(i.a(enum3, enum0) && i.a(enum2, enum1)) {
                return null;
            }
            return enum2 == null ? enum3 : enum2;
        }
        if(enum2 != null) {
            set0 = n1.l.b0(B.m(set0, enum2));
        }
        return n1.l.U(set0);
    }

    public static final N1.n S(f0 f00) {
        i.e(f00, "<this>");
        N1.n n0 = (N1.n)W1.o.d.get(f00);
        return n0 == null ? N1.o.f(f00) : n0;
    }

    public static final String T(String s) {
        i.e(s, "<this>");
        StringBuilder stringBuilder0 = new StringBuilder(s.length());
        int v = s.length();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = s.charAt(v1);
            stringBuilder0.append(((char)(65 > v2 || v2 >= 91 ? s.charAt(v1) : Character.toLowerCase(((char)v2)))));
        }
        String s1 = stringBuilder0.toString();
        i.d(s1, "builder.toString()");
        return s1;
    }

    public static ArrayList U(Throwable throwable0) {
        ArrayList arrayList0 = new ArrayList(3);
        arrayList0.add(throwable0.toString());
        arrayList0.add(throwable0.getClass().getSimpleName());
        arrayList0.add("Cause: " + throwable0.getCause() + ", Stacktrace: " + Log.getStackTraceString(throwable0));
        return arrayList0;
    }

    public static ArrayList V(Throwable throwable0) {
        ArrayList arrayList0 = new ArrayList(3);
        arrayList0.add(throwable0.toString());
        arrayList0.add(throwable0.getClass().getSimpleName());
        arrayList0.add("Cause: " + throwable0.getCause() + ", Stacktrace: " + Log.getStackTraceString(throwable0));
        return arrayList0;
    }

    public static final Object a(List list0, M.k k0, s1.b b0) {
        Iterator iterator0;
        z1.s s0;
        M.e e0;
        if(b0 instanceof M.e) {
            e0 = (M.e)b0;
            int v = e0.o;
            if((v & 0x80000000) == 0) {
                e0 = new M.e(b0);  // 初始化器: Ls1/b;-><init>(Lq1/d;)V
            }
            else {
                e0.o = v ^ 0x80000000;
            }
        }
        else {
            e0 = new M.e(b0);  // 初始化器: Ls1/b;-><init>(Lq1/d;)V
        }
        Object object0 = e0.n;
        r1.a a0 = r1.a.i;
        switch(e0.o) {
            case 0: {
                b.a.i0(object0);
                ArrayList arrayList0 = new ArrayList();
                g g0 = new g(list0, arrayList0, null);
                e0.l = arrayList0;
                e0.o = 1;
                if(k0.a(g0, e0) != a0) {
                    s0 = new z1.s();  // 初始化器: Ljava/lang/Object;-><init>()V
                    iterator0 = arrayList0.iterator();
                    break;
                }
                return a0;
            }
            case 1: {
                List list1 = (List)e0.l;
                b.a.i0(object0);
                s0 = new z1.s();  // 初始化器: Ljava/lang/Object;-><init>()V
                iterator0 = list1.iterator();
                break;
            }
            case 2: {
                iterator0 = e0.m;
                s0 = (z1.s)e0.l;
                try {
                    b.a.i0(object0);
                    break;
                }
                catch(Throwable throwable0) {
                    goto label_40;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            y1.b b1 = (y1.b)object1;
            try {
                e0.l = s0;
                e0.m = iterator0;
                e0.o = 2;
                if(b1.l(e0) != a0) {
                    continue;
                }
            }
            catch(Throwable throwable0) {
            label_40:
                Object object2 = s0.i;
                if(object2 == null) {
                    s0.i = throwable0;
                    continue;
                }
                C.g(((Throwable)object2), throwable0);
                continue;
            }
            return a0;
        }
        Throwable throwable1 = (Throwable)s0.i;
        if(throwable1 != null) {
            throw throwable1;
        }
        return m1.m.a;
    }

    // 去混淆评级： 低(20)
    public static final List b(Throwable throwable0) {
        return throwable0 instanceof N0.a ? n1.n.q(new Object[]{((N0.a)throwable0).i, ((N0.a)throwable0).j, ((N0.a)throwable0).k}) : n1.n.q(new String[]{throwable0.getClass().getSimpleName(), throwable0.toString(), "Cause: " + throwable0.getCause() + ", Stacktrace: " + Log.getStackTraceString(throwable0)});
    }

    public static final H2.a c(x x0) {
        H2.d d0;
        i.e(x0, "type");
        if(C2.c.j(x0)) {
            H2.a a0 = a.c(C2.c.k(x0));
            H2.a a1 = a.c(C2.c.y(x0));
            return new H2.a(C2.c.g(C2.d.j(C2.c.k(((x)a0.a)), C2.c.y(((x)a1.a))), x0), C2.c.g(C2.d.j(C2.c.k(((x)a0.b)), C2.c.y(((x)a1.b))), x0));
        }
        L l0 = x0.I0();
        if(x0.I0() instanceof p2.b) {
            i.c(l0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            O o0 = ((p2.b)l0).a();
            x x1 = o0.b();
            i.d(x1, "typeProjection.type");
            x x2 = Z.h(x1, x0.J0());
            switch(P.i.b(o0.a())) {
                case 1: {
                    C2.B b0 = b.a.u(x0).o();
                    i.d(b0, "type.builtIns.nullableAnyType");
                    return new H2.a(x2, b0);
                }
                case 2: {
                    return new H2.a(Z.h(b.a.u(x0).n(), x0.J0()), x2);
                }
                default: {
                    throw new AssertionError("Only nontrivial projections should have been captured, not: " + o0);
                }
            }
        }
        if(!x0.v0().isEmpty() && x0.v0().size() == l0.k().size()) {
            ArrayList arrayList0 = new ArrayList();
            ArrayList arrayList1 = new ArrayList();
            List list0 = x0.v0();
            List list1 = l0.k();
            i.d(list1, "typeConstructor.parameters");
            for(Object object0: n1.l.d0(list0, list1)) {
                O o1 = (O)((m1.f)object0).i;
                Q q0 = (Q)((m1.f)object0).j;
                i.d(q0, "typeParameter");
                int v = q0.B();
                if(v != 0) {
                    if(o1 != null) {
                        switch(P.i.b((o1.c() ? 3 : W.b(v, o1.a())))) {
                            case 0: {
                                x x3 = o1.b();
                                i.d(x3, "type");
                                x x4 = o1.b();
                                i.d(x4, "type");
                                d0 = new H2.d(q0, x3, x4);
                                break;
                            }
                            case 1: {
                                x x5 = o1.b();
                                i.d(x5, "type");
                                C2.B b1 = s2.d.e(q0).o();
                                i.d(b1, "typeParameter.builtIns.nullableAnyType");
                                d0 = new H2.d(q0, x5, b1);
                                break;
                            }
                            case 2: {
                                C2.B b2 = s2.d.e(q0).n();
                                x x6 = o1.b();
                                i.d(x6, "type");
                                d0 = new H2.d(q0, b2, x6);
                                break;
                            }
                            default: {
                                throw new p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
                            }
                        }
                        if(o1.c()) {
                            arrayList0.add(d0);
                            arrayList1.add(d0);
                            continue;
                        }
                        H2.a a2 = a.c(d0.b);
                        H2.a a3 = a.c(d0.c);
                        H2.d d1 = new H2.d(d0.a, ((x)a2.b), ((x)a3.a));
                        H2.d d2 = new H2.d(d0.a, ((x)a2.a), ((x)a3.b));
                        arrayList0.add(d1);
                        arrayList1.add(d2);
                        continue;
                    }
                    W.a(36);
                    throw null;
                }
                W.a(35);
                throw null;
            }
            if(!arrayList0.isEmpty()) {
                for(Object object1: arrayList0) {
                    ((H2.d)object1).getClass();
                    if(!D2.d.a.b(((H2.d)object1).b, ((H2.d)object1).c)) {
                        return new H2.a(b.a.u(x0).n(), a.P(x0, arrayList1));
                    }
                    if(false) {
                        break;
                    }
                }
            }
            return new H2.a(a.P(x0, arrayList0), a.P(x0, arrayList1));
        }
        return new H2.a(x0, x0);
    }

    public static final X2.p d(t t0) {
        i.e(t0, "<this>");
        return new X2.p(t0);
    }

    public static final String e(String s) {
        i.e(s, "<this>");
        if(s.length() == 0) {
            return s;
        }
        int v = s.charAt(0);
        if(97 <= v && v < 0x7B) {
            String s1 = s.substring(1);
            i.d(s1, "this as java.lang.String).substring(startIndex)");
            return Character.toUpperCase(((char)v)) + s1;
        }
        return s;
    }

    public static q2.f f(Class class0) {
        int v = 0;
        while(class0.isArray()) {
            ++v;
            class0 = class0.getComponentType();
            i.d(class0, "currentClass.componentType");
        }
        if(class0.isPrimitive()) {
            if(class0.equals(Void.TYPE)) {
                return new q2.f(b.j(K1.n.d.g()), v);
            }
            K1.k k0 = t2.c.b(class0.getName()).d();
            i.d(k0, "get(currentClass.name).primitiveType");
            return v <= 0 ? new q2.f(b.j(((c)((d)k0.k).getValue())), v) : new q2.f(b.j(((c)((d)k0.l).getValue())), v - 1);
        }
        b b0 = T1.d.a(class0);
        l2.e e0 = b0.b().i();
        b b1 = (b)M1.d.h.get(e0);
        if(b1 != null) {
            b0 = b1;
        }
        return new q2.f(b0, v);
    }

    public static final int g(int v) {
        d2.b.i(v, "<this>");
        switch(P.i.b(v)) {
            case 0: {
                return 3;
            }
            case 1: {
                return 1;
            }
            case 2: {
                return 2;
            }
            default: {
                throw new p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
            }
        }
    }

    public static R.t h(Context context0) {
        z2.d d0 = Build.VERSION.SDK_INT >= 28 ? new R.c(10) : new z2.d(10);  // 初始化器: Lz2/d;-><init>(I)V
        ProviderInfo providerInfo0 = null;
        PackageManager packageManager0 = context0.getPackageManager();
        C.m(packageManager0, "Package manager required to locate emoji font provider");
        for(Object object0: packageManager0.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0)) {
            ProviderInfo providerInfo1 = ((ResolveInfo)object0).providerInfo;
            if(providerInfo1 != null && (providerInfo1.applicationInfo != null && (providerInfo1.applicationInfo.flags & 1) == 1)) {
                providerInfo0 = providerInfo1;
                break;
            }
        }
        if(providerInfo0 == null) {
            return null;
        }
        try {
            String s = providerInfo0.authority;
            String s1 = providerInfo0.packageName;
            Signature[] arr_signature = d0.d(packageManager0, s1);
            ArrayList arrayList0 = new ArrayList();
            for(int v = 0; v < arr_signature.length; ++v) {
                arrayList0.add(arr_signature[v].toByteArray());
            }
            D.g g0 = new D.g(s, s1, "emojicompat-emoji-font", Collections.singletonList(arrayList0));
            return g0 == null ? null : new R.t(new R.s(context0, g0));
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            Log.wtf("emoji2.text.DefaultEmojiConfig", packageManager$NameNotFoundException0);
            return null;
        }
    }

    public static int i(byte[] arr_b, int v, com.google.protobuf.f f0) {
        int v1 = a.t(arr_b, v, f0);
        int v2 = f0.a;
        if(v2 < 0) {
            throw S.e();
        }
        if(v2 > arr_b.length - v1) {
            throw S.g();
        }
        if(v2 == 0) {
            f0.c = com.google.protobuf.k.j;
            return v1;
        }
        f0.c = com.google.protobuf.k.l(arr_b, v1, v2);
        return v1 + v2;
    }

    public static int j(byte[] arr_b, int v) {
        return (arr_b[v + 3] & 0xFF) << 24 | (arr_b[v] & 0xFF | (arr_b[v + 1] & 0xFF) << 8 | (arr_b[v + 2] & 0xFF) << 16);
    }

    public static long k(byte[] arr_b, int v) {
        return (((long)arr_b[v + 7]) & 0xFFL) << 56 | (((long)arr_b[v]) & 0xFFL | (((long)arr_b[v + 1]) & 0xFFL) << 8 | (((long)arr_b[v + 2]) & 0xFFL) << 16 | (((long)arr_b[v + 3]) & 0xFFL) << 24 | (((long)arr_b[v + 4]) & 0xFFL) << 0x20 | (((long)arr_b[v + 5]) & 0xFFL) << 40 | (((long)arr_b[v + 6]) & 0xFFL) << 0x30);
    }

    public static int l(t0 t00, byte[] arr_b, int v, int v1, int v2, com.google.protobuf.f f0) {
        Object object0 = t00.newInstance();
        int v3 = a.L(object0, t00, arr_b, v, v1, v2, f0);
        t00.c(object0);
        f0.c = object0;
        return v3;
    }

    public static int m(t0 t00, byte[] arr_b, int v, int v1, com.google.protobuf.f f0) {
        Object object0 = t00.newInstance();
        int v2 = a.M(object0, t00, arr_b, v, v1, f0);
        t00.c(object0);
        f0.c = object0;
        return v2;
    }

    public static int n(t0 t00, int v, byte[] arr_b, int v1, int v2, com.google.protobuf.O o0, com.google.protobuf.f f0) {
        int v3 = a.m(t00, arr_b, v1, v2, f0);
        o0.add(f0.c);
        while(v3 < v2) {
            int v4 = a.t(arr_b, v3, f0);
            if(v != f0.a) {
                break;
            }
            v3 = a.m(t00, arr_b, v4, v2, f0);
            o0.add(f0.c);
        }
        return v3;
    }

    public static int o(byte[] arr_b, int v, com.google.protobuf.f f0) {
        int v1 = a.t(arr_b, v, f0);
        int v2 = f0.a;
        if(v2 < 0) {
            throw S.e();
        }
        if(v2 == 0) {
            f0.c = "";
            return v1;
        }
        f0.c = new String(arr_b, v1, v2, com.google.protobuf.P.a);
        return v1 + v2;
    }

    public static int p(byte[] arr_b, int v, com.google.protobuf.f f0) {
        int v1 = a.t(arr_b, v, f0);
        int v2 = f0.a;
        if(v2 < 0) {
            throw S.e();
        }
        if(v2 == 0) {
            f0.c = "";
            return v1;
        }
        f0.c = G0.a.a(arr_b, v1, v2);
        return v1 + v2;
    }

    public static int q(int v, byte[] arr_b, int v1, int v2, w0 w00, com.google.protobuf.f f0) {
        if(v >>> 3 != 0) {
            switch(v & 7) {
                case 0: {
                    int v3 = a.v(arr_b, v1, f0);
                    w00.f(v, f0.b);
                    return v3;
                }
                case 1: {
                    w00.f(v, a.k(arr_b, v1));
                    return v1 + 8;
                }
                case 2: {
                    int v4 = a.t(arr_b, v1, f0);
                    int v5 = f0.a;
                    if(v5 < 0) {
                        throw S.e();
                    }
                    if(v5 > arr_b.length - v4) {
                        throw S.g();
                    }
                    if(v5 == 0) {
                        w00.f(v, com.google.protobuf.k.j);
                        return v4;
                    }
                    w00.f(v, com.google.protobuf.k.l(arr_b, v4, v5));
                    return v4 + v5;
                }
                case 3: {
                    w0 w01 = new w0();
                    int v6 = v & -8 | 4;
                    int v7 = 0;
                    while(v1 < v2) {
                        int v8 = a.t(arr_b, v1, f0);
                        v7 = f0.a;
                        if(v7 == v6) {
                            v1 = v8;
                            break;
                        }
                        v1 = a.q(v7, arr_b, v8, v2, w01, f0);
                    }
                    if(v1 > v2 || v7 != v6) {
                        throw S.f();
                    }
                    w00.f(v, w01);
                    return v1;
                }
                case 5: {
                    w00.f(v, a.j(arr_b, v1));
                    return v1 + 4;
                }
                default: {
                    throw S.a();
                }
            }
        }
        throw S.a();
    }

    public abstract String r(byte[] arg1, int arg2, int arg3);

    public static int s(int v, byte[] arr_b, int v1, com.google.protobuf.f f0) {
        int v2 = arr_b[v1];
        if(v2 >= 0) {
            f0.a = v & 0x7F | v2 << 7;
            return v1 + 1;
        }
        int v3 = v & 0x7F | (v2 & 0x7F) << 7;
        int v4 = arr_b[v1 + 1];
        if(v4 >= 0) {
            f0.a = v3 | v4 << 14;
            return v1 + 2;
        }
        int v5 = v3 | (v4 & 0x7F) << 14;
        int v6 = arr_b[v1 + 2];
        if(v6 >= 0) {
            f0.a = v5 | v6 << 21;
            return v1 + 3;
        }
        int v7 = v5 | (v6 & 0x7F) << 21;
        int v8 = v1 + 4;
        int v9 = arr_b[v1 + 3];
        if(v9 >= 0) {
            f0.a = v7 | v9 << 28;
            return v8;
        }
        while(arr_b[v8] < 0) {
            ++v8;
        }
        f0.a = v7 | (v9 & 0x7F) << 28;
        return v8 + 1;
    }

    public static int t(byte[] arr_b, int v, com.google.protobuf.f f0) {
        int v1 = arr_b[v];
        if(v1 >= 0) {
            f0.a = v1;
            return v + 1;
        }
        return a.s(v1, arr_b, v + 1, f0);
    }

    public static int u(int v, byte[] arr_b, int v1, int v2, com.google.protobuf.O o0, com.google.protobuf.f f0) {
        int v3 = a.t(arr_b, v1, f0);
        ((H)o0).k(f0.a);
        while(v3 < v2) {
            int v4 = a.t(arr_b, v3, f0);
            if(v != f0.a) {
                break;
            }
            v3 = a.t(arr_b, v4, f0);
            ((H)o0).k(f0.a);
        }
        return v3;
    }

    public static int v(byte[] arr_b, int v, com.google.protobuf.f f0) {
        long v1 = (long)arr_b[v];
        if(v1 >= 0L) {
            f0.b = v1;
            return v + 1;
        }
        int v2 = v + 2;
        int v3 = arr_b[v + 1];
        long v4 = v1 & 0x7FL | ((long)(v3 & 0x7F)) << 7;
        int v5 = 7;
        while(v3 < 0) {
            int v6 = arr_b[v2];
            v5 += 7;
            v4 |= ((long)(v6 & 0x7F)) << v5;
            v3 = v6;
            ++v2;
        }
        f0.b = v4;
        return v2;
    }

    public abstract int w(String arg1, byte[] arg2, int arg3, int arg4);

    public static O1.c x(O1.i i0, c c0) {
        i.e(c0, "fqName");
        for(Object object0: i0) {
            if(i.a(((O1.c)object0).a(), c0)) {
                return (O1.c)object0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public static e2.p y(C c0) {
        if(c0 instanceof k2.e) {
            i.e(((k2.e)c0).n, "name");
            i.e(((k2.e)c0).o, "desc");
            return new e2.p(((k2.e)c0).n + ((k2.e)c0).o);
        }
        if(!(c0 instanceof k2.d)) {
            throw new p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
        }
        i.e(((k2.d)c0).n, "name");
        i.e(((k2.d)c0).o, "desc");
        return new e2.p(((k2.d)c0).n + '#' + ((k2.d)c0).o);
    }

    public abstract Method z(Class arg1, Field arg2);
}

