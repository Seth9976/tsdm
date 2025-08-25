package e2;

import A2.w;
import N1.E;
import S1.c;
import T1.d;
import f2.a;
import f2.b;
import g2.C;
import g2.j;
import java.util.Set;
import k2.g;
import k2.h;
import m2.r;
import n1.B;
import y2.i;
import y2.n;

public final class f {
    public i a;
    public static final Set b;
    public static final Set c;
    public static final k2.f d;
    public static final k2.f e;

    static {
        f.b = B.p(a.l);
        f.c = n1.i.O(new a[]{a.m, a.p});
        new k2.f(new int[]{1, 1, 2}, false);
        f.d = new k2.f(new int[]{1, 1, 11}, false);
        f.e = new k2.f(new int[]{1, 1, 13}, false);
    }

    public final w a(E e0, c c0) {
        m1.f f1;
        z1.i.e(e0, "descriptor");
        z1.i.e(c0, "kotlinClass");
        b b0 = c0.b;
        String[] arr_s = b0.c == null ? b0.d : b0.c;
        if(arr_s == null || !f.c.contains(b0.a)) {
            arr_s = null;
        }
        if(arr_s != null) {
            k2.f f0 = b0.b;
            String[] arr_s1 = b0.e;
            if(arr_s1 != null) {
                try {
                    try {
                        f1 = h.h(arr_s, arr_s1);
                    }
                    catch(r r0) {
                        throw new IllegalStateException("Could not read data from " + c0.a(), r0);
                    }
                }
                catch(Throwable throwable0) {
                    this.c().c.getClass();
                    z1.i.e(this.c().c, "<this>");
                    if(f0.b(k2.f.g)) {
                        throw throwable0;
                    }
                    f1 = null;
                }
                if(f1 != null) {
                    this.d(c0);
                    this.e(c0);
                    int v = this.b(c0);
                    e2.h h0 = new e2.h(c0, ((C)f1.j), ((g)f1.i), v);
                    i i0 = this.c();
                    return new w(e0, ((C)f1.j), ((g)f1.i), f0, h0, i0, "scope for " + h0 + " in " + e0, e.j);
                }
            }
        }
        return null;
    }

    public final int b(c c0) {
        this.c().c.getClass();
        int v = c0.b.g;
        if((v & 0x40) != 0 && (v & 0x20) == 0) {
            return 2;
        }
        return (v & 16) == 0 || (v & 0x20) != 0 ? 1 : 3;
    }

    public final i c() {
        i i0 = this.a;
        if(i0 != null) {
            return i0;
        }
        z1.i.h("components");
        throw null;
    }

    public final n d(c c0) {
        this.c().c.getClass();
        z1.i.e(this.c().c, "<this>");
        k2.f f0 = k2.f.g;
        if(c0.b.b.b(f0)) {
            return null;
        }
        k2.f f1 = c0.b.b;
        z1.i.e(this.c().c, "<this>");
        z1.i.e(this.c().c, "<this>");
        f0.getClass();
        k2.f f2 = f1.f ? f0 : k2.f.h;
        f2.getClass();
        return f2.b <= f0.b && (f2.b < f0.b || f2.c <= f0.c) ? new n(f1, f0, f0, f0, c0.a(), d.a(c0.a)) : new n(f1, f0, f0, f2, c0.a(), d.a(c0.a));
    }

    public final boolean e(c c0) {
        this.c().c.getClass();
        this.c().c.getClass();
        return (c0.b.g & 2) != 0 && c0.b.b.equals(f.d);
    }

    public final y2.d f(c c0) {
        m1.f f1;
        b b0 = c0.b;
        String[] arr_s = b0.c == null ? b0.d : b0.c;
        if(arr_s == null || !f.b.contains(b0.a)) {
            arr_s = null;
        }
        if(arr_s != null) {
            k2.f f0 = b0.b;
            String[] arr_s1 = b0.e;
            if(arr_s1 != null) {
                try {
                    try {
                        f1 = h.f(arr_s, arr_s1);
                    }
                    catch(r r0) {
                        throw new IllegalStateException("Could not read data from " + c0.a(), r0);
                    }
                }
                catch(Throwable throwable0) {
                    this.c().c.getClass();
                    z1.i.e(this.c().c, "<this>");
                    if(f0.b(k2.f.g)) {
                        throw throwable0;
                    }
                    f1 = null;
                }
                if(f1 != null) {
                    this.d(c0);
                    this.e(c0);
                    o o0 = new o(c0, this.b(c0));
                    return new y2.d(((g)f1.i), ((j)f1.j), f0, o0);
                }
            }
        }
        return null;
    }
}

