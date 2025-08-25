package g2;

import java.io.IOException;
import m2.c;
import m2.d;
import m2.e;
import m2.f;
import m2.j;
import m2.o;
import m2.r;

public final class d0 extends o {
    public final d i;
    public int j;
    public int k;
    public int l;
    public b0 m;
    public int n;
    public int o;
    public c0 p;
    public byte q;
    public int r;
    public static final d0 s;
    public static final a t;

    static {
        d0.t = new a(22);
        d0 d00 = new d0();
        d0.s = d00;
        d00.k = 0;
        d00.l = 0;
        d00.m = b0.k;
        d00.n = 0;
        d00.o = 0;
        d00.p = c0.j;
    }

    public d0() {
        this.q = -1;
        this.r = -1;
        this.i = d.i;
    }

    public d0(a0 a00) {
        this.q = -1;
        this.r = -1;
        this.i = a00.i;
    }

    public d0(e e0) {
        this.q = -1;
        this.r = -1;
        this.k = 0;
        this.l = 0;
        b0 b00 = b0.k;
        this.m = b00;
        this.n = 0;
        this.o = 0;
        c0 c00 = c0.j;
        this.p = c00;
        c c0 = new c();
        f f0 = f.k(c0, 1);
        try {
            boolean z = false;
            while(!z) {
                try {
                    b0 b01 = null;
                    int v1 = e0.n();
                alab1:
                    switch(v1) {
                        case 0: {
                            z = true;
                            break;
                        }
                        case 8: {
                            this.j |= 1;
                            this.k = e0.k();
                            continue;
                        }
                        default: {
                            if(v1 == 16) {
                                this.j |= 2;
                                this.l = e0.k();
                                break;
                            }
                            else {
                                switch(v1) {
                                    case 24: {
                                        int v2 = e0.k();
                                        switch(v2) {
                                            case 0: {
                                                b01 = b0.j;
                                                break;
                                            }
                                            case 1: {
                                                b01 = b00;
                                                break;
                                            }
                                            case 2: {
                                                b01 = b0.l;
                                            }
                                        }
                                        if(b01 == null) {
                                            f0.x(24);
                                            f0.x(v2);
                                        }
                                        else {
                                            this.j |= 4;
                                            this.m = b01;
                                        }
                                        break alab1;
                                    }
                                    case 0x20: {
                                        this.j |= 8;
                                        this.n = e0.k();
                                        break alab1;
                                    }
                                    case 40: {
                                        this.j |= 16;
                                        this.o = e0.k();
                                        break alab1;
                                    }
                                    case 0x30: {
                                        int v3 = e0.k();
                                        switch(v3) {
                                            case 0: {
                                                b01 = c00;
                                                break;
                                            }
                                            case 1: {
                                                b01 = c0.k;
                                                break;
                                            }
                                            case 2: {
                                                b01 = c0.l;
                                            }
                                        }
                                        if(b01 == null) {
                                            f0.x(0x30);
                                            f0.x(v3);
                                        }
                                        else {
                                            this.j |= 0x20;
                                            this.p = b01;
                                        }
                                        break alab1;
                                    }
                                    default: {
                                        if(e0.q(v1, f0)) {
                                            break alab1;
                                        }
                                    }
                                }
                            }
                            z = true;
                            break;
                        }
                    }
                }
                catch(r r0) {
                    r0.i = this;
                    throw r0;
                }
                catch(IOException iOException0) {
                    goto label_79;
                }
                catch(Throwable throwable0) {
                    goto label_82;
                }
                continue;
                try {
                    try {
                        this.j |= 1;
                        this.k = e0.k();
                        continue;
                    }
                    catch(r r0) {
                    }
                    catch(IOException iOException0) {
                        goto label_79;
                    }
                    r0.i = this;
                    throw r0;
                label_79:
                    r r1 = new r(iOException0.getMessage());
                    r1.i = this;
                    throw r1;
                }
                catch(Throwable throwable0) {
                }
                try {
                label_82:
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
        int v = this.r;
        if(v != -1) {
            return v;
        }
        int v1 = (this.j & 1) == 1 ? f.c(1, this.k) : 0;
        if((this.j & 2) == 2) {
            v1 += f.c(2, this.l);
        }
        if((this.j & 4) == 4) {
            v1 += f.b(3, this.m.i);
        }
        if((this.j & 8) == 8) {
            v1 += f.c(4, this.n);
        }
        if((this.j & 16) == 16) {
            v1 += f.c(5, this.o);
        }
        if((this.j & 0x20) == 0x20) {
            v1 += f.b(6, this.p.i);
        }
        int v2 = this.i.size() + v1;
        this.r = v2;
        return v2;
    }

    @Override  // m2.a
    public final j b() {
        return a0.e();
    }

    @Override  // m2.a
    public final j c() {
        j j0 = a0.e();
        ((a0)j0).f(this);
        return j0;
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
        if((this.j & 4) == 4) {
            f0.n(3, this.m.i);
        }
        if((this.j & 8) == 8) {
            f0.o(4, this.n);
        }
        if((this.j & 16) == 16) {
            f0.o(5, this.o);
        }
        if((this.j & 0x20) == 0x20) {
            f0.n(6, this.p.i);
        }
        f0.t(this.i);
    }

    @Override  // m2.v
    public final boolean isInitialized() {
        if(this.q == 1) {
            return true;
        }
        this.q = 1;
        return true;
    }
}

