package Q1;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import l2.f;
import n1.j;
import y1.a;

public final class g implements a {
    public final int i;
    public final Object j;

    public g(Object object0, int v) {
        this.i = v;
        this.j = object0;
        super();
    }

    @Override  // y1.a
    public final Object d() {
        switch(this.i) {
            case 0: {
                return j.e(("Scope for type parameter " + ((f)((h)this.j).j).b()), ((Q1.j)((h)this.j).k).getUpperBounds());
            }
            case 1: {
                r r0 = (r)this.j;
                r0.getClass();
                HashSet hashSet0 = new HashSet();
                for(Object object0: ((Set)r0.e.q.d())) {
                    if(((f)object0) != null) {
                        hashSet0.addAll(((Collection)r0.b.l(((f)object0))));
                        hashSet0.addAll(((Collection)r0.c.l(((f)object0))));
                        continue;
                    }
                    r.h(5);
                    throw null;
                }
                return hashSet0;
            }
            default: {
                return (List)this.j;
            }
        }
    }
}

