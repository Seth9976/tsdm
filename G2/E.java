package g2;

import java.io.IOException;
import m2.c;
import m2.d;
import m2.h;
import m2.j;
import m2.o;
import m2.r;

public final class e extends o {
    public final d i;
    public int j;
    public int k;
    public g2.d l;
    public byte m;
    public int n;
    public static final e o;
    public static final a p;

    static {
        e.p = new a(1);
        e e0 = new e();
        e.o = e0;
        e0.k = 0;
        e0.l = g2.d.x;
    }

    public e() {
        this.m = -1;
        this.n = -1;
        this.i = d.i;
    }

    public e(f f0) {
        this.m = -1;
        this.n = -1;
        this.i = f0.i;
    }

    public e(m2.e e0, h h0) {
        b b0;
        this.m = -1;
        this.n = -1;
        this.k = 0;
        this.l = g2.d.x;
        c c0 = new c();
        m2.f f0 = m2.f.k(c0, 1);
        try {
            boolean z = false;
            while(!z) {
                try {
                    try {
                        int v1 = e0.n();
                        switch(v1) {
                            case 0: {
                                z = true;
                                continue;
                            }
                            case 8: {
                                this.j |= 1;
                                this.k = e0.k();
                                continue;
                            }
                            case 18: {
                                if((this.j & 2) == 2) {
                                    g2.d d0 = this.l;
                                    d0.getClass();
                                    b0 = b.e();
                                    b0.f(d0);
                                }
                                else {
                                    b0 = null;
                                }
                                g2.d d1 = (g2.d)e0.g(g2.d.y, h0);
                                this.l = d1;
                                if(b0 != null) {
                                    b0.f(d1);
                                    this.l = b0.d();
                                }
                                break;
                            }
                            default: {
                                if(!e0.q(v1, f0)) {
                                    z = true;
                                    continue;
                                }
                                continue;
                            }
                        }
                        this.j |= 2;
                        continue;
                    }
                    catch(r r0) {
                    }
                    catch(IOException iOException0) {
                        goto label_39;
                    }
                    r0.i = this;
                    throw r0;
                label_39:
                    r r1 = new r(iOException0.getMessage());
                    r1.i = this;
                    throw r1;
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
        int v = this.n;
        if(v != -1) {
            return v;
        }
        int v1 = (this.j & 1) == 1 ? m2.f.c(1, this.k) : 0;
        if((this.j & 2) == 2) {
            v1 += m2.f.e(2, this.l);
        }
        int v2 = this.i.size() + v1;
        this.n = v2;
        return v2;
    }

    @Override  // m2.a
    public final j b() {
        j j0 = new f(2);
        j0.l = g2.d.x;
        return j0;
    }

    @Override  // m2.a
    public final j c() {
        j j0 = new f(2);
        j0.l = g2.d.x;
        ((f)j0).h(this);
        return j0;
    }

    @Override  // m2.a
    public final void d(m2.f f0) {
        this.a();
        if((this.j & 1) == 1) {
            f0.o(1, this.k);
        }
        if((this.j & 2) == 2) {
            f0.q(2, this.l);
        }
        f0.t(this.i);
    }

    @Override  // m2.v
    public final boolean isInitialized() {
        int v = this.m;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        int v1 = this.j;
        if((v1 & 1) == 1) {
            if((v1 & 2) == 2) {
                if(!this.l.isInitialized()) {
                    this.m = 0;
                    return false;
                }
                this.m = 1;
                return true;
            }
            this.m = 0;
            return false;
        }
        this.m = 0;
        return false;
    }
}

