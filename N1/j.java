package n1;

import C2.x;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import j..util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import q1.d;
import s1.b;
import s3.h;
import u.c;
import u.f;
import u.g;
import v2.a;
import v2.m;
import v2.n;
import y.e;
import z1.i;
import z1.t;

public abstract class j {
    public j() {
        new ConcurrentHashMap();
    }

    public abstract boolean a(g arg1, c arg2);

    public abstract boolean b(g arg1, Object arg2, Object arg3);

    public abstract boolean c(g arg1, f arg2, f arg3);

    public static final void d(int v, int v1) {
        if(v > v1) {
            throw new IndexOutOfBoundsException("toIndex (" + v + ") is greater than size (" + v1 + ").");
        }
    }

    public static n e(String s, Collection collection0) {
        n n0;
        i.e(s, "message");
        i.e(collection0, "types");
        ArrayList arrayList0 = new ArrayList(o.u(collection0));
        for(Object object0: collection0) {
            arrayList0.add(((x)object0).s0());
        }
        L2.g g0 = h.w(arrayList0);
        switch(g0.i) {
            case 0: {
                n0 = m.b;
                break;
            }
            case 1: {
                n0 = (n)g0.get(0);
                break;
            }
            default: {
                n0 = new a(s, ((n[])g0.toArray(new n[0])));
            }
        }
        return g0.i <= 1 ? n0 : new v2.j(n0);
    }

    public abstract Typeface f(Context arg1, e arg2, Resources arg3, int arg4);

    public abstract Typeface g(Context arg1, D.m[] arg2, int arg3);

    public Typeface h(Context context0, List list0, int v) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface i(Context context0, InputStream inputStream0) {
        File file0 = n1.m.i(context0);
        if(file0 == null) {
            return null;
        }
        try {
            return n1.m.e(file0, inputStream0) ? Typeface.createFromFile(file0.getPath()) : null;
        }
        catch(RuntimeException unused_ex) {
            return null;
        }
        finally {
            file0.delete();
        }
    }

    public Typeface j(Context context0, Resources resources0, int v, String s, int v1) {
        File file0 = n1.m.i(context0);
        if(file0 == null) {
            return null;
        }
        try {
            return n1.m.d(file0, resources0, v) ? Typeface.createFromFile(file0.getPath()) : null;
        }
        catch(RuntimeException unused_ex) {
            return null;
        }
        finally {
            file0.delete();
        }
    }

    public D.m k(D.m[] arr_m, int v) {
        new Z.n(27);
        D.m m0 = null;
        int v1 = 0x7FFFFFFF;
        for(int v2 = 0; v2 < arr_m.length; ++v2) {
            D.m m1 = arr_m[v2];
            int v3 = Math.abs(m1.c - ((v & 1) == 0 ? 400 : 700)) * 2 + (m1.d == ((v & 2) != 0) ? 0 : 1);
            if(m0 == null || v1 > v3) {
                m0 = m1;
                v1 = v3;
            }
        }
        return m0;
    }

    public static final E1.c l(Annotation annotation0) {
        i.e(annotation0, "<this>");
        Class class0 = annotation0.annotationType();
        i.d(class0, "annotationType(...)");
        return j.p(class0);
    }

    public static final Class m(E1.c c0) {
        i.e(c0, "<this>");
        Class class0 = ((z1.c)c0).c();
        i.c(class0, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return class0;
    }

    public static final Class n(E1.c c0) {
        i.e(c0, "<this>");
        Class class0 = ((z1.c)c0).c();
        if(!class0.isPrimitive()) {
            return class0;
        }
        switch(class0.getName()) {
            case "boolean": {
                return Boolean.class;
            }
            case "byte": {
                return Byte.class;
            }
            case "char": {
                return Character.class;
            }
            case "double": {
                return Double.class;
            }
            case "float": {
                return Float.class;
            }
            case "int": {
                return Integer.class;
            }
            case "long": {
                return Long.class;
            }
            case "short": {
                return Short.class;
            }
            case "void": {
                return Void.class;
            }
            default: {
                return class0;
            }
        }
    }

    public static final Class o(E1.c c0) {
        i.e(c0, "<this>");
        Class class0 = ((z1.c)c0).c();
        if(class0.isPrimitive()) {
            return class0;
        }
        switch(class0.getName()) {
            case "java.lang.Boolean": {
                return Boolean.TYPE;
            }
            case "java.lang.Byte": {
                return Byte.TYPE;
            }
            case "java.lang.Character": {
                return Character.TYPE;
            }
            case "java.lang.Double": {
                return Double.TYPE;
            }
            case "java.lang.Float": {
                return Float.TYPE;
            }
            case "java.lang.Integer": {
                return Integer.TYPE;
            }
            case "java.lang.Long": {
                return Long.TYPE;
            }
            case "java.lang.Short": {
                return Short.TYPE;
            }
            case "java.lang.Void": {
                return Void.TYPE;
            }
            default: {
                return null;
            }
        }
    }

    public static final E1.c p(Class class0) {
        i.e(class0, "<this>");
        return t.a.b(class0);
    }

    public static d q(d d0) {
        i.e(d0, "<this>");
        b b0 = d0 instanceof b ? ((b)d0) : null;
        if(b0 != null) {
            d0 = b0.k;
            if(d0 == null) {
                q1.f f0 = (q1.f)b0.getContext().e(q1.e.i);
                d d1 = f0 == null ? b0 : new T2.h(((O2.t)f0), b0);
                b0.k = d1;
                return d1;
            }
        }
        return d0;
    }

    public abstract void r(f arg1, f arg2);

    public abstract void s(f arg1, Thread arg2);

    public static final String t(l2.f f0) {
        i.e(f0, "<this>");
        String s = f0.b();
        i.d(s, "asString()");
        if(!n2.m.a.contains(s)) {
            int v = 0;
            while(v < s.length()) {
                int v1 = s.charAt(v);
                if(!Character.isLetterOrDigit(((char)v1)) && v1 != 0x5F) {
                    goto label_13;
                }
                ++v;
            }
            String s1 = f0.b();
            i.d(s1, "asString()");
            return s1;
        }
    label_13:
        String s2 = f0.b();
        i.d(s2, "asString()");
        return "`" + s2 + '`';
    }

    public static final String u(List list0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        for(Object object0: list0) {
            if(stringBuilder0.length() > 0) {
                stringBuilder0.append(".");
            }
            stringBuilder0.append(j.t(((l2.f)object0)));
        }
        String s = stringBuilder0.toString();
        i.d(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    public static final String v(String s, String s1, String s2, String s3, String s4) {
        i.e(s, "lowerRendered");
        i.e(s1, "lowerPrefix");
        i.e(s2, "upperRendered");
        i.e(s3, "upperPrefix");
        i.e(s4, "foldedPrefix");
        if(N2.m.d0(s, s1) && N2.m.d0(s2, s3)) {
            String s5 = s.substring(s1.length());
            i.d(s5, "this as java.lang.String).substring(startIndex)");
            String s6 = s2.substring(s3.length());
            i.d(s6, "this as java.lang.String).substring(startIndex)");
            String s7 = s4 + s5;
            if(s5.equals(s6)) {
                return s7;
            }
            return j.w(s5, s6) ? s7 + '!' : null;
        }
        return null;
    }

    public static final boolean w(String s, String s1) {
        i.e(s, "lower");
        i.e(s1, "upper");
        return s.equals(N2.m.a0(s1, "?", "")) || N2.m.P(s1, "?", false) && i.a((s + "?"), s1) || i.a(("(" + s + ")?"), s1);
    }
}

