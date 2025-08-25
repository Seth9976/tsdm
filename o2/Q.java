package O2;

import q1.g;
import q1.i;
import y1.c;
import z1.k;

public final class q extends k implements c {
    public final int j;
    public static final q k;
    public static final q l;

    static {
        q.k = new q(2, 0);
        q.l = new q(2, 1);
    }

    public q(int v, int v1) {
        this.j = v1;
        super(v);
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        switch(this.j) {
            case 0: {
                return ((i)object0).b(((g)object1));
            }
            case 1: {
                ((Boolean)object0).booleanValue();
                g g0 = (g)object1;
                return (Boolean)object0;
            }
            default: {
                return ((i)object0).b(((g)object1));
            }
        }
    }
}

