package Q1;

import N1.H;
import N1.w;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import l2.c;
import n1.l;
import y1.b;
import z1.i;

public final class n implements H {
    public final List a;
    public final String b;

    public n(String s, List list0) {
        i.e(s, "debugName");
        super();
        this.a = list0;
        this.b = s;
        list0.size();
        l.b0(list0).size();
    }

    @Override  // N1.H
    public final boolean a(c c0) {
        i.e(c0, "fqName");
        List list0 = this.a;
        if(!list0.isEmpty()) {
            for(Object object0: list0) {
                if(!w.h(((H)object0), c0)) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    @Override  // N1.H
    public final void b(c c0, ArrayList arrayList0) {
        i.e(c0, "fqName");
        for(Object object0: this.a) {
            w.b(((H)object0), c0, arrayList0);
        }
    }

    @Override  // N1.H
    public final Collection h(c c0, b b0) {
        i.e(c0, "fqName");
        Collection collection0 = new HashSet();
        for(Object object0: this.a) {
            ((AbstractCollection)collection0).addAll(((H)object0).h(c0, b0));
        }
        return collection0;
    }

    @Override
    public final String toString() {
        return this.b;
    }
}

