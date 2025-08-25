package S2;

import N1.y;
import P2.c;
import R2.d;
import T2.a;
import q1.i;
import z1.w;

public abstract class l {
    public static final y a;

    static {
        l.a = new y("NULL", 2);
    }

    public static d a(j j0, c c0, int v, int v1, int v2) {
        if((v2 & 1) != 0) {
            c0 = q1.j.i;
        }
        if((v2 & 2) != 0) {
            v = -3;
        }
        if((v2 & 4) != 0) {
            v1 = 1;
        }
        return j0.o(c0, v, v1);
    }

    public static final Object b(i i0, Object object0, Object object1, y1.c c0, q1.d d0) {
        Object object3;
        Object object2 = a.l(i0, object1);
        try {
            s s0 = new s(d0, i0);
            w.b(2, c0);
            object3 = c0.k(object0, s0);
        }
        finally {
            a.f(i0, object2);
        }
        if(object3 == r1.a.i) {
            z1.i.e(d0, "frame");
        }
        return object3;
    }
}

