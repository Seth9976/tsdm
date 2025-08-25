package j2;

import m2.e;
import m2.h;
import m2.j;
import m2.o;
import m2.r;
import m2.v;

public final class a extends j implements v {
    public final int j;
    public int k;
    public int l;
    public int m;

    public a(int v) {
        this.j = v;
        super();
    }

    @Override  // m2.j
    public final m2.a a() {
        if(this.j != 0) {
            m2.a a0 = this.e();
            ((c)a0).isInitialized();
            return a0;
        }
        m2.a a1 = this.d();
        ((b)a1).isInitialized();
        return a1;
    }

    @Override  // m2.j
    public final j b(e e0, h h0) {
        b b1;
        b b0;
        c c1;
        c c0;
        if(this.j != 0) {
            try {
                try {
                    c0 = null;
                    c.p.getClass();
                    c1 = new c(e0);
                    goto label_15;
                }
                catch(r r0) {
                    c c2 = (c)r0.i;
                    try {
                        throw r0;
                    }
                    catch(Throwable throwable0) {
                        c0 = c2;
                    }
                }
            }
            catch(Throwable throwable0) {
            }
            if(c0 != null) {
                this.g(c0);
            }
            throw throwable0;
        label_15:
            this.g(c1);
            return this;
        }
        try {
            try {
                b0 = null;
                b.p.getClass();
                b1 = new b(e0);
                goto label_31;
            }
            catch(r r1) {
                b b2 = (b)r1.i;
                try {
                    throw r1;
                }
                catch(Throwable throwable1) {
                    b0 = b2;
                }
            }
        }
        catch(Throwable throwable1) {
        }
        if(b0 != null) {
            this.f(b0);
        }
        throw throwable1;
    label_31:
        this.f(b1);
        return this;
    }

    @Override  // m2.j
    public final j c(o o0) {
        if(this.j != 0) {
            this.g(((c)o0));
            return this;
        }
        this.f(((b)o0));
        return this;
    }

    @Override
    public final Object clone() {
        if(this.j != 0) {
            a a0 = new a(1);
            a0.g(this.e());
            return a0;
        }
        a a1 = new a(0);
        a1.f(this.d());
        return a1;
    }

    public b d() {
        b b0 = new b(this);
        int v = this.k;
        int v1 = (v & 1) == 1 ? 1 : 0;
        b0.k = this.l;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        b0.l = this.m;
        b0.j = v1;
        return b0;
    }

    public c e() {
        c c0 = new c(this);
        int v = this.k;
        int v1 = (v & 1) == 1 ? 1 : 0;
        c0.k = this.l;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        c0.l = this.m;
        c0.j = v1;
        return c0;
    }

    public void f(b b0) {
        if(b0 == b.o) {
            return;
        }
        int v = b0.j;
        if((v & 1) == 1) {
            int v1 = b0.k;
            this.k |= 1;
            this.l = v1;
        }
        if((v & 2) == 2) {
            this.k |= 2;
            this.m = b0.l;
        }
        this.i = this.i.k(b0.i);
    }

    public void g(c c0) {
        if(c0 == c.o) {
            return;
        }
        int v = c0.j;
        if((v & 1) == 1) {
            int v1 = c0.k;
            this.k |= 1;
            this.l = v1;
        }
        if((v & 2) == 2) {
            this.k |= 2;
            this.m = c0.l;
        }
        this.i = this.i.k(c0.i);
    }
}

