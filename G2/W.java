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
import m2.r;

public final class w extends o {
    public final d i;
    public int j;
    public int k;
    public int l;
    public v m;
    public Q n;
    public int o;
    public List p;
    public List q;
    public byte r;
    public int s;
    public static final w t;
    public static final a u;

    static {
        w.u = new a(8);
        w w0 = new w();
        w.t = w0;
        w0.k = 0;
        w0.l = 0;
        w0.m = v.j;
        w0.n = Q.B;
        w0.o = 0;
        w0.p = Collections.EMPTY_LIST;
        w0.q = Collections.EMPTY_LIST;
    }

    public w() {
        this.r = -1;
        this.s = -1;
        this.i = d.i;
    }

    public w(u u0) {
        this.r = -1;
        this.s = -1;
        this.i = u0.i;
    }

    public w(e e0, h h0) {
        v v4;
        this.r = -1;
        this.s = -1;
        this.k = 0;
        this.l = 0;
        v v0 = v.j;
        this.m = v0;
        this.n = Q.B;
        this.o = 0;
        this.p = Collections.EMPTY_LIST;
        this.q = Collections.EMPTY_LIST;
        c c0 = new c();
        f f0 = f.k(c0, 1);
        int v1 = 0;
        boolean z = false;
        while(!z) {
            try {
                int v2 = e0.n();
                P p0 = null;
                switch(v2) {
                    case 0: {
                    label_71:
                        z = true;
                        break;
                    }
                    case 8: {
                        this.j |= 1;
                        this.k = e0.k();
                        continue;
                    }
                    default: {
                        if(v2 == 16) {
                            this.j |= 2;
                            this.l = e0.k();
                        }
                        else {
                            switch(v2) {
                                case 24: {
                                    int v3 = e0.k();
                                    switch(v3) {
                                        case 0: {
                                            v4 = v0;
                                            break;
                                        }
                                        case 1: {
                                            v4 = v.k;
                                            break;
                                        }
                                        case 2: {
                                            v4 = v.l;
                                            break;
                                        }
                                        default: {
                                            v4 = null;
                                        }
                                    }
                                    if(v4 == null) {
                                        f0.x(24);
                                        f0.x(v3);
                                    }
                                    else {
                                        this.j |= 4;
                                        this.m = v4;
                                    }
                                    break;
                                }
                                case 34: {
                                    if((this.j & 8) == 8) {
                                        Q q0 = this.n;
                                        q0.getClass();
                                        p0 = Q.p(q0);
                                    }
                                    Q q1 = (Q)e0.g(Q.C, h0);
                                    this.n = q1;
                                    if(p0 != null) {
                                        p0.g(q1);
                                        this.n = p0.e();
                                    }
                                    this.j |= 8;
                                    break;
                                }
                                case 40: {
                                    this.j |= 16;
                                    this.o = e0.k();
                                    break;
                                }
                                default: {
                                    a a0 = w.u;
                                    switch(v2) {
                                        case 50: {
                                            if((v1 & 0x20) != 0x20) {
                                                this.p = new ArrayList();
                                                v1 |= 0x20;
                                            }
                                            this.p.add(e0.g(a0, h0));
                                            break;
                                        }
                                        case 58: {
                                            if((v1 & 0x40) != 0x40) {
                                                this.q = new ArrayList();
                                                v1 |= 0x40;
                                            }
                                            this.q.add(e0.g(a0, h0));
                                            break;
                                        }
                                        default: {
                                            if(e0.q(v2, f0)) {
                                                break;
                                            }
                                            goto label_71;
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    }
                }
            }
            catch(r r0) {
                r0.i = this;
                throw r0;
            }
            catch(IOException iOException0) {
                goto label_84;
            }
            catch(Throwable throwable0) {
                goto label_87;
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
                    goto label_84;
                }
                r0.i = this;
                throw r0;
            label_84:
                r r1 = new r(iOException0.getMessage());
                r1.i = this;
                throw r1;
            }
            catch(Throwable throwable0) {
            }
        label_87:
            if((v1 & 0x20) == 0x20) {
                this.p = DesugarCollections.unmodifiableList(this.p);
            }
            if((v1 & 0x40) == 0x40) {
                this.q = DesugarCollections.unmodifiableList(this.q);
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
        if((v1 & 0x20) == 0x20) {
            this.p = DesugarCollections.unmodifiableList(this.p);
        }
        if((v1 & 0x40) == 0x40) {
            this.q = DesugarCollections.unmodifiableList(this.q);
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
        int v1 = this.s;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.j & 1) == 1 ? f.c(1, this.k) : 0;
        if((this.j & 2) == 2) {
            v2 += f.c(2, this.l);
        }
        if((this.j & 4) == 4) {
            v2 += f.b(3, this.m.i);
        }
        if((this.j & 8) == 8) {
            v2 += f.e(4, this.n);
        }
        if((this.j & 16) == 16) {
            v2 += f.c(5, this.o);
        }
        for(int v3 = 0; v3 < this.p.size(); ++v3) {
            v2 += f.e(6, ((m2.a)this.p.get(v3)));
        }
        for(int v = 0; v < this.q.size(); ++v) {
            v2 += f.e(7, ((m2.a)this.q.get(v)));
        }
        int v4 = this.i.size() + v2;
        this.s = v4;
        return v4;
    }

    @Override  // m2.a
    public final j b() {
        return u.e();
    }

    @Override  // m2.a
    public final j c() {
        j j0 = u.e();
        ((u)j0).f(this);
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
            f0.q(4, this.n);
        }
        if((this.j & 16) == 16) {
            f0.o(5, this.o);
        }
        for(int v1 = 0; v1 < this.p.size(); ++v1) {
            f0.q(6, ((m2.a)this.p.get(v1)));
        }
        for(int v = 0; v < this.q.size(); ++v) {
            f0.q(7, ((m2.a)this.q.get(v)));
        }
        f0.t(this.i);
    }

    @Override  // m2.v
    public final boolean isInitialized() {
        int v = this.r;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        if((this.j & 8) == 8 && !this.n.isInitialized()) {
            this.r = 0;
            return false;
        }
        for(int v1 = 0; v1 < this.p.size(); ++v1) {
            if(!((w)this.p.get(v1)).isInitialized()) {
                this.r = 0;
                return false;
            }
        }
        for(int v2 = 0; v2 < this.q.size(); ++v2) {
            if(!((w)this.q.get(v2)).isInitialized()) {
                this.r = 0;
                return false;
            }
        }
        this.r = 1;
        return true;
    }
}

