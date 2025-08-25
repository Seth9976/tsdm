package C2;

import D2.f;
import java.util.List;
import v2.n;
import y1.b;
import z1.i;
import z1.k;

public final class y extends k implements b {
    public final int j;
    public final L k;

    public y(I i0, L l0, List list0, n n0, boolean z) {
        this.j = 1;
        this.k = l0;
        super(1);
    }

    public y(I i0, L l0, List list0, boolean z) {
        this.j = 0;
        this.k = l0;
        super(1);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        if(this.j != 0) {
            i.e(((f)object0), "kotlinTypeRefiner");
            this.k.i();
            return null;
        }
        i.e(((f)object0), "refiner");
        this.k.i();
        return null;
    }
}

