package w2;

import C2.x;
import N1.e;
import N1.k;
import O1.b;
import Q1.p;
import l2.f;
import z1.i;

public final class a extends b implements d {
    public final int j;
    public final f k;
    public final k l;

    public a(N1.b b0, x x0, f f0) {
        this.j = 1;
        i.e(x0, "receiverType");
        super(x0);
        this.l = (p)b0;
        this.k = f0;
    }

    public a(e e0, x x0, f f0) {
        this.j = 0;
        i.e(x0, "receiverType");
        super(x0);
        this.l = e0;
        this.k = f0;
    }

    public final f Q0() {
        return this.k;
    }

    @Override
    public final String toString() {
        return this.j == 0 ? this.d() + ": Ctx { " + ((e)this.l) + " }" : "Cxt { " + ((p)this.l) + " }";
    }
}

