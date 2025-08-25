package R;

import S.a;
import java.nio.ByteBuffer;

public final class r {
    public int a;
    public final u b;
    public u c;
    public u d;
    public int e;
    public int f;

    public r(u u0) {
        this.a = 1;
        this.b = u0;
        this.c = u0;
    }

    public final void a() {
        this.a = 1;
        this.c = this.b;
        this.f = 0;
    }

    public final boolean b() {
        a a0 = this.c.b.b();
        int v = a0.a(6);
        return v == 0 || ((ByteBuffer)a0.l).get(v + a0.i) == 0 ? this.e == 0xFE0F : true;
    }
}

