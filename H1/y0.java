package H1;

import C2.O;
import C2.x;
import E1.b;
import K1.n;
import M1.d;
import N1.N;
import O1.a;
import O2.p;
import Q1.B;
import Q1.w;
import T1.e;
import g2.G;
import g2.y;
import i2.f;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import l2.c;
import m2.l;
import n1.j;
import n1.m;
import q2.q;
import q2.r;
import q2.t;
import s3.h;
import y2.k;
import z1.g;
import z1.i;
import z1.o;
import z1.v;

public abstract class y0 {
    public static final c a;

    static {
        y0.a = new c("kotlin.jvm.JvmStatic");
    }

    public static final s a(b b0) {
        s s0 = b0 instanceof s ? ((s)b0) : null;
        if(s0 == null) {
            s s1 = y0.b(b0);
            return s1 != null ? s1 : y0.c(b0);
        }
        return s0;
    }

    public static final F b(Object object0) {
        b b0;
        F f0 = object0 instanceof F ? ((F)object0) : null;
        if(f0 == null) {
            g g0 = object0 instanceof g ? ((g)object0) : null;
            if(g0 == null) {
                b0 = null;
            }
            else {
                b0 = g0.i;
                if(b0 == null) {
                    b0 = g0.a();
                    g0.i = b0;
                    return b0 instanceof F ? ((F)b0) : null;
                }
            }
            return b0 instanceof F ? ((F)b0) : null;
        }
        return f0;
    }

    public static final k0 c(Object object0) {
        k0 k00 = object0 instanceof k0 ? ((k0)object0) : null;
        if(k00 == null) {
            o o0 = object0 instanceof o ? ((o)object0) : null;
            b b0 = o0 == null ? null : o0.h();
            return b0 instanceof k0 ? ((k0)b0) : null;
        }
        return k00;
    }

    public static final ArrayList d(a a0) {
        List list0;
        Annotation annotation0;
        i.e(a0, "<this>");
        O1.i i0 = a0.s();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: i0) {
            O1.c c0 = (O1.c)object0;
            N n0 = c0.n();
            if(n0 instanceof S1.a) {
                annotation0 = ((S1.a)n0).i;
            }
            else if(n0 instanceof S1.g) {
                T1.s s0 = ((S1.g)n0).i;
                e e0 = s0 instanceof e ? ((e)s0) : null;
                annotation0 = e0 == null ? null : e0.a;
            }
            else {
                annotation0 = y0.i(c0);
            }
            if(annotation0 != null) {
                arrayList0.add(annotation0);
            }
        }
        if(!arrayList0.isEmpty()) {
            for(Object object1: arrayList0) {
                if(j.m(j.l(((Annotation)object1))).getSimpleName().equals("Container")) {
                    ArrayList arrayList1 = new ArrayList();
                    for(Object object2: arrayList0) {
                        Annotation annotation1 = (Annotation)object2;
                        Class class0 = j.m(j.l(annotation1));
                        if(!class0.getSimpleName().equals("Container") || class0.getAnnotation(v.class) == null) {
                            list0 = m.j(annotation1);
                        }
                        else {
                            Object object3 = class0.getDeclaredMethod("value").invoke(annotation1);
                            i.c(object3, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                            list0 = n1.i.x(((Annotation[])object3));
                        }
                        n1.s.w(list0, arrayList1);
                    }
                    return arrayList1;
                }
                if(false) {
                    break;
                }
            }
        }
        return arrayList0;
    }

