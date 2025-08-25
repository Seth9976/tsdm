package Q0;

import Y0.b;
import c1.p;
import z2.d;

public class a implements b {
    public p i;

    @Override  // Y0.b
    public final void onAttachedToEngine(Y0.a a0) {
        p p0 = new p(a0.b, "sqlite3_flutter_libs");
        this.i = p0;
        p0.b(new d(9));
    }

    @Override  // Y0.b
    public final void onDetachedFromEngine(Y0.a a0) {
        p p0 = this.i;
        if(p0 != null) {
            p0.b(null);
            this.i = null;
        }
    }
}

