package H1;

import T1.d;
import java.lang.reflect.Type;
import y1.a;
import z1.i;
import z1.k;

public final class l0 extends k implements a {
    public final int j;
    public final m0 k;

    public l0(m0 m00, int v) {
        this.j = v;
        this.k = m00;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        if(this.j != 0) {
            return this.k.a(this.k.a);
        }
        r0 r00 = this.k.b;
        Type type0 = r00 == null ? null : ((Type)r00.d());
        i.b(type0);
        return d.c(type0);
    }
}

