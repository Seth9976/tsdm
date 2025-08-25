package e2;

import C2.B;
import C2.d;
import C2.x;
import E2.h;
import O2.p;
import b2.f;
import g2.Q;
import j2.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import t2.c;
import y2.m;
import z1.i;

public final class g implements m {
    public static final g b;
    public static final g c;
    public static final g d;

    static {
        g.b = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        g.c = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        g.d = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // y2.m
    public x a(Q q0, String s, B b0, B b1) {
        i.e(q0, "proto");
        i.e(s, "flexibleId");
        i.e(b0, "lowerBound");
        i.e(b1, "upperBound");
        if(!s.equals("kotlin.jvm.PlatformType")) {
            return E2.i.c(h.u, new String[]{s, b0.toString(), b1.toString()});
        }
        return q0.j(k.g) ? new f(b0, b1) : d.j(b0, b1);
    }

    public static String[] b(String[] arr_s) {
        ArrayList arrayList0 = new ArrayList(arr_s.length);
        for(int v = 0; v < arr_s.length; ++v) {
            arrayList0.add("<init>(" + arr_s[v] + ")V");
        }
        return (String[])arrayList0.toArray(new String[0]);
    }

    public static l c(String s) {
        c c0;
        i.e(s, "representation");
        int v = s.charAt(0);
        c[] arr_c = c.values();
        for(int v1 = 0; true; ++v1) {
            c0 = null;
            if(v1 >= arr_c.length) {
                break;
            }
            c c1 = arr_c[v1];
            if(c1.c().charAt(0) == v) {
                c0 = c1;
                break;
            }
        }
        if(c0 != null) {
            return new e2.k(c0);
        }
        switch(v) {
            case 76: {
                if(s.length() > 0) {
                    s.charAt(N2.m.Q(s));
                }
                break;
            }
            case 86: {
                return new e2.k(null);
            }
            case 91: {
                String s1 = s.substring(1);
                i.d(s1, "this as java.lang.String).substring(startIndex)");
                return new e2.i(g.c(s1));
            }
        }
        String s2 = s.substring(1, s.length() - 1);
        i.d(s2, "this as java.lang.String…ing(startIndex, endIndex)");
        return new j(s2);
    }

    public static j d(String s) {
        i.e(s, "internalName");
        return new j(s);
    }

    public static LinkedHashSet e(String s, String[] arr_s) {
        i.e(s, "internalName");
        i.e(arr_s, "signatures");
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        for(int v = 0; v < arr_s.length; ++v) {
            linkedHashSet0.add(s + '.' + arr_s[v]);
        }
        return linkedHashSet0;
    }

    public static LinkedHashSet f(String s, String[] arr_s) {
        i.e(arr_s, "signatures");
        return g.e(("java/lang/" + s), ((String[])Arrays.copyOf(arr_s, arr_s.length)));
    }

    public static LinkedHashSet g(String s, String[] arr_s) {
        return g.e(("java/util/" + s), ((String[])Arrays.copyOf(arr_s, arr_s.length)));
    }

    public static String h(l l0) {
        i.e(l0, "type");
        if(l0 instanceof e2.i) {
            return "[" + g.h(((e2.i)l0).i);
        }
        if(l0 instanceof e2.k) {
            c c0 = ((e2.k)l0).i;
            if(c0 != null) {
                String s = c0.c();
                return s == null ? "V" : s;
            }
            return "V";
        }
        if(!(l0 instanceof j)) {
            throw new p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
        }
        return "L" + ((j)l0).i + ';';
    }
}

