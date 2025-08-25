package g2;

import java.io.IOException;
import m2.c;
import m2.d;
import m2.e;
import m2.f;
import m2.h;
import m2.j;
import m2.l;
import m2.r;

public final class t extends l {
    public final d j;
    public int k;
    public int l;
    public byte m;
    public int n;
    public static final t o;
    public static final a p;

    static {
        t.p = new a(7);
        t t0 = new t();
        t.o = t0;
        t0.l = 0;
    }

    public t() {
        this.m = -1;
        this.n = -1;
        this.j = d.i;
    }

    public t(s s0) {
        super(s0);
        this.m = -1;
        this.n = -1;
        this.j = s0.i;
    }

    public t(e e0, h h0) {
        this.m = -1;
        this.n = -1;
        this.l = 0;
        c c0 = new c();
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
                                break;
                            }
                            default: {
                                if(!this.l(e0, f0, h0, v1)) {
                                    z = true;
                                    continue;
                                }
                                continue;
                            }
                        }
                        this.k |= 1;
                        this.l = e0.k();
                        continue;
                    }
                    catch(r r0) {
                    }
                    catch(IOException iOException0) {
                        goto label_24;
                    }
                    r0.i = this;
                    throw r0;
                label_24:
                    r r1 = new r(iOException0.getMessage());
                    r1.i = this;
                    throw r1;
                }
                catch(Throwable throwable0) {
                }
                try {
                    f0.j();
                    goto label_32;
                }
                catch(IOException unused_ex) {
                    goto label_32;
                }
                catch(Throwable throwable1) {
                }
                throw throwable1;
            label_32:
                this.k();
                throw throwable0;
            }
            try {
                f0.j();
            }
            catch(IOException unused_ex) {
            }
        }
        finally {
            this.j = c0.c();
        }
        this.k();
    }

    @Override  // m2.a
    public final int a() {
        int v = this.n;
        if(v != -1) {
            return v;
        }
        int v1 = (this.k & 1) == 1 ? f.c(1, this.l) : 0;
        int v2 = this.h();
        int v3 = this.j.size() + (v2 + v1);
        this.n = v3;
        return v3;
    }

    @Override  // m2.a
    public final j b() {
        return new s();  // 初始化器: Lm2/k;-><init>()V
    }

    @Override  // m2.a
    public final j c() {
        j j0 = new s();  // 初始化器: Lm2/k;-><init>()V
        ((s)j0).e(this);
        return j0;
    }

    @Override  // m2.a
    public final void d(f f0) {
        this.a();
        e2.c c0 = new e2.c(this);
        if((this.k & 1) == 1) {
            f0.o(1, this.l);
        }
        c0.H0(200, f0);
        f0.t(this.j);
    }

    @Override  // m2.v
    public final m2.a getDefaultInstanceForType() {
        return t.o;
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
        if(!this.g()) {
            this.m = 0;
            return false;
        }
        this.m = 1;
        return true;
    }
}

