package H1;

import y1.a;
import z1.k;

public final class c0 extends k implements a {
    public final int j;
    public final d0 k;

    public c0(d0 d00, int v) {
        this.j = v;
        this.k = d00;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        return this.j != 0 ? this.k.r() : new b0(this.k);
    }
}

