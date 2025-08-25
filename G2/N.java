package g2;

import j..util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m2.c;
import m2.d;
import m2.e;
import m2.f;
import m2.h;
import m2.j;
import m2.o;

public final class n extends o {
    public final d i;
    public List j;
    public byte k;
    public int l;
    public static final n m;
    public static final a n;

    static {
        n.n = new a(5);
        n n0 = new n();
        n.m = n0;
        n0.j = Collections.EMPTY_LIST;
    }

    public n() {
        this.k = -1;
        this.l = -1;
        this.i = d.i;
    }

    public n(m m0) {
        this.k = -1;
        this.l = -1;
        this.i = m0.i;
    }

    public n(e e0, h h0) {
        this.k = -1;
        this.l = -1;
        this.j = Collections.EMPTY_LIST;
        c c0 = new c();
        f f0 = f.k(c0, 1);
        boolean z = false;
        boolean z1 = false;
        while(!z1) {
            try {
                try {
                    int v = e0.n();
                    switch(v) {
                        case 0: {
                            z1 = true;
                            continue;
                        }
                        case 10: {
                            break;
                        }
                        default: {
                            if(!e0.q(v, f0)) {
                                z1 = true;
                                continue;
                            }
                            continue;
                        }
                    }
                    if(!z) {
                        this.j = new ArrayList();
                        z = true;
                    }
                    this.j.add(e0.g(r.r, h0));
                    continue;
                }
                catch(m2.r r0) {
                }
                catch(IOException iOException0) {
                    goto label_26;
                }
                r0.i = this;
                throw r0;
            label_26:
                m2.r r1 = new m2.r(iOException0.getMessage());
                r1.i = this;
                throw r1;
            }
            catch(Throwable throwable0) {
            }
            if(z) {
                this.j = DesugarCollections.unmodifiableList(this.j);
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
        if(z) {
            this.j = DesugarCollections.unmodifiableList(this.j);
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
        int v = this.l;
        if(v != -1) {
            return v;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < this.j.size(); ++v1) {
            v2 += f.e(1, ((m2.a)this.j.get(v1)));
        }
        int v3 = this.i.size() + v2;
        this.l = v3;
        return v3;
    }

    @Override  // m2.a
    public final j b() {
        j j0 = new m(0);
        j0.l = Collections.EMPTY_LIST;
        return j0;
    }

    @Override  // m2.a
    public final j c() {
        j j0 = new m(0);
        j0.l = Collections.EMPTY_LIST;
        ((m)j0).h(this);
        return j0;
    }

    @Override  // m2.a
    public final void d(f f0) {
        this.a();
        for(int v = 0; v < this.j.size(); ++v) {
            f0.q(1, ((m2.a)this.j.get(v)));
        }
        f0.t(this.i);
    }

    @Override  // m2.v
    public final boolean isInitialized() {
        int v = this.k;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        for(int v1 = 0; v1 < this.j.size(); ++v1) {
            if(!((r)this.j.get(v1)).isInitialized()) {
                this.k = 0;
                return false;
            }
        }
        this.k = 1;
        return true;
    }
}

