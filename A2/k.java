package a2;

import l2.f;
import y1.b;
import z1.i;

public final class k extends z1.k implements b {
    public final int j;
    public final n k;

    public k(n n0, int v) {
        this.j = v;
        this.k = n0;
        super(1);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        if(this.j != 0) {
            i.e(((f)object0), "it");
            return n.w(this.k, ((f)object0));
        }
        i.e(((f)object0), "it");
        return n.v(this.k, ((f)object0));
    }
}

