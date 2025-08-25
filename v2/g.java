package v2;

import N1.c;
import java.util.ArrayList;
import o2.l;
import o2.m;
import z1.i;

public final class g extends m {
    public final ArrayList b;
    public final h c;

    public g(ArrayList arrayList0, h h0) {
        this.b = arrayList0;
        this.c = h0;
    }

    @Override  // o2.m
    public final void b(c c0) {
        i.e(c0, "fakeOverride");
        l.r(c0, null);
        this.b.add(c0);
    }

    @Override  // o2.m
    public final void d(c c0, c c1) {
        i.e(c1, "fromCurrent");
        throw new IllegalStateException(("Conflict in scope of " + this.c.b + ": " + c0 + " vs " + c1).toString());
    }
}

