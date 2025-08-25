package k2;

import Q1.B;
import b.a;
import g2.C;
import g2.G;
import g2.Q;
import g2.Z;
import g2.j;
import g2.l;
import g2.y;
import i2.f;
import j2.b;
import j2.c;
import j2.k;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import m2.r;
import n1.n;
import n1.o;
import z1.i;

public final class h {
    public static final m2.h a;

    static {
        m2.h h0 = new m2.h();
        h0.a(k.a);
        h0.a(k.b);
        h0.a(k.c);
        h0.a(k.d);
        h0.a(k.e);
        h0.a(k.f);
        h0.a(k.g);
        h0.a(k.h);
        h0.a(k.i);
        h0.a(k.j);
        h0.a(k.k);
        h0.a(k.l);
        h0.a(k.m);
        h0.a(k.n);
        h.a = h0;
    }

    public static e a(l l0, f f0, B b0) {
        i.e(l0, "proto");
        i.e(f0, "nameResolver");
        i.e(b0, "typeTable");
        i.d(k.a, "constructorSignature");
        c c0 = (c)a.z(l0, k.a);
        String s = c0 == null || (c0.j & 1) != 1 ? "<init>" : f0.p(c0.k);
        if(c0 != null && (c0.j & 2) == 2) {
            return new e(s, f0.p(c0.l));
        }
        List list0 = l0.m;
        i.d(list0, "proto.valueParameterList");
        ArrayList arrayList0 = new ArrayList(o.u(list0));
        for(Object object0: list0) {
            i.d(((Z)object0), "it");
            String s1 = h.e(s3.h.K(((Z)object0), b0), f0);
            if(s1 == null) {
                return null;
            }
            arrayList0.add(s1);
        }
        return new e(s, n1.l.K(arrayList0, "", "(", ")V", null, 56));
    }

    public static d b(G g0, f f0, B b0, boolean z) {
        String s;
        i.e(g0, "proto");
        i.e(f0, "nameResolver");
        i.e(b0, "typeTable");
        i.d(k.d, "propertySignature");
        j2.e e0 = (j2.e)a.z(g0, k.d);
        if(e0 != null) {
            b b1 = (e0.j & 1) == 1 ? e0.k : null;
            if(b1 != null || !z) {
                int v = b1 == null || (b1.j & 1) != 1 ? g0.n : b1.k;
                if(b1 != null && (b1.j & 2) == 2) {
                    s = f0.p(b1.l);
                    return new d(f0.p(v), s);
                }
                s = h.e(s3.h.F(g0, b0), f0);
                return s == null ? null : new d(f0.p(v), s);
            }
        }
        return null;
    }

    public static e c(y y0, f f0, B b0) {
        String s;
        i.e(y0, "proto");
        i.e(f0, "nameResolver");
        i.e(b0, "typeTable");
        i.d(k.b, "methodSignature");
        c c0 = (c)a.z(y0, k.b);
        int v = c0 == null || (c0.j & 1) != 1 ? y0.n : c0.k;
        if(c0 != null && (c0.j & 2) == 2) {
            s = f0.p(c0.l);
            return new e(f0.p(v), s);
        }
        List list0 = n.r(s3.h.B(y0, b0));
        List list1 = y0.w;
        i.d(list1, "proto.valueParameterList");
        ArrayList arrayList0 = new ArrayList(o.u(list1));
        for(Object object0: list1) {
            i.d(((Z)object0), "it");
            arrayList0.add(s3.h.K(((Z)object0), b0));
        }
        ArrayList arrayList1 = n1.l.Q(arrayList0, list0);
        ArrayList arrayList2 = new ArrayList(o.u(arrayList1));
        for(Object object1: arrayList1) {
            String s1 = h.e(((Q)object1), f0);
            if(s1 == null) {
                return null;
            }
            arrayList2.add(s1);
        }
        String s2 = h.e(s3.h.E(y0, b0), f0);
        if(s2 == null) {
            return null;
        }
        s = d2.b.f(new StringBuilder(), n1.l.K(arrayList2, "", "(", ")", null, 56), s2);
        return new e(f0.p(v), s);
    }

    public static final boolean d(G g0) {
        i.e(g0, "proto");
        Object object0 = g0.i(k.e);
        i.d(object0, "proto.getExtension(JvmProtoBuf.flags)");
        return k2.c.a.c(((Number)object0).intValue()).booleanValue();
    }

    // 去混淆评级： 低(20)
    public static String e(Q q0, f f0) {
        return q0.n() ? k2.b.b(f0.u0(q0.q)) : null;
    }

    public static final m1.f f(String[] arr_s, String[] arr_s1) {
        i.e(arr_s1, "strings");
        ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(k2.a.a(arr_s));
        g g0 = h.g(byteArrayInputStream0, arr_s1);
        j.S.getClass();
        m2.e e0 = new m2.e(byteArrayInputStream0);
        m2.a a0 = (m2.a)j.S.a(e0, h.a);
        try {
            e0.a(0);
        }
        catch(r r0) {
            r0.i = a0;
            throw r0;
        }
        m2.b.b(a0);
        return new m1.f(g0, ((j)a0));
    }

    public static g g(ByteArrayInputStream byteArrayInputStream0, String[] arr_s) {
        j2.j j0 = (j2.j)j2.j.p.c(byteArrayInputStream0, h.a);
        i.d(j0, "parseDelimitedFrom(this, EXTENSION_REGISTRY)");
        return new g(j0, arr_s);
    }

    public static final m1.f h(String[] arr_s, String[] arr_s1) {
        i.e(arr_s, "data");
        i.e(arr_s1, "strings");
        ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(k2.a.a(arr_s));
        g g0 = h.g(byteArrayInputStream0, arr_s1);
        C.t.getClass();
        m2.e e0 = new m2.e(byteArrayInputStream0);
        m2.a a0 = (m2.a)C.t.a(e0, h.a);
        try {
            e0.a(0);
        }
        catch(r r0) {
            r0.i = a0;
            throw r0;
        }
        m2.b.b(a0);
        return new m1.f(g0, ((C)a0));
    }
}

