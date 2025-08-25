package androidx.lifecycle;

import z1.i;

public final class s {
    public l a;
    public p b;

    public final void a(r r0, k k0) {
        l l0 = k0.a();
        l l1 = this.a;
        i.e(l1, "state1");
        if(l0.compareTo(l1) < 0) {
            l1 = l0;
        }
        this.a = l1;
        this.b.d(r0, k0);
        this.a = l0;
    }
}

