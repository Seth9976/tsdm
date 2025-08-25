package c1;

import I1.u;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class g {
    public final AtomicBoolean a;
    public final u b;

    public g(u u0) {
        this.b = u0;
        this.a = new AtomicBoolean(false);
    }

    public final void a(Object object0) {
        if(!this.a.get()) {
            u u0 = this.b;
            if(((AtomicReference)u0.k).get() == this) {
                u u1 = (u)u0.l;
                ((f)u1.j).r(((w)u1.l).b(object0), ((String)u1.k));
            }
        }
    }
}

