package T2;

import O2.h0;
import q1.g;
import y1.c;
import z1.k;

public final class w extends k implements c {
    public final int j;
    public static final w k;
    public static final w l;
    public static final w m;

    static {
        w.k = new w(2, 0);
        w.l = new w(2, 1);
        w.m = new w(2, 2);
    }

    public w(int v, int v1) {
        this.j = v1;
        super(v);
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        switch(this.j) {
            case 0: {
                if(((g)object1) instanceof h0) {
                    Integer integer0 = object0 instanceof Integer ? ((Integer)object0) : null;
                    int v = integer0 == null ? 1 : ((int)integer0);
                    return v == 0 ? ((g)object1) : ((int)(v + 1));
                }
                return object0;
            }
            case 1: {
                if(((h0)object0) == null) {
                    return ((g)object1) instanceof h0 ? ((h0)(((g)object1))) : null;
                }
                return (h0)object0;
            }
            default: {
                g g0 = (g)object1;
                return (y)object0;
            }
        }
    }
}

