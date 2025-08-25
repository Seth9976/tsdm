package e2;

import A2.p;
import N2.m;
import S1.c;
import T1.d;
import f2.a;
import g2.C;
import j2.k;
import k2.g;
import l2.f;
import t2.b;
import z1.i;

public final class h implements p {
    public final b i;
    public final b j;
    public final c k;

    public h(c c0, C c1, g g0, int v) {
        i.e(c0, "kotlinClass");
        i.e(c1, "packageProto");
        i.e(g0, "nameResolver");
        d2.b.i(v, "abiStability");
        b b0 = b.b(d.a(c0.a));
        b b1 = null;
        String s = c0.b.a == a.p ? c0.b.f : null;
        if(s != null && s.length() > 0) {
            b1 = b.d(s);
        }
        super();
        this.i = b0;
        this.j = b1;
        this.k = c0;
        i.d(k.m, "packageModuleName");
        Integer integer0 = (Integer)b.a.z(c1, k.m);
        if(integer0 != null) {
            g0.p(integer0.intValue());
        }
    }

    public final l2.b a() {
        l2.c c0;
        b b0 = this.i;
        String s = b0.a;
        int v = s.lastIndexOf("/");
        if(v == -1) {
            c0 = l2.c.c;
            if(c0 == null) {
                b.a(7);
                throw null;
            }
        }
        else {
            c0 = new l2.c(s.substring(0, v).replace('/', '.'));
        }
        String s1 = b0.e();
        i.d(s1, "className.internalName");
        return new l2.b(c0, f.e(m.g0(s1, '/', s1)));
    }

    @Override
    public final String toString() {
        return h.class.getSimpleName() + ": " + this.i;
    }
}

