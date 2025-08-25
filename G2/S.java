package g2;

import O2.p;
import m2.a;
import m2.e;
import m2.h;
import m2.j;
import m2.k;
import m2.o;
import m2.r;

public final class s extends k {
    public int l;
    public int m;

    @Override  // m2.j
    public final a a() {
        a a0 = new t(this);
        int v = (this.l & 1) == 1 ? 1 : 0;
        a0.l = this.m;
        a0.k = v;
        if(!((t)a0).isInitialized()) {
            throw new p();
        }
        return a0;
    }

    @Override  // m2.j
    public final j b(e e0, h h0) {
        t t1;
        t t0;
        try {
            try {
                t0 = null;
                t.p.getClass();
                t1 = new t(e0, h0);
                goto label_14;
            }
            catch(r r0) {
                t t2 = (t)r0.i;
                try {
                    throw r0;
                }
                catch(Throwable throwable0) {
                    t0 = t2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(t0 != null) {
            this.e(t0);
        }
        throw throwable0;
    label_14:
        this.e(t1);
        return this;
    }

    @Override  // m2.j
    public final j c(o o0) {
        this.e(((t)o0));
        return this;
    }

    @Override
    public final Object clone() {
        s s0 = new s();  // 初始化器: Lm2/k;-><init>()V
        t t0 = new t(this);
        int v = (this.l & 1) == 1 ? 1 : 0;
        t0.l = this.m;
        t0.k = v;
        s0.e(t0);
        return s0;
    }

    public final void e(t t0) {
        if(t0 == t.o) {
            return;
        }
        if((t0.k & 1) == 1) {
            int v = t0.l;
            this.l |= 1;
            this.m = v;
        }
        this.d(t0);
        this.i = this.i.k(t0.j);
    }
}

