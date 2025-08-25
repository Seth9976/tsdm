package o2;

import N1.b;
import N1.j;
import y1.c;
import z1.i;
import z1.k;

public final class a extends k implements c {
    public final b j;
    public final b k;

    public a(b b0, b b1) {
        this.j = b0;
        this.k = b1;
        super(2);
    }

    // 去混淆评级： 低(20)
    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        return !i.a(((j)object0), this.j) || !i.a(((j)object1), this.k) ? false : true;
    }
}

