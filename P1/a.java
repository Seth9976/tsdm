package P1;

import A2.y;
import N1.e;
import java.util.Collection;
import l2.f;
import n1.u;
import z1.i;

public final class a implements b, d {
    public final int a;
    public static final a b;
    public static final a c;
    public static final a d;
    public static final a e;

    static {
        a.b = new a(0);
        a.c = new a(1);
        a.d = new a(2);
        a.e = new a(3);
    }

    public a(int v) {
        this.a = v;
        super();
    }

    @Override  // P1.b
    public Collection a(f f0, e e0) {
        i.e(f0, "name");
        i.e(e0, "classDescriptor");
        return u.i;
    }

    @Override  // P1.d
    public boolean b(e e0, y y0) {
        if(this.a != 1) {
            i.e(e0, "classDescriptor");
            return !y0.s().h(P1.e.a);
        }
        i.e(e0, "classDescriptor");
        return true;
    }

    @Override  // P1.b
    public Collection c(e e0) {
        i.e(e0, "classDescriptor");
        return u.i;
    }

    @Override  // P1.b
    public Collection d(e e0) {
        i.e(e0, "classDescriptor");
        return u.i;
    }

    @Override  // P1.b
    public Collection e(e e0) {
        i.e(e0, "classDescriptor");
        return u.i;
    }
}

