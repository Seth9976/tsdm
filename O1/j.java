package O1;

import M2.f;
import M2.h;
import M2.l;
import M2.r;
import N1.F;
import android.support.v4.media.session.a;
import java.util.Iterator;
import java.util.List;
import l2.c;
import n1.t;

public final class j implements i {
    public final int i;
    public final Object j;

    public j(int v, List list0) {
        this.i = v;
        this.j = list0;
        super();
    }

    public j(c c0) {
        this.i = 2;
        z1.i.e(c0, "fqNameToMatch");
        super();
        this.j = c0;
    }

    public j(i[] arr_i) {
        this.i = 1;
        List list0 = n1.i.N(arr_i);
        super();
        this.j = list0;
    }

    @Override  // O1.i
    public final O1.c c(c c0) {
        switch(this.i) {
            case 0: {
                return a.x(this, c0);
            }
            case 1: {
                z1.i.e(c0, "fqName");
                f f0 = new f(l.s0(n1.l.z(((List)this.j)), new F(c0, 1)));
                return !f0.hasNext() ? null : ((O1.c)f0.next());
            }
            default: {
                z1.i.e(c0, "fqName");
                return c0.equals(((c)this.j)) ? d2.c.a : null;
            }
        }
    }

    @Override  // O1.i
    public final boolean h(c c0) {
        switch(this.i) {
            case 0: {
                return a.H(this, c0);
            }
            case 1: {
                z1.i.e(c0, "fqName");
                for(Object object0: ((Iterable)n1.l.z(((List)this.j)).b)) {
                    if(((i)object0).h(c0)) {
                        return true;
                    }
                    if(false) {
                        break;
                    }
                }
                return false;
            }
            default: {
                return a.H(this, c0);
            }
        }
    }

    @Override  // O1.i
    public final boolean isEmpty() {
        switch(this.i) {
            case 0: {
                return ((List)this.j).isEmpty();
            }
            case 1: {
                List list0 = (List)this.j;
                if(list0 == null || !list0.isEmpty()) {
                    for(Object object0: list0) {
                        if(!((i)object0).isEmpty()) {
                            return false;
                        }
                        if(false) {
                            break;
                        }
                    }
                }
                return true;
            }
            default: {
                return false;
            }
        }
    }

    @Override
    public final Iterator iterator() {
        switch(this.i) {
            case 0: {
                return ((List)this.j).iterator();
            }
            case 1: {
                return new f(new h(n1.l.z(((List)this.j)), O1.l.j, r.q));
            }
            default: {
                return t.i;
            }
        }
    }

    @Override
    public String toString() {
        return this.i == 0 ? ((List)this.j).toString() : super.toString();
    }
}

