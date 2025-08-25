package v2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Set;
import l2.b;
import n1.B;
import n1.o;
import y1.a;
import y2.g;
import z1.k;
import z2.c;

public final class s extends k implements a {
    public final int j;
    public final Object k;

    public s(Object object0, int v) {
        this.j = v;
        this.k = object0;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        if(this.j != 0) {
            Set set0 = ((LinkedHashMap)((c)this.k).q.j).keySet();
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: set0) {
                if(((b)object0).b.e().d() && !g.c.contains(((b)object0))) {
                    arrayList0.add(object0);
                }
            }
            ArrayList arrayList1 = new ArrayList(o.u(arrayList0));
            for(Object object1: arrayList0) {
                arrayList1.add(((b)object1).i());
            }
            return arrayList1;
        }
        Collection collection0 = B.j(((t)this.k).b, null, 3);
        return ((t)this.k).i(collection0);
    }
}

