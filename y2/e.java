package Y2;

import java.io.IOException;
import m1.m;
import y1.c;
import z1.k;
import z1.p;
import z1.r;

public final class e extends k implements c {
    public final p j;
    public final long k;
    public final r l;
    public final X2.p m;
    public final r n;
    public final r o;

    public e(p p0, long v, r r0, X2.p p1, r r1, r r2) {
        this.j = p0;
        this.k = v;
        this.l = r0;
        this.m = p1;
        this.n = r1;
        this.o = r2;
        super(2);
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        long v = ((Number)object1).longValue();
        if(((Number)object0).intValue() == 1) {
            p p0 = this.j;
            if(p0.i) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            p0.i = true;
            if(v < this.k) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            r r0 = this.l;
            long v1 = r0.i;
            X2.p p1 = this.m;
            if(v1 == 0xFFFFFFFFL) {
                v1 = p1.b();
            }
            r0.i = v1;
            long v2 = 0L;
            this.n.i = this.n.i == 0xFFFFFFFFL ? p1.b() : 0L;
            r r1 = this.o;
            if(r1.i == 0xFFFFFFFFL) {
                v2 = p1.b();
            }
            r1.i = v2;
            return m.a;
        }
        return m.a;
    }
}

