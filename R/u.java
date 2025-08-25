package R;

import android.util.SparseArray;

public final class u {
    public final SparseArray a;
    public x b;

    public u(int v) {
        this.a = new SparseArray(v);
    }

    public final void a(x x0, int v, int v1) {
        int v2 = x0.a(v);
        SparseArray sparseArray0 = this.a;
        u u0 = sparseArray0 == null ? null : ((u)sparseArray0.get(v2));
        if(u0 == null) {
            u0 = new u(1);
            sparseArray0.put(x0.a(v), u0);
        }
        if(v1 > v) {
            u0.a(x0, v + 1, v1);
            return;
        }
        u0.b = x0;
    }
}

