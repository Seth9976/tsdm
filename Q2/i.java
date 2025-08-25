package q2;

import C2.x;
import E2.h;
import N1.e;
import N1.w;
import N1.z;
import l2.b;
import l2.f;

public final class i extends g {
    public final b b;
    public final f c;

    public i(b b0, f f0) {
        super(new m1.f(b0, f0));
        this.b = b0;
        this.c = f0;
    }

    @Override  // q2.g
    public final x a(z z0) {
        z1.i.e(z0, "module");
        b b0 = this.b;
        e e0 = w.d(z0, b0);
        x x0 = null;
        if(e0 != null) {
            if(!o2.e.n(e0, 3)) {
                e0 = null;
            }
            if(e0 != null) {
                x0 = e0.q();
            }
        }
        if(x0 == null) {
            String s = b0.toString();
            z1.i.d(s, "enumClassId.toString()");
            z1.i.d(this.c.i, "enumEntryName.toString()");
            return E2.i.c(h.I, new String[]{s, this.c.i});
        }
        return x0;
    }

    @Override  // q2.g
    public final String toString() {
        return this.b.i() + '.' + this.c;
    }
}

