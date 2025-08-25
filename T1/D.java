package T1;

import E1.c;
import H1.e;
import M2.h;
import M2.l;
import M2.r;
import N2.m;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import m1.f;
import n1.j;
import n1.n;
import n1.o;
import n1.u;
import n1.y;
import y1.a;
import y1.b;
import z1.i;
import z1.t;

public abstract class d {
    public static final List a;
    public static final Map b;
    public static final Map c;
    public static final Map d;

    static {
        int v = 0;
        List list0 = n.q(new c[]{t.a.b(Boolean.TYPE), t.a.b(Byte.TYPE), t.a.b(Character.TYPE), t.a.b(Double.TYPE), t.a.b(Float.TYPE), t.a.b(Integer.TYPE), t.a.b(Long.TYPE), t.a.b(Short.TYPE)});
        d.a = list0;
        ArrayList arrayList0 = new ArrayList(o.u(list0));
        for(Object object0: list0) {
            arrayList0.add(new f(j.n(((c)object0)), j.o(((c)object0))));
        }
        d.b = y.t(arrayList0);
        ArrayList arrayList1 = new ArrayList(o.u(d.a));
        for(Object object1: d.a) {
            arrayList1.add(new f(j.o(((c)object1)), j.n(((c)object1))));
        }
        d.c = y.t(arrayList1);
        List list1 = n.q(new Class[]{a.class, b.class, y1.c.class, y1.d.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class});
        ArrayList arrayList2 = new ArrayList(o.u(list1));
        for(Object object2: list1) {
            if(v >= 0) {
                arrayList2.add(new f(((Class)object2), v));
                ++v;
                continue;
            }
            n.t();
            throw null;
        }
        d.d = y.t(arrayList2);
    }

    public static final l2.b a(Class class0) {
        i.e(class0, "<this>");
        if(class0.isPrimitive()) {
            throw new IllegalArgumentException("Can\'t compute ClassId for primitive type: " + class0);
        }
        if(class0.isArray()) {
            throw new IllegalArgumentException("Can\'t compute ClassId for array type: " + class0);
        }
        if(class0.getEnclosingMethod() == null && class0.getEnclosingConstructor() == null && class0.getSimpleName().length() != 0) {
            Class class1 = class0.getDeclaringClass();
            if(class1 != null) {
                l2.b b0 = d.a(class1);
                return b0 == null ? l2.b.j(new l2.c(class0.getName())) : b0.d(l2.f.e(class0.getSimpleName()));
            }
            return l2.b.j(new l2.c(class0.getName()));
        }
        l2.c c0 = new l2.c(class0.getName());
        return new l2.b(c0.e(), l2.c.j(c0.f()), true);
    }

    public static final String b(Class class0) {
        i.e(class0, "<this>");
        if(class0.isPrimitive()) {
            switch(class0.getName()) {
                case "boolean": {
                    return "Z";
                }
                case "byte": {
                    return "B";
                }
                case "char": {
                    return "C";
                }
                case "double": {
                    return "D";
                }
                case "float": {
                    return "F";
                }
                case "int": {
                    return "I";
                }
                case "long": {
                    return "J";
                }
                case "short": {
                    return "S";
                }
                case "void": {
                    return "V";
                }
                default: {
                    throw new IllegalArgumentException("Unsupported primitive type: " + class0);
                }
            }
        }
        return class0.isArray() ? m.Z(class0.getName(), '.', '/') : "L" + m.Z(class0.getName(), '.', '/') + ';';
    }

    public static final List c(Type type0) {
        i.e(type0, "<this>");
        if(!(type0 instanceof ParameterizedType)) {
            return u.i;
        }
        if(((ParameterizedType)type0).getOwnerType() == null) {
            Type[] arr_type = ((ParameterizedType)type0).getActualTypeArguments();
            i.d(arr_type, "actualTypeArguments");
            return n1.i.N(arr_type);
        }
        return l.t0(new h(l.q0(type0, T1.c.k), T1.c.l, r.q));
    }

    public static final ClassLoader d(Class class0) {
        i.e(class0, "<this>");
        ClassLoader classLoader0 = class0.getClassLoader();
        if(classLoader0 == null) {
            classLoader0 = ClassLoader.getSystemClassLoader();
            i.d(classLoader0, "getSystemClassLoader()");
        }
        return classLoader0;
    }
}

