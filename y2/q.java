package y2;

import A2.x;
import B2.n;
import g2.G;
import q2.g;
import y1.a;
import z1.i;
import z1.k;

public final class q extends k implements a {
    public final int j;
    public final s k;
    public final G l;
    public final x m;

    public q(s s0, G g0, x x0, int v) {
        this.j = v;
        this.k = s0;
        this.l = g0;
        this.m = x0;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        switch(this.j) {
            case 0: {
                v v0 = this.k.a(this.k.a.c);
                i.b(v0);
                C2.x x0 = this.m.o();
                i.d(x0, "property.returnType");
                return (g)this.k.a.a.e.b(v0, this.l, x0);
            }
            case 1: {
                n n1 = this.k.a.a.a;
                q q1 = new q(this.k, this.l, this.m, 0);
                n1.getClass();
                return new B2.i(n1, q1);
            }
            case 2: {
                v v1 = this.k.a(this.k.a.c);
                i.b(v1);
                C2.x x1 = this.m.o();
                i.d(x1, "property.returnType");
                return (g)this.k.a.a.e.f0(v1, this.l, x1);
            }
            default: {
                n n0 = this.k.a.a.a;
                q q0 = new q(this.k, this.l, this.m, 2);
                n0.getClass();
                return new B2.i(n0, q0);
            }
        }
    }
}

