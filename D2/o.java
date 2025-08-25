package d2;

import C2.b0;
import C2.x;
import M1.d;
import N1.c;
import N1.g;
import Q1.w;
import b2.f;
import y1.b;
import z1.i;
import z1.k;

public final class o extends k implements b {
    public final int j;
    public static final o k;
    public static final o l;
    public static final o m;
    public static final o n;

    static {
        o.k = new o(1, 0);
        o.l = new o(1, 1);
        o.m = new o(1, 2);
        o.n = new o(1, 3);
    }

    public o(int v, int v1) {
        this.j = v1;
        super(v);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        boolean z = true;
        switch(this.j) {
            case 0: {
                g g0 = ((b0)object0).I0().i();
                if(g0 == null) {
                    return false;
                }
                if(!i.a(g0.getName(), d.f.f()) || !i.a(s2.d.c(g0), d.f)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            case 1: {
                i.e(((c)object0), "it");
                w w0 = ((c)object0).g0();
                i.b(w0);
                return w0.d();
            }
            case 2: {
                i.e(((c)object0), "it");
                x x0 = ((c)object0).o();
                i.b(x0);
                return x0;
            }
            case 3: {
                i.e(((b0)object0), "it");
                return Boolean.valueOf(((b0)object0) instanceof f);
            }
            default: {
                i.e(((p)object0), "$this$function");
                ((p)object0).b("java/util/Spliterator", new d2.f[]{m.b, m.b});
                return m1.m.a;
            }
        }
    }
}

