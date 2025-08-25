package D;

import F.a;
import java.util.ArrayList;
import s.j;

public final class i implements a {
    public final int a;
    public final Object b;

    public i(Object object0, int v) {
        this.a = v;
        this.b = object0;
        super();
    }

    @Override  // F.a
    public final void accept(Object object0) {
        ArrayList arrayList0;
        if(this.a != 0) {
            synchronized(k.c) {
                j j0 = k.d;
                arrayList0 = (ArrayList)j0.get(((String)this.b));
                if(arrayList0 == null) {
                    return;
                }
                j0.remove(((String)this.b));
            }
            for(int v1 = 0; v1 < arrayList0.size(); ++v1) {
                ((a)arrayList0.get(v1)).accept(((D.j)object0));
            }
            return;
        }
        D.j j1 = (D.j)object0;
        if(j1 == null) {
            j1 = new D.j(-3);
        }
        ((L0.a)this.b).v(j1);
    }
}

