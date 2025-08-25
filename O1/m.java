package O1;

import C2.U;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public final class m implements i {
    public final i i;
    public final U j;

    public m(i i0, U u0) {
        this.i = i0;
        this.j = u0;
    }

    @Override  // O1.i
    public final c c(l2.c c0) {
        z1.i.e(c0, "fqName");
        return ((Boolean)this.j.l(c0)).booleanValue() ? this.i.c(c0) : null;
    }

    @Override  // O1.i
    public final boolean h(l2.c c0) {
        z1.i.e(c0, "fqName");
        return ((Boolean)this.j.l(c0)).booleanValue() ? this.i.h(c0) : false;
    }

    @Override  // O1.i
    public final boolean isEmpty() {
        i i0 = this.i;
        if(!(i0 instanceof Collection) || !((Collection)i0).isEmpty()) {
            for(Object object0: i0) {
                l2.c c0 = ((c)object0).a();
                if(c0 != null && ((Boolean)this.j.l(c0)).booleanValue()) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.i) {
            l2.c c0 = ((c)object0).a();
            if(c0 != null && ((Boolean)this.j.l(c0)).booleanValue()) {
                arrayList0.add(object0);
            }
        }
        return arrayList0.iterator();
    }
}

