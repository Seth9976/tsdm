package y2;

import N1.g;
import N1.w;
import g2.Q;
import n1.m;
import o.M0;
import s3.h;
import y1.b;
import z1.k;

public final class z extends k implements b {
    public final int j;
    public final M0 k;

    public z(M0 m00, int v) {
        this.j = v;
        this.k = m00;
        super(1);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        switch(this.j) {
            case 0: {
                y2.k k0 = (y2.k)this.k.j;
                l2.b b0 = m.g(k0.b, ((Number)object0).intValue());
                i i0 = k0.a;
                return b0.c ? i0.b(b0) : w.e(i0.b, b0);
            }
            case 1: {
                y2.k k1 = (y2.k)this.k.j;
                l2.b b1 = m.g(k1.b, ((Number)object0).intValue());
                if(!b1.c) {
                    z1.i.e(k1.a.b, "<this>");
                    g g0 = w.e(k1.a.b, b1);
                    if(g0 instanceof A2.z) {
                        return (A2.z)g0;
                    }
                }
                return null;
            }
            default: {
                z1.i.e(((Q)object0), "it");
                return h.y(((Q)object0), ((y2.k)this.k.j).d);
            }
        }
    }
}

