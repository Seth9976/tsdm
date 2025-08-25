package M;

import O.e;
import O.f;
import O.i;
import X2.l;
import java.util.LinkedHashSet;
import y1.a;
import z1.k;
import z2.d;

public final class m extends k implements a {
    public final int j;
    public final N k;

    public m(N n0, int v) {
        this.j = v;
        this.k = n0;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        if(this.j != 0) {
            f f0 = this.k.i;
            String s = ((l)f0.d.getValue()).i.n();
            d d0 = f.f;
            synchronized(d0) {
                LinkedHashSet linkedHashSet0 = f.e;
                if(!linkedHashSet0.contains(s)) {
                    linkedHashSet0.add(s);
                    l l0 = (l)f0.d.getValue();
                    l l1 = (l)f0.d.getValue();
                    X x0 = (X)f0.b.k(l1, f0.a);
                    e e0 = new e(f0, 1);
                    return new i(f0.a, l0, x0, e0);
                }
            }
            throw new IllegalStateException(("There are multiple DataStores active for the same file: " + s + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore\'s active on the same file (by confirming that the scope is cancelled).").toString());
        }
        return ((i)this.k.r.getValue()).c;
    }
}

