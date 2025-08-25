package n2;

import C2.x;
import Q1.U;
import y1.b;
import z1.i;
import z1.k;

public final class f extends k implements b {
    public final int j;
    public static final f k;
    public static final f l;
    public static final f m;
    public static final f n;

    static {
        f.k = new f(1, 0);
        f.l = new f(1, 1);
        f.m = new f(1, 2);
        f.n = new f(1, 3);
    }

    public f(int v, int v1) {
        this.j = v1;
        super(v);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        switch(this.j) {
            case 0: {
                U u0 = (U)object0;
                return "";
            }
            case 1: {
                i.e(((x)object0), "it");
                return (x)object0;
            }
            case 2: {
                i.e(((U)object0), "it");
                return "...";
            }
            default: {
                i.e(((x)object0), "it");
                return (x)object0;
            }
        }
    }
}

