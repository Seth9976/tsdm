package q2;

import C2.B;
import C2.I;
import C2.P;
import C2.b0;
import C2.d;
import C2.x;
import E2.h;
import K1.n;
import N1.e;
import N1.w;
import N1.z;
import b.a;
import l2.b;
import n1.m;
import z1.i;

public final class r extends g {
    public r(b b0, int v) {
        super(new p(new f(b0, v)));
    }

    @Override  // q2.g
    public final x a(z z0) {
        i.e(z0, "module");
        I.j.getClass();
        I i0 = I.k;
        K1.i i1 = z0.g();
        i1.getClass();
        e e0 = i1.i(n.P.g());
        Object object0 = this.a;
        if(((q)object0) instanceof o) {
            return d.q(i0, e0, m.j(new P(((o)object0).a)));
        }
        if(!(((q)object0) instanceof p)) {
            throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
        }
        b b0 = ((p)object0).a.a;
        e e1 = w.d(z0, b0);
        int v = ((p)object0).a.b;
        if(e1 == null) {
            String s = b0.toString();
            i.d(s, "classId.toString()");
            return d.q(i0, e0, m.j(new P(E2.i.c(h.l, new String[]{s, String.valueOf(v)}))));
        }
        B b1 = e1.q();
        i.d(b1, "descriptor.defaultType");
        b0 b00 = a.Z(b1);
        for(int v1 = 0; v1 < v; ++v1) {
            b00 = z0.g().h(b00);
        }
        return d.q(i0, e0, m.j(new P(b00)));
    }
}

