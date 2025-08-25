package X1;

import K1.n;
import T1.d;
import T1.e;
import W1.x;
import Y1.h;
import c2.b;
import java.util.Map;
import l2.f;
import n1.j;
import n1.y;
import z1.i;

public abstract class c {
    public static final f a;
    public static final f b;
    public static final f c;
    public static final Object d;

    static {
        c.a = f.e("message");
        c.b = f.e("allowedTargets");
        c.c = f.e("value");
        c.d = y.p(new m1.f[]{new m1.f(n.t, x.c), new m1.f(n.w, x.d), new m1.f(n.x, x.f)});
    }

    public static h a(l2.c c0, b b0, K0.c c1) {
        i.e(c0, "kotlinName");
        i.e(b0, "annotationOwner");
        i.e(c1, "c");
        if(c0.equals(n.m)) {
            i.d(x.e, "DEPRECATED_ANNOTATION");
            e e0 = b0.a(x.e);
            if(e0 != null) {
                return new g(e0, c1);
            }
        }
        l2.c c2 = (l2.c)((Map)c.d).get(c0);
        if(c2 != null) {
            e e1 = b0.a(c2);
            return e1 == null ? null : c.b(c1, e1, false);
        }
        return null;
    }

    public static h b(K0.c c0, e e0, boolean z) {
        i.e(e0, "annotation");
        i.e(c0, "c");
        l2.b b0 = d.a(j.m(j.l(e0.a)));
        if(b0.equals(l2.b.j(x.c))) {
            return new X1.j(e0, c0);
        }
        if(b0.equals(l2.b.j(x.d))) {
            return new X1.i(e0, c0);
        }
        if(b0.equals(l2.b.j(x.f))) {
            return new X1.b(c0, e0, n.x);
        }
        return b0.equals(l2.b.j(x.e)) ? null : new a2.f(c0, e0, z);
    }
}

