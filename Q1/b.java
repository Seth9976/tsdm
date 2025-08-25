package q1;

import y1.c;
import z1.i;

public final class b implements c {
    public final int i;

    public b(int v) {
        this.i = v;
        super();
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        if(this.i != 0) {
            i.e(((q1.i)object0), "acc");
            i.e(((g)object1), "element");
            q1.i i0 = ((q1.i)object0).g(((g)object1).getKey());
            j j0 = j.i;
            if(i0 != j0) {
                e e0 = e.i;
                f f0 = (f)i0.e(e0);
                if(f0 == null) {
                    return new q1.c(i0, ((g)object1));
                }
                q1.i i1 = i0.g(e0);
                return i1 == j0 ? new q1.c(((g)object1), f0) : new q1.c(new q1.c(i1, ((g)object1)), f0);
            }
            return (g)object1;
        }
        i.e(((String)object0), "acc");
        i.e(((g)object1), "element");
        return ((String)object0).length() == 0 ? ((g)object1).toString() : ((String)object0) + ", " + ((g)object1);
    }
}

