package s2;

import L2.b;
import N1.c;
import Q1.U;
import java.util.ArrayList;
import java.util.Collection;
import n1.o;
import n1.u;

public final class a implements b {
    public final int i;
    public static final a j;

    static {
        a.j = new a(0);
    }

    public a(int v) {
        this.i = v;
        super();
    }

    @Override  // L2.b
    public final Iterable v(Object object0) {
        if(this.i != 0) {
            Iterable iterable0 = ((c)object0) == null ? null : ((c)object0).p();
            return iterable0 == null ? u.i : iterable0;
        }
        Collection collection0 = ((U)object0).p();
        Iterable iterable1 = new ArrayList(o.u(collection0));
        for(Object object1: ((ArrayList)collection0)) {
            ((ArrayList)iterable1).add(((U)object1).V0());
        }
        return iterable1;
    }
}

