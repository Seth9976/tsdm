package Q1;

import C2.I;
import C2.L;
import C2.Z;
import C2.d;
import E2.h;
import E2.i;
import K1.g;
import java.util.List;
import v2.n;

public final class a implements y1.a {
    public final int i;
    public final b j;

    public a(b b0, int v) {
        this.i = v;
        this.j = b0;
        super();
    }

    @Override  // y1.a
    public final Object d() {
        b b0 = this.j;
        switch(this.i) {
            case 0: {
                n n0 = b0.i0();
                g g0 = new g(this, 1);
                if(i.f(b0)) {
                    return i.c(h.s, new String[]{b0.toString()});
                }
                L l0 = b0.H();
                if(l0 != null) {
                    if(n0 != null) {
                        List list0 = Z.d(l0.k());
                        I.j.getClass();
                        return d.t(I.k, l0, list0, false, n0, g0);
                    }
                    Z.a(13);
                    throw null;
                }
                Z.a(12);
                throw null;
            }
            case 1: {
                return new v2.i(b0.i0());
            }
            default: {
                return new w(b0);
            }
        }
    }
}