    public static final Object e(Type type0) {
        i.e(type0, "type");
        if(type0 instanceof Class && ((Class)type0).isPrimitive()) {
            if(type0.equals(Boolean.TYPE)) {
                return false;
            }
            if(type0.equals(Character.TYPE)) {
                return Character.valueOf('\u0000');
            }
            if(type0.equals(Byte.TYPE)) {
                return (byte)0;
            }
            if(type0.equals(Short.TYPE)) {
                return (short)0;
            }
            if(type0.equals(Integer.TYPE)) {
                return 0;
            }
            if(type0.equals(Float.TYPE)) {
                return 0.0f;
            }
            if(type0.equals(Long.TYPE)) {
                return 0L;
            }
            if(type0.equals(Double.TYPE)) {
                return 0.0;
            }
            if(type0.equals(Void.TYPE)) {
                throw new IllegalStateException("Parameter with void type is illegal");
            }
            throw new UnsupportedOperationException("Unknown primitive: " + type0);
        }
        return null;
    }

    public static final N1.b f(Class class0, l l0, f f0, B b0, i2.a a0, y1.c c0) {
        List list0;
        i.e(class0, "moduleAnchor");
        i.e(l0, "proto");
        i.e(f0, "nameResolver");
        i.e(a0, "metadataVersion");
        S1.f f1 = q0.a(class0);
        if(l0 instanceof y) {
            list0 = ((y)l0).q;
        }
        else if(l0 instanceof G) {
            list0 = ((G)l0).q;
        }
        else {
            throw new IllegalStateException(("Unsupported message: " + l0).toString());
        }
        i.d(list0, "typeParameters");
        return (N1.b)c0.k(new y2.s(new k(f1.a, f0, f1.a.b, b0, i2.g.a, a0, null, null, list0)), l0);
    }

