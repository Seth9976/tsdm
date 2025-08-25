package j2;

import g2.a;
import java.io.IOException;
import m2.d;
import m2.f;
import m2.h;
import m2.j;
import m2.o;
import m2.r;

public final class e extends o {
    public final d i;
    public int j;
    public b k;
    public c l;
    public c m;
    public c n;
    public c o;
    public byte p;
    public int q;
    public static final e r;
    public static final a s;

    static {
        e.s = new a(26);
        e e0 = new e();
        e.r = e0;
        e0.k = b.o;
        e0.l = c.o;
        e0.m = c.o;
        e0.n = c.o;
        e0.o = c.o;
    }

    public e() {
        this.p = -1;
        this.q = -1;
        this.i = d.i;
    }

    public e(j2.d d0) {
        this.p = -1;
        this.q = -1;
        this.i = d0.i;
    }

    public e(m2.e e0, h h0) {
        this.p = -1;
        this.q = -1;
        this.k = b.o;
        this.l = c.o;
        this.m = c.o;
        this.n = c.o;
        this.o = c.o;
        m2.c c0 = new m2.c();
        f f0 = f.k(c0, 1);
        try {
            boolean z = false;
            while(!z) {
                try {
                    int v1 = e0.n();
                    if(v1 != 0) {
                        j2.a a0 = null;
                        switch(v1) {
                            case 10: {
                                if((this.j & 1) == 1) {
                                    b b0 = this.k;
                                    b0.getClass();
                                    a0 = new j2.a(0);
                                    a0.f(b0);
                                }
                                b b1 = (b)e0.g(b.p, h0);
                                this.k = b1;
                                if(a0 != null) {
                                    a0.f(b1);
                                    this.k = a0.d();
                                }
                                this.j |= 1;
                                continue;
                            }
                            case 18: {
                                if((this.j & 2) == 2) {
                                    c c7 = this.l;
                                    c7.getClass();
                                    a0 = c.g(c7);
                                }
                                c c8 = (c)e0.g(c.p, h0);
                                this.l = c8;
                                if(a0 != null) {
                                    a0.g(c8);
                                    this.l = a0.e();
                                }
                                this.j |= 2;
                                continue;
                            }
                            case 26: {
                                if((this.j & 4) == 4) {
                                    c c5 = this.m;
                                    c5.getClass();
                                    a0 = c.g(c5);
                                }
                                c c6 = (c)e0.g(c.p, h0);
                                this.m = c6;
                                if(a0 != null) {
                                    a0.g(c6);
                                    this.m = a0.e();
                                }
                                this.j |= 4;
                                continue;
                            }
                            case 34: {
                                if((this.j & 8) == 8) {
                                    c c3 = this.n;
                                    c3.getClass();
                                    a0 = c.g(c3);
                                }
                                c c4 = (c)e0.g(c.p, h0);
                                this.n = c4;
                                if(a0 != null) {
                                    a0.g(c4);
                                    this.n = a0.e();
                                }
                                this.j |= 8;
                                continue;
                            }
                            case 42: {
                                if((this.j & 16) == 16) {
                                    c c1 = this.o;
                                    c1.getClass();
                                    a0 = c.g(c1);
                                }
                                c c2 = (c)e0.g(c.p, h0);
                                this.o = c2;
                                if(a0 != null) {
                                    a0.g(c2);
                                    this.o = a0.e();
                                }
                                this.j |= 16;
                                continue;
                            }
                            default: {
                                if(e0.q(v1, f0)) {
                                    continue;
                                }
                            }
                        }
                    }
                    try {
                        try {
                            z = true;
                            continue;
                        }
                        catch(r r0) {
                        }
                        catch(IOException iOException0) {
                            goto label_89;
                        }
                        r0.i = this;
                        throw r0;
                    label_89:
                        r r1 = new r(iOException0.getMessage());
                        r1.i = this;
                        throw r1;
                    }
                    catch(Throwable throwable0) {
                    }
                }
                catch(r r0) {
                    r0.i = this;
                    throw r0;
                }
                catch(IOException iOException0) {
                    goto label_89;
                }
                catch(Throwable throwable0) {
                }
                try {
                    f0.j();
                    throw throwable0;
                }
                catch(IOException unused_ex) {
                    throw throwable0;
                }
                catch(Throwable throwable1) {
                }
                throw throwable1;
            }
            try {
                f0.j();
            }
            catch(IOException unused_ex) {
            }
        }
        finally {
            this.i = c0.c();
        }
    }

    @Override  // m2.a
    public final int a() {
        int v = this.q;
        if(v != -1) {
            return v;
        }
        int v1 = (this.j & 1) == 1 ? f.e(1, this.k) : 0;
        if((this.j & 2) == 2) {
            v1 += f.e(2, this.l);
        }
        if((this.j & 4) == 4) {
            v1 += f.e(3, this.m);
        }
        if((this.j & 8) == 8) {
            v1 += f.e(4, this.n);
        }
        if((this.j & 16) == 16) {
            v1 += f.e(5, this.o);
        }
        int v2 = this.i.size() + v1;
        this.q = v2;
        return v2;
    }

    @Override  // m2.a
    public final j b() {
        return j2.d.e();
    }

    @Override  // m2.a
    public final j c() {
        j j0 = j2.d.e();
        ((j2.d)j0).f(this);
        return j0;
    }

    @Override  // m2.a
    public final void d(f f0) {
        this.a();
        if((this.j & 1) == 1) {
            f0.q(1, this.k);
        }
        if((this.j & 2) == 2) {
            f0.q(2, this.l);
        }
        if((this.j & 4) == 4) {
            f0.q(3, this.m);
        }
        if((this.j & 8) == 8) {
            f0.q(4, this.n);
        }
        if((this.j & 16) == 16) {
            f0.q(5, this.o);
        }
        f0.t(this.i);
    }

    @Override  // m2.v
    public final boolean isInitialized() {
        if(this.p == 1) {
            return true;
        }
        this.p = 1;
        return true;
    }
}

