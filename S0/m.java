package S0;

import F.a;
import Q2.n;
import Q2.o;
import i0.j;

public final class m implements a {
    public final int a;
    public final Object b;

    public m(Object object0, int v) {
        this.a = v;
        this.b = object0;
        super();
    }

    @Override  // F.a
    public final void accept(Object object0) {
        if(this.a != 0) {
            ((n)(((o)this.b))).i(((j)object0));
            return;
        }
        ((p)this.b).setWindowInfoListenerDisplayFeatures(((j)object0));
    }
}

