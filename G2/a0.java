package g2;

import m2.a;
import m2.e;
import m2.h;
import m2.j;
import m2.o;
import m2.r;
import m2.v;

public final class a0 extends j implements v {
    public int j;
    public int k;
    public int l;
    public b0 m;
    public int n;
    public int o;
    public c0 p;

    @Override  // m2.j
    public final a a() {
        a a0 = this.d();
        ((d0)a0).isInitialized();
        return a0;
    }

    @Override  // m2.j
    public final j b(e e0, h h0) {
        d0 d01;
        d0 d00;
        try {
            try {
                d00 = null;
                d0.t.getClass();
                d01 = new d0(e0);
                goto label_14;
            }
            catch(r r0) {
                d0 d02 = (d0)r0.i;
                try {
                    throw r0;
                }
                catch(Throwable throwable0) {
                    d00 = d02;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(d00 != null) {
            this.f(d00);
        }
        throw throwable0;
    label_14:
        this.f(d01);
        return this;
    }

    @Override  // m2.j
    public final j c(o o0) {
        this.f(((d0)o0));
        return this;
    }

    @Override
    public final Object clone() {
        a0 a00 = a0.e();
        a00.f(this.d());
        return a00;
    }

    public final d0 d() {
        d0 d00 = new d0(this);
        int v = this.j;
        int v1 = (v & 1) == 1 ? 1 : 0;
        d00.k = this.k;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        d00.l = this.l;
        if((v & 4) == 4) {
            v1 |= 4;
        }
        d00.m = this.m;
        if((v & 8) == 8) {
            v1 |= 8;
        }
        d00.n = this.n;
        if((v & 16) == 16) {
            v1 |= 16;
        }
        d00.o = this.o;
        if((v & 0x20) == 0x20) {
            v1 |= 0x20;
        }
        d00.p = this.p;
        d00.j = v1;
        return d00;
    }

    public static a0 e() {
        a0 a00 = new a0();  // 初始化器: Lm2/j;-><init>()V
        a00.m = b0.k;
        a00.p = c0.j;
        return a00;
    }

    public final void f(d0 d00) {
        if(d00 == d0.s) {
            return;
        }
        int v = d00.j;
        if((v & 1) == 1) {
            this.j |= 1;
            this.k = d00.k;
        }
        if((v & 2) == 2) {
            this.j |= 2;
            this.l = d00.l;
        }
        if((v & 4) == 4) {
            b0 b00 = d00.m;
            b00.getClass();
            this.j |= 4;
            this.m = b00;
        }
        int v1 = d00.j;
        if((v1 & 8) == 8) {
            this.j |= 8;
            this.n = d00.n;
        }
        if((v1 & 16) == 16) {
            this.j |= 16;
            this.o = d00.o;
        }
        if((v1 & 0x20) == 0x20) {
            c0 c00 = d00.p;
            c00.getClass();
            this.j |= 0x20;
            this.p = c00;
        }
        this.i = this.i.k(d00.i);
    }
}

