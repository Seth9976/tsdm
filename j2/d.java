package j2;

import m2.a;
import m2.h;
import m2.j;
import m2.o;
import m2.r;
import m2.v;

public final class d extends j implements v {
    public int j;
    public b k;
    public c l;
    public c m;
    public c n;
    public c o;

    @Override  // m2.j
    public final a a() {
        a a0 = this.d();
        ((e)a0).isInitialized();
        return a0;
    }

    @Override  // m2.j
    public final j b(m2.e e0, h h0) {
        e e2;
        e e1;
        try {
            try {
                e1 = null;
                e.s.getClass();
                e2 = new e(e0, h0);
                goto label_14;
            }
            catch(r r0) {
                e e3 = (e)r0.i;
                try {
                    throw r0;
                }
                catch(Throwable throwable0) {
                    e1 = e3;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(e1 != null) {
            this.f(e1);
        }
        throw throwable0;
    label_14:
        this.f(e2);
        return this;
    }

    @Override  // m2.j
    public final j c(o o0) {
        this.f(((e)o0));
        return this;
    }

    @Override
    public final Object clone() {
        d d0 = d.e();
        d0.f(this.d());
        return d0;
    }

    public final e d() {
        e e0 = new e(this);
        int v = this.j;
        int v1 = (v & 1) == 1 ? 1 : 0;
        e0.k = this.k;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        e0.l = this.l;
        if((v & 4) == 4) {
            v1 |= 4;
        }
        e0.m = this.m;
        if((v & 8) == 8) {
            v1 |= 8;
        }
        e0.n = this.n;
        if((v & 16) == 16) {
            v1 |= 16;
        }
        e0.o = this.o;
        e0.j = v1;
        return e0;
    }

    public static d e() {
        d d0 = new d();  // 初始化器: Lm2/j;-><init>()V
        d0.k = b.o;
        d0.l = c.o;
        d0.m = c.o;
        d0.n = c.o;
        d0.o = c.o;
        return d0;
    }

    public final void f(e e0) {
        if(e0 == e.r) {
            return;
        }
        if((e0.j & 1) == 1) {
            b b0 = e0.k;
            if((this.j & 1) == 1) {
                b b1 = this.k;
                if(b1 == b.o) {
                    this.k = b0;
                }
                else {
                    j2.a a0 = new j2.a(0);
                    a0.f(b1);
                    a0.f(b0);
                    this.k = a0.d();
                }
            }
            else {
                this.k = b0;
            }
            this.j |= 1;
        }
        if((e0.j & 2) == 2) {
            c c0 = e0.l;
            if((this.j & 2) == 2) {
                c c1 = this.l;
                if(c1 == c.o) {
                    this.l = c0;
                }
                else {
                    j2.a a1 = c.g(c1);
                    a1.g(c0);
                    this.l = a1.e();
                }
            }
            else {
                this.l = c0;
            }
            this.j |= 2;
        }
        if((e0.j & 4) == 4) {
            c c2 = e0.m;
            if((this.j & 4) == 4) {
                c c3 = this.m;
                if(c3 == c.o) {
                    this.m = c2;
                }
                else {
                    j2.a a2 = c.g(c3);
                    a2.g(c2);
                    this.m = a2.e();
                }
            }
            else {
                this.m = c2;
            }
            this.j |= 4;
        }
        if((e0.j & 8) == 8) {
            c c4 = e0.n;
            if((this.j & 8) == 8) {
                c c5 = this.n;
                if(c5 == c.o) {
                    this.n = c4;
                }
                else {
                    j2.a a3 = c.g(c5);
                    a3.g(c4);
                    this.n = a3.e();
                }
            }
            else {
                this.n = c4;
            }
            this.j |= 8;
        }
        if((e0.j & 16) == 16) {
            c c6 = e0.o;
            if((this.j & 16) == 16) {
                c c7 = this.o;
                if(c7 == c.o) {
                    this.o = c6;
                }
                else {
                    j2.a a4 = c.g(c7);
                    a4.g(c6);
                    this.o = a4.e();
                }
            }
            else {
                this.o = c6;
            }
            this.j |= 16;
        }
        this.i = this.i.k(e0.i);
    }
}

