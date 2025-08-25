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
import m2.r;

public final class l extends m2.l {
    public final d j;
    public int k;
    public int l;
    public List m;
    public List n;
    public byte o;
    public int p;
    public static final l q;
    public static final a r;

    static {
        l.r = new a(4);
        l l0 = new l();
        l.q = l0;
        l0.l = 6;
        l0.m = Collections.EMPTY_LIST;
        l0.n = Collections.EMPTY_LIST;
    }

    public l() {
        this.o = -1;
        this.p = -1;
        this.j = d.i;
    }

    public l(k k0) {
        super(k0);
        this.o = -1;
        this.p = -1;
        this.j = k0.i;
    }

    public l(e e0, h h0) {
        this.o = -1;
        this.p = -1;
        this.l = 6;
        this.m = Collections.EMPTY_LIST;
        this.n = Collections.EMPTY_LIST;
        c c0 = new c();
        f f0 = f.k(c0, 1);
        int v = 0;
        boolean z = false;
        while(!z) {
            try {
                try {
                    int v1 = e0.n();
                    switch(v1) {
                        case 0: {
                        label_14:
                            z = true;
                            continue;
                        }
                        case 8: {
                            this.k |= 1;
                            this.l = e0.k();
                            continue;
                        }
                        case 18: {
                            if((v & 2) != 2) {
                                this.m = new ArrayList();
                                v |= 2;
                            }
                            this.m.add(e0.g(Z.u, h0));
                            continue;
                        }
                        case 0xF8: {
                            if((v & 4) != 4) {
                                this.n = new ArrayList();
                                v |= 4;
                            }
                            this.n.add(e0.k());
                            continue;
                        }
                        case 0xFA: {
                            int v2 = e0.d(e0.k());
                            if((v & 4) != 4 && e0.b() > 0) {
                                this.n = new ArrayList();
                                v |= 4;
                            }
                            while(e0.b() > 0) {
                                this.n.add(e0.k());
                            }
                            e0.c(v2);
                            continue;
                        }
                        default: {
                            if(!this.l(e0, f0, h0, v1)) {
                                goto label_14;
                            }
                            continue;
                        }
                    }
                }
                catch(r r0) {
                }
                catch(IOException iOException0) {
                    goto label_45;
                }
                r0.i = this;
                throw r0;
            label_45:
                r r1 = new r(iOException0.getMessage());
                r1.i = this;
                throw r1;
            }
            catch(Throwable throwable0) {
            }
            if((v & 2) == 2) {
                this.m = DesugarCollections.unmodifiableList(this.m);
            }
            if((v & 4) == 4) {
                this.n = DesugarCollections.unmodifiableList(this.n);
            }
            try {
                f0.j();
                goto label_57;
            }
            catch(IOException unused_ex) {
                goto label_57;
            }
            catch(Throwable throwable1) {
            }
            this.j = c0.c();
            throw throwable1;
        label_57:
            this.j = c0.c();
            this.k();
            throw throwable0;
        }
        if((v & 2) == 2) {
            this.m = DesugarCollections.unmodifiableList(this.m);
        }
        if((v & 4) == 4) {
            this.n = DesugarCollections.unmodifiableList(this.n);
        }
        try {
            f0.j();
            goto label_70;
        }
        catch(IOException unused_ex) {
            goto label_70;
        }
        catch(Throwable throwable2) {
        }
        this.j = c0.c();
        throw throwable2;
    label_70:
        this.j = c0.c();
        this.k();
    }

    @Override  // m2.a
    public final int a() {
        int v1 = this.p;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.k & 1) == 1 ? f.c(1, this.l) : 0;
        for(int v3 = 0; v3 < this.m.size(); ++v3) {
            v2 += f.e(2, ((m2.a)this.m.get(v3)));
        }
        int v4 = 0;
        for(int v = 0; v < this.n.size(); ++v) {
            v4 += f.d(((int)(((Integer)this.n.get(v)))));
        }
        int v5 = this.n.size();
        int v6 = this.h();
        int v7 = this.j.size() + (v6 + (v5 * 2 + (v2 + v4)));
        this.p = v7;
        return v7;
    }

    @Override  // m2.a
    public final j b() {
        return k.f();
    }

    @Override  // m2.a
    public final j c() {
        j j0 = k.f();
        ((k)j0).g(this);
        return j0;
    }

    @Override  // m2.a
    public final void d(f f0) {
        this.a();
        e2.c c0 = new e2.c(this);
        if((this.k & 1) == 1) {
            f0.o(1, this.l);
        }
        for(int v1 = 0; v1 < this.m.size(); ++v1) {
            f0.q(2, ((m2.a)this.m.get(v1)));
        }
        for(int v = 0; v < this.n.size(); ++v) {
            f0.o(0x1F, ((int)(((Integer)this.n.get(v)))));
        }
        c0.H0(19000, f0);
        f0.t(this.j);
    }

    @Override  // m2.v
    public final m2.a getDefaultInstanceForType() {
        return l.q;
    }

    @Override  // m2.v
    public final boolean isInitialized() {
        int v = this.o;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        for(int v1 = 0; v1 < this.m.size(); ++v1) {
            if(!((Z)this.m.get(v1)).isInitialized()) {
                this.o = 0;
                return false;
            }
        }
        if(!this.g()) {
            this.o = 0;
            return false;
        }
        this.o = 1;
        return true;
    }
}

