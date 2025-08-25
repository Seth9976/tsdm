package g2;

import j..util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m2.c;
import m2.d;
import m2.e;
import m2.h;
import m2.j;
import m2.o;
import m2.r;

public final class g extends o {
    public final d i;
    public int j;
    public int k;
    public List l;
    public byte m;
    public int n;
    public static final g o;
    public static final a p;

    static {
        g.p = new a(0);
        g g0 = new g();
        g.o = g0;
        g0.k = 0;
        g0.l = Collections.EMPTY_LIST;
    }

    public g() {
        this.m = -1;
        this.n = -1;
        this.i = d.i;
    }

    public g(f f0) {
        this.m = -1;
        this.n = -1;
        this.i = f0.i;
    }

    public g(e e0, h h0) {
        this.m = -1;
        this.n = -1;
        this.k = 0;
        this.l = Collections.EMPTY_LIST;
        c c0 = new c();
        m2.f f0 = m2.f.k(c0, 1);
        int v = 0;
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
                            if((v & 2) != 2) {
                                this.l = new ArrayList();
                                v = 2;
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
                    this.l.add(e0.g(g2.e.p, h0));
                    continue;
                }
                catch(r r0) {
                }
                catch(IOException iOException0) {
                    goto label_30;
                }
                r0.i = this;
                throw r0;
            label_30:
                r r1 = new r(iOException0.getMessage());
                r1.i = this;
                throw r1;
            }
            catch(Throwable throwable0) {
            }
            if((v & 2) == 2) {
                this.l = DesugarCollections.unmodifiableList(this.l);
            }
            try {
                f0.j();
                this.i = c0.c();
                throw throwable0;
            }
            catch(IOException unused_ex) {
                this.i = c0.c();
                throw throwable0;
            }
            catch(Throwable throwable1) {
            }
            this.i = c0.c();
            throw throwable1;
        }
        if((v & 2) == 2) {
            this.l = DesugarCollections.unmodifiableList(this.l);
        }
        try {
            f0.j();
        }
        catch(IOException unused_ex) {
            this.i = c0.c();
            return;
        }
        catch(Throwable throwable2) {
            this.i = c0.c();
            throw throwable2;
        }
        this.i = c0.c();
    }

    @Override  // m2.a
    public final int a() {
        int v1 = this.n;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.j & 1) == 1 ? m2.f.c(1, this.k) : 0;
        for(int v = 0; v < this.l.size(); ++v) {
            v2 += m2.f.e(2, ((m2.a)this.l.get(v)));
        }
        int v3 = this.i.size() + v2;
        this.n = v3;
        return v3;
    }

    @Override  // m2.a
    public final j b() {
        j j0 = new f(0);
        j0.l = Collections.EMPTY_LIST;
        return j0;
    }

    @Override  // m2.a
    public final j c() {
        j j0 = new f(0);
        j0.l = Collections.EMPTY_LIST;
        ((f)j0).i(this);
        return j0;
    }

    @Override  // m2.a
    public final void d(m2.f f0) {
        this.a();
        if((this.j & 1) == 1) {
            f0.o(1, this.k);
        }
        for(int v = 0; v < this.l.size(); ++v) {
            f0.q(2, ((m2.a)this.l.get(v)));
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
        if((this.j & 1) == 1) {
            for(int v1 = 0; v1 < this.l.size(); ++v1) {
                if(!((g2.e)this.l.get(v1)).isInitialized()) {
                    this.m = 0;
                    return false;
                }
            }
            this.m = 1;
            return true;
        }
        this.m = 0;
        return false;
    }
}

