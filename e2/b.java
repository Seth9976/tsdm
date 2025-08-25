package e2;

import y1.c;
import z1.i;
import z1.k;

public final class b extends k implements c {
    public final int j;
    public static final b k;
    public static final b l;

    static {
        b.k = new b(2, 0);
        b.l = new b(2, 1);
    }

    public b(int v, int v1) {
        this.j = v1;
        super(v);
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        if(this.j != 0) {
            i.e(((a)object0), "$this$loadConstantFromProperty");
            i.e(((p)object1), "it");
            return ((a)object0).b.get(((p)object1));
        }
        i.e(((a)object0), "$this$loadConstantFromProperty");
        i.e(((p)object1), "it");
        return ((a)object0).c.get(((p)object1));
    }
}