    public static final w g(N1.c c0) {
        i.e(c0, "<this>");
        if(c0.F() != null) {
            N1.j j0 = c0.l();
            i.c(j0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            return ((N1.e)j0).G0();
        }
        return null;
    }

    public static final Class h(ClassLoader classLoader0, l2.b b0, int v) {
        l2.e e0 = b0.b().i();
        i.d(e0, "kotlinClassId.asSingleFqName().toUnsafe()");
        l2.b b1 = d.f(e0);
        if(b1 != null) {
            b0 = b1;
        }
        String s = b0.g().b();
        String s1 = b0.h().b();
        if(s.equals("kotlin")) {
            switch(s1) {
                case "Array": {
                    return Object[].class;
                }
                case "BooleanArray": {
                    return boolean[].class;
                }
                case "ByteArray": {
                    return byte[].class;
                }
                case "CharArray": {
                    return char[].class;
                }
                case "DoubleArray": {
                    return double[].class;
                }
                case "FloatArray": {
                    return float[].class;
                }
                case "IntArray": {
                    return int[].class;
                }
                case "LongArray": {
                    return long[].class;
                }
                case "ShortArray": {
                    return short[].class;
                }
            }
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        if(v > 0) {
            for(int v1 = 0; v1 < v; ++v1) {
                stringBuilder0.append("[");
            }
            stringBuilder0.append("L");
        }
        if(s.length() > 0) {
            stringBuilder0.append(s + ".");
        }
        stringBuilder0.append(N2.m.Z(s1, '.', '$'));
        if(v > 0) {
            stringBuilder0.append(";");
        }
        String s2 = stringBuilder0.toString();
        i.d(s2, "StringBuilder().apply(builderAction).toString()");
        return b.a.m0(s2, classLoader0);
    }

    public static final Annotation i(O1.c c0) {
        N1.e e0 = s2.d.d(c0);
        Class class0 = e0 == null ? null : y0.j(e0);
        if(class0 == null) {
            class0 = null;
        }
        if(class0 == null) {
            return null;
        }
        Set set0 = c0.b().entrySet();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: set0) {
            l2.f f0 = (l2.f)((Map.Entry)object0).getKey();
            q2.g g0 = (q2.g)((Map.Entry)object0).getValue();
            ClassLoader classLoader0 = class0.getClassLoader();
            i.d(classLoader0, "annotationClass.classLoader");
            Object object1 = y0.k(g0, classLoader0);
            m1.f f1 = object1 == null ? null : new m1.f(f0.b(), object1);
            if(f1 != null) {
                arrayList0.add(f1);
            }
        }
        Map map0 = n1.y.t(arrayList0);
        Set set1 = map0.keySet();
        ArrayList arrayList1 = new ArrayList(n1.o.u(set1));
        for(Object object2: set1) {
            arrayList1.add(class0.getDeclaredMethod(((String)object2)));
        }
        return (Annotation)h.l(class0, map0, arrayList1);
    }

    public static final Class j(N1.e e0) {
        i.e(e0, "<this>");
        N n0 = e0.n();
        i.d(n0, "source");
        if(n0 instanceof e2.o) {
            return ((e2.o)n0).i.a;
        }
        if(n0 instanceof S1.g) {
            i.c(((S1.g)n0).i, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((T1.o)((S1.g)n0).i).a;
        }
        l2.b b0 = s2.d.f(e0);
        return b0 == null ? null : y0.h(T1.d.d(e0.getClass()), b0, 0);
    }

    public static final Object k(q2.g g0, ClassLoader classLoader0) {
        int v = 0;
        boolean z = true;
        if(g0 instanceof q2.a) {
            return y0.i(((O1.c)((q2.a)g0).a));
        }
        if(g0 instanceof q2.b) {
            q2.w w0 = ((q2.b)g0) instanceof q2.w ? ((q2.w)(((q2.b)g0))) : null;
            if(w0 == null) {
                return null;
            }
            x x0 = w0.c;
            if(x0 == null) {
                return null;
            }
            ArrayList arrayList0 = new ArrayList(n1.o.u(((Iterable)((q2.b)g0).a)));
            for(Object object0: ((Iterable)((q2.b)g0).a)) {
                arrayList0.add(y0.k(((q2.g)object0), classLoader0));
            }
            N1.g g1 = x0.I0().i();
            K1.k k0 = g1 == null ? null : K1.i.r(g1);
            int v1 = k0 == null ? -1 : x0.a[k0.ordinal()];
            Object object1 = ((q2.b)g0).a;
            switch(v1) {
                case -1: {
                    if(!K1.i.y(x0)) {
                        throw new IllegalStateException(("Not an array type: " + x0).toString());
                    }
                    x x1 = ((O)n1.l.T(x0.v0())).b();
                    i.d(x1, "type.arguments.single().type");
                    N1.g g2 = x1.I0().i();
                    N1.e e0 = g2 instanceof N1.e ? ((N1.e)g2) : null;
                    if(e0 == null) {
                        throw new IllegalStateException(("Not a class type: " + x1).toString());
                    }
                    if(K1.i.G(x1)) {
                        int v10 = ((List)object1).size();
                        String[] arr_s = new String[v10];
                        while(v < v10) {
                            Object object10 = arrayList0.get(v);
                            i.c(object10, "null cannot be cast to non-null type kotlin.String");
                            arr_s[v] = object10;
                            ++v;
                        }
                        return arr_s;
                    }
                    if(K1.i.b(e0, n.P)) {
                        int v11 = ((List)object1).size();
                        Class[] arr_class = new Class[v11];
                        while(v < v11) {
                            Object object11 = arrayList0.get(v);
                            i.c(object11, "null cannot be cast to non-null type java.lang.Class<*>");
                            arr_class[v] = object11;
                            ++v;
                        }
                        return arr_class;
                    }
                    l2.b b0 = s2.d.f(e0);
                    if(b0 == null) {
                        return null;
                    }
                    Class class0 = y0.h(classLoader0, b0, 0);
                    if(class0 == null) {
                        return null;
                    }
                    Object object12 = Array.newInstance(class0, ((List)object1).size());
                    i.c(object12, "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>");
                    int v12 = arrayList0.size();
                    while(v < v12) {
                        ((Object[])object12)[v] = arrayList0.get(v);
                        ++v;
                    }
                    return (Object[])object12;
                }
                case 1: {
                    int v2 = ((List)object1).size();
                    boolean[] arr_z = new boolean[v2];
                    while(v < v2) {
                        Object object2 = arrayList0.get(v);
                        i.c(object2, "null cannot be cast to non-null type kotlin.Boolean");
                        arr_z[v] = ((Boolean)object2).booleanValue();
                        ++v;
                    }
                    return arr_z;
                }
                case 2: {
                    int v3 = ((List)object1).size();
                    char[] arr_c = new char[v3];
                    while(v < v3) {
                        Object object3 = arrayList0.get(v);
                        i.c(object3, "null cannot be cast to non-null type kotlin.Char");
                        arr_c[v] = ((Character)object3).charValue();
                        ++v;
                    }
                    return arr_c;
                }
                case 3: {
                    int v4 = ((List)object1).size();
                    byte[] arr_b = new byte[v4];
                    while(v < v4) {
                        Object object4 = arrayList0.get(v);
                        i.c(object4, "null cannot be cast to non-null type kotlin.Byte");
                        arr_b[v] = (byte)(((Byte)object4));
                        ++v;
                    }
                    return arr_b;
                }
                case 4: {
                    int v5 = ((List)object1).size();
                    short[] arr_v = new short[v5];
                    while(v < v5) {
                        Object object5 = arrayList0.get(v);
                        i.c(object5, "null cannot be cast to non-null type kotlin.Short");
                        arr_v[v] = (short)(((Short)object5));
                        ++v;
                    }
                    return arr_v;
                }
                case 5: {
                    int v6 = ((List)object1).size();
                    int[] arr_v1 = new int[v6];
                    while(v < v6) {
                        Object object6 = arrayList0.get(v);
                        i.c(object6, "null cannot be cast to non-null type kotlin.Int");
                        arr_v1[v] = (int)(((Integer)object6));
                        ++v;
                    }
                    return arr_v1;
                }
                case 6: {
                    int v7 = ((List)object1).size();
                    float[] arr_f = new float[v7];
                    while(v < v7) {
                        Object object7 = arrayList0.get(v);
                        i.c(object7, "null cannot be cast to non-null type kotlin.Float");
                        arr_f[v] = (float)(((Float)object7));
                        ++v;
                    }
                    return arr_f;
                }
                case 7: {
                    int v8 = ((List)object1).size();
                    long[] arr_v2 = new long[v8];
                    while(v < v8) {
                        Object object8 = arrayList0.get(v);
                        i.c(object8, "null cannot be cast to non-null type kotlin.Long");
                        arr_v2[v] = (long)(((Long)object8));
                        ++v;
                    }
                    return arr_v2;
                }
                case 8: {
                    int v9 = ((List)object1).size();
                    double[] arr_f1 = new double[v9];
                    while(v < v9) {
                        Object object9 = arrayList0.get(v);
                        i.c(object9, "null cannot be cast to non-null type kotlin.Double");
                        arr_f1[v] = (double)(((Double)object9));
                        ++v;
                    }
                    return arr_f1;
                }
                default: {
                    throw new p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
                }
            }
        }
        if(g0 instanceof q2.i) {
            l2.f f0 = (l2.f)((m1.f)((q2.i)g0).a).j;
            Class class1 = y0.h(classLoader0, ((l2.b)((m1.f)((q2.i)g0).a).i), 0);
            return class1 == null ? null : Enum.valueOf(class1, f0.b());
        }
        if(g0 instanceof r) {
            q q0 = (q)((r)g0).a;
            if(q0 instanceof q2.p) {
                return y0.h(classLoader0, ((q2.p)q0).a.a, ((q2.p)q0).a.b);
            }
            if(!(q0 instanceof q2.o)) {
                throw new p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
            }
            N1.g g3 = ((q2.o)q0).a.I0().i();
            N1.e e1 = g3 instanceof N1.e ? ((N1.e)g3) : null;
            return e1 != null ? y0.j(e1) : null;
        }
        if(!(g0 instanceof q2.j)) {
            z = g0 instanceof t;
        }
        return z ? null : g0.b();
    }
}

