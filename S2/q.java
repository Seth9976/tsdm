package S2;

import O2.Q;
import O2.a0;
import O2.i;
import O2.u;
import T2.s;
import q1.g;
import q1.h;
import y1.c;
import z1.k;

public final class q extends k implements c {
    public final n j;

    public q(n n0) {
        this.j = n0;
        super(2);
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        int v = ((Number)object0).intValue();
        h h0 = ((g)object1).getKey();
        g g0 = this.j.m.e(h0);
        if(h0 != u.j) {
            return ((g)object1) == g0 ? ((int)(v + 1)) : 0x80000000;
        }
        Q q0;
        for(q0 = (Q)(((g)object1)); true; q0 = i0 == null ? null : i0.getParent()) {
            if(q0 == null) {
                q0 = null;
                break;
            }
            if(q0 == ((Q)g0) || !(q0 instanceof s)) {
                break;
            }
            i i0 = (i)a0.j.get(((a0)q0));
        }
        if(q0 != ((Q)g0)) {
            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + q0 + ", expected child of " + ((Q)g0) + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use \'channelFlow\' builder instead of \'flow\'").toString());
        }
        if(((Q)g0) != null) {
            ++v;
        }
        return v;
    }
}

