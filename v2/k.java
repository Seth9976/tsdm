package v2;

import N1.L;
import Q1.N;
import l2.f;
import y1.b;
import z1.i;

public final class k extends z1.k implements b {
    public final int j;
    public static final k k;
    public static final k l;
    public static final k m;
    public static final k n;

    static {
        k.k = new k(1, 0);
        k.l = new k(1, 1);
        k.m = new k(1, 2);
        k.n = new k(1, 3);
    }

    public k(int v, int v1) {
        this.j = v1;
        super(v);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        switch(this.j) {
            case 0: {
                i.e(((f)object0), "it");
                return true;
            }
            case 1: {
                i.e(((N1.b)object0), "$this$selectMostSpecificInEachOverridableGroup");
                return (N1.b)object0;
            }
            case 2: {
                i.e(((N)object0), "$this$selectMostSpecificInEachOverridableGroup");
                return (N)object0;
            }
            default: {
                i.e(((L)object0), "$this$selectMostSpecificInEachOverridableGroup");
                return (L)object0;
            }
        }
    }
}

