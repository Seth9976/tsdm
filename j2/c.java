package j2;

import g2.a;
import java.io.IOException;
import m2.d;
import m2.e;
import m2.f;
import m2.j;
import m2.o;
import m2.r;

public final class c extends o {
    public final d i;
    public int j;
    public int k;
    public int l;
    public byte m;
    public int n;
    public static final c o;
    public static final a p;

    static {
        c.p = new a(25);
        c c0 = new c();
        c.o = c0;
        c0.k = 0;
        c0.l = 0;
    }

    public c() {
        this.m = -1;
        this.n = -1;
        this.i = d.i;
    }

    public c(j2.a a0) {
        this.m = -1;
        this.n = -1;
        this.i = a0.i;
    }

    public c(e e0) {
        this.m = -1;
        this.n = -1;
        this.k = 0;
        this.l = 0;
        m2.c c0 = new m2.c();
        f f0 = f.k(c0, 1);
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
                            case 16: {
                                this.j |= 2;
                                this.l = e0.k();
                                continue;
                            }
                            default: {
                                if(!e0.q(v1, f0)) {
                                    z = true;
                                    continue;
                                }
                                continue;
                            }
                        }
                    }
                    catch(r r0) {
                    }
                    catch(IOException iOException0) {
                        goto label_28;
                    }
                    r0.i = this;
                    throw r0;
                label_28:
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
        int v1 = (this.j & 1) == 1 ? f.c(1, this.k) : 0;
        if((this.j & 2) == 2) {
            v1 += f.c(2, this.l);
        }
        int v2 = this.i.size() + v1;
        this.n = v2;
        return v2;
    }

    @Override  // m2.a
    public final j b() {
        return new j2.a(1);
    }

    @Override  // m2.a
    public final j c() {
        return c.g(this);
    }

    @Override  // m2.a
    public final void d(f f0) {
        this.a();
        if((this.j & 1) == 1) {
            f0.o(1, this.k);
        }
        if((this.j & 2) == 2) {
            f0.o(2, this.l);
        }
        f0.t(this.i);
    }

    public static j2.a g(c c0) {
        j2.a a0 = new j2.a(1);
        a0.g(c0);
        return a0;
    }

    @Override  // m2.v
    public final boolean isInitialized() {
        if(this.m == 1) {
            return true;
        }
        this.m = 1;
        return true;
    }
}

