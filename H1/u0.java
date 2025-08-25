package H1;

import C2.x;
import E1.c;
import E1.e;
import E1.f;
import E1.p;
import E1.r;
import L0.a;
import N1.t;
import Q1.B;
import Q1.N;
import T2.j;
import g2.y;
import j..util.concurrent.ConcurrentHashMap;
import java.io.ByteArrayInputStream;
import java.util.List;
import k2.h;
import kotlin.Metadata;
import y1.b;
import z1.g;
import z1.i;
import z1.k;
import z1.l;
import z1.n;
import z1.u;

public class u0 extends u {
    @Override  // z1.u
    public final f a(g g0) {
        D d0 = u0.i(g0);
        String s = g0.getName();
        String s1 = g0.f();
        i.e(d0, "container");
        i.e(s, "name");
        i.e(s1, "signature");
        return new F(d0, s, s1, null, g0.j);
    }

    @Override  // z1.u
    public final c b(Class class0) {
        return H1.c.a(class0);
    }

    @Override  // z1.u
    public final e c(Class class0, String s) {
        i.e(class0, "jClass");
        a a0 = H1.c.b;
        a0.getClass();
        ConcurrentHashMap concurrentHashMap0 = (ConcurrentHashMap)a0.k;
        Object object0 = concurrentHashMap0.get(class0);
        if(object0 == null) {
            object0 = ((b)(((k)a0.j))).l(class0);
            Object object1 = concurrentHashMap0.putIfAbsent(class0, object0);
            if(object1 != null) {
                object0 = object1;
            }
        }
        return (e)object0;
    }

    @Override  // z1.u
    public final E1.i d(l l0) {
        return new J(u0.i(l0), l0.l, l0.m, l0.j);
    }

    @Override  // z1.u
    public final p e(j j0) {
        return new X(u0.i(j0), j0.l, j0.m, j0.j);
    }

    @Override  // z1.u
    public final r f(n n0) {
        return new a0(u0.i(n0), n0.l, n0.m, n0.j);
    }

    @Override  // z1.u
    public final String g(z1.f f0) {
        Metadata metadata0 = (Metadata)f0.getClass().getAnnotation(Metadata.class);
        F f1 = null;
        if(metadata0 != null) {
            String[] arr_s = metadata0.d1();
            if(arr_s.length == 0) {
                arr_s = null;
            }
            if(arr_s != null) {
                String[] arr_s1 = metadata0.d2();
                i.e(arr_s1, "strings");
                ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(k2.a.a(arr_s));
                k2.g g0 = h.g(byteArrayInputStream0, arr_s1);
                y.D.getClass();
                m2.e e0 = new m2.e(byteArrayInputStream0);
                m2.a a0 = (m2.a)y.D.a(e0, h.a);
                boolean z = false;
                try {
                    e0.a(0);
                }
                catch(m2.r r0) {
                    r0.i = a0;
                    throw r0;
                }
                m2.b.b(a0);
                int[] arr_v = metadata0.mv();
                if((metadata0.xi() & 8) != 0) {
                    z = true;
                }
                k2.f f2 = new k2.f(arr_v, z);
                Class class0 = f0.getClass();
                g2.X x0 = ((y)a0).x;
                i.d(x0, "proto.typeTable");
                N n0 = (N)y0.f(class0, ((y)a0), g0, new B(x0), f2, G1.a.q);
                f1 = new F(d.j, n0);
            }
        }
        if(f1 != null) {
            F f3 = y0.b(f1);
            if(f3 != null) {
                t t0 = f3.s();
                StringBuilder stringBuilder0 = new StringBuilder();
                v0.a(t0, stringBuilder0);
                List list0 = t0.y0();
                i.d(list0, "invoke.valueParameters");
                n1.l.J(list0, stringBuilder0, ", ", "(", ")", H1.b.r, 0x30);
                stringBuilder0.append(" -> ");
                x x1 = t0.o();
                i.b(x1);
                stringBuilder0.append(v0.d(x1));
                String s = stringBuilder0.toString();
                i.d(s, "StringBuilder().apply(builderAction).toString()");
                return s;
            }
        }
        return super.g(f0);
    }

    @Override  // z1.u
    public final String h(k k0) {
        return this.g(k0);
    }

    public static D i(z1.b b0) {
        e e0 = b0.c();
        return e0 instanceof D ? ((D)e0) : d.j;
    }
}

