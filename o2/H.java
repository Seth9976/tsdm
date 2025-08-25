package o2;

import A2.z;
import N1.L;
import N1.i;
import N1.j;
import N1.t;
import java.util.Comparator;
import l2.f;
import n1.m;
import s2.d;

public final class h implements Comparator {
    public final int i;
    public static final h j;

    static {
        h.j = new h(0);
    }

    public h(int v) {
        this.i = v;
        super();
    }

    public static int a(j j0) {
        if(e.m(j0)) {
            return 8;
        }
        if(j0 instanceof i) {
            return 7;
        }
        if(j0 instanceof L) {
            return ((L)j0).g0() == null ? 6 : 5;
        }
        if(j0 instanceof t) {
            return ((t)j0).g0() == null ? 4 : 3;
        }
        if(j0 instanceof N1.e) {
            return 2;
        }
        return j0 instanceof z ? 1 : 0;
    }

    @Override
    public final int compare(Object object0, Object object1) {
        Integer integer0;
        if(this.i != 0) {
            return m.c(d.g(((N1.e)object0)).b(), d.g(((N1.e)object1)).b());
        }
        int v = h.a(((j)object1)) - h.a(((j)object0));
        if(v != 0) {
            integer0 = v;
            return integer0 == null ? 0 : ((int)integer0);
        }
        if(e.n(((j)object0), 4) && e.n(((j)object1), 4)) {
            return 0;
        }
        f f0 = ((j)object0).getName();
        f f1 = ((j)object1).getName();
        int v1 = f0.i.compareTo(f1.i);
        integer0 = v1 == 0 ? null : v1;
        return integer0 == null ? 0 : ((int)integer0);
    }
}

