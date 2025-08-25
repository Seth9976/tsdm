package O1;

import A2.l;
import C2.x;
import K1.i;
import N1.N;
import android.support.v4.media.session.a;
import java.util.Map;
import m1.d;
import m1.e;

public final class k implements c {
    public final i a;
    public final l2.c b;
    public final Map c;
    public final Object d;

    public k(i i0, l2.c c0, Map map0) {
        z1.i.e(c0, "fqName");
        super();
        this.a = i0;
        this.b = c0;
        this.c = map0;
        l l0 = new l(this, 16);
        this.d = a.K(e.i, l0);
    }

    @Override  // O1.c
    public final l2.c a() {
        return this.b;
    }

    @Override  // O1.c
    public final Map b() {
        return this.c;
    }

    @Override  // O1.c
    public final x d() {
        Object object0 = ((d)this.d).getValue();
        z1.i.d(object0, "<get-type>(...)");
        return (x)object0;
    }

    @Override  // O1.c
    public final N n() {
        return N.c;
    }
}

