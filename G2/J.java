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
import m2.l;
import m2.r;

public final class j extends l {
    public List A;
    public List B;
    public List C;
    public int D;
    public int E;
    public Q F;
    public int G;
    public List H;
    public int I;
    public List J;
    public List K;
    public int L;
    public X M;
    public List N;
    public e0 O;
    public byte P;
    public int Q;
    public static final j R;
    public static final a S;
    public final d j;
    public int k;
    public int l;
    public int m;
    public int n;
    public List o;
    public List p;
    public List q;
    public int r;
    public List s;
    public int t;
    public List u;
    public List v;
    public int w;
    public List x;
    public List y;
    public List z;

    static {
        j.S = new a(3);
        j j0 = new j();
        j.R = j0;
        j0.n();
    }

    public j() {
        this.r = -1;
        this.t = -1;
        this.w = -1;
        this.D = -1;
        this.I = -1;
        this.L = -1;
        this.P = -1;
        this.Q = -1;
        this.j = d.i;
    }

    public j(h h0) {
        super(h0);
        this.r = -1;
        this.t = -1;
        this.w = -1;
        this.D = -1;
        this.I = -1;
        this.L = -1;
        this.P = -1;
        this.Q = -1;
        this.j = h0.i;
    }

    public j(e e0, m2.h h0) {
        this.r = -1;
        this.t = -1;
        this.w = -1;
        this.D = -1;
        this.I = -1;
        this.L = -1;
        this.P = -1;
        this.Q = -1;
        this.n();
        c c0 = d.q();
        f f0 = f.k(c0, 1);
        int v = 0;
        boolean z = false;
        while(!z) {
            try {
                try {
                    int v1 = e0.n();
                    P p0 = null;
                    switch(v1) {
                        case 0: {
                        label_19:
                            z = true;
                            continue;
                        }
                        case 8: {
                            this.k |= 1;
                            this.l = e0.f();
                            continue;
                        }
                        case 16: {
                            if((v & 0x20) != 0x20) {
                                this.q = new ArrayList();
                                v |= 0x20;
                            }
                            this.q.add(e0.f());
                            continue;
                        }
                        case 18: {
                            int v2 = e0.d(e0.k());
                            if((v & 0x20) != 0x20 && e0.b() > 0) {
                                this.q = new ArrayList();
                                v |= 0x20;
                            }
                            while(e0.b() > 0) {
                                this.q.add(e0.f());
                            }
                            e0.c(v2);
                            continue;
                        }
                        case 24: {
                            this.k |= 2;
                            this.m = e0.f();
                            continue;
                        }
                        case 0x20: {
                            this.k |= 4;
                            this.n = e0.f();
                            continue;
                        }
                        case 42: {
                            if((v & 8) != 8) {
                                this.o = new ArrayList();
                                v |= 8;
                            }
                            this.o.add(e0.g(W.v, h0));
                            continue;
                        }
                        case 50: {
                            if((v & 16) != 16) {
                                this.p = new ArrayList();
                                v |= 16;
                            }
                            this.p.add(e0.g(Q.C, h0));
                            continue;
                        }
                        case 56: {
                            if((v & 0x40) != 0x40) {
                                this.s = new ArrayList();
                                v |= 0x40;
                            }
                            this.s.add(e0.f());
                            continue;
                        }
                        case 58: {
                            int v3 = e0.d(e0.k());
                            if((v & 0x40) != 0x40 && e0.b() > 0) {
                                this.s = new ArrayList();
                                v |= 0x40;
                            }
                            while(e0.b() > 0) {
                                this.s.add(e0.f());
                            }
                            e0.c(v3);
                            continue;
                        }
                        case 66: {
                            if((v & 0x200) != 0x200) {
                                this.x = new ArrayList();
                                v |= 0x200;
                            }
                            this.x.add(e0.g(g2.l.r, h0));
                            continue;
                        }
                        case 74: {
                            if((v & 0x400) != 0x400) {
                                this.y = new ArrayList();
                                v |= 0x400;
                            }
                            this.y.add(e0.g(y.D, h0));
                            continue;
                        }
                        case 82: {
                            if((v & 0x800) != 0x800) {
                                this.z = new ArrayList();
                                v |= 0x800;
                            }
                            this.z.add(e0.g(G.D, h0));
                            continue;
                        }
                        case 90: {
                            if((v & 0x1000) != 0x1000) {
                                this.A = new ArrayList();
                                v |= 0x1000;
                            }
                            this.A.add(e0.g(T.x, h0));
                            continue;
                        }
                        case 106: {
                            if((v & 0x2000) != 0x2000) {
                                this.B = new ArrayList();
                                v |= 0x2000;
                            }
                            this.B.add(e0.g(t.p, h0));
                            continue;
                        }
                        case 0x80: {
                            if((v & 0x4000) != 0x4000) {
                                this.C = new ArrayList();
                                v |= 0x4000;
                            }
                            this.C.add(e0.f());
                            continue;
                        }
                        case 130: {
                            int v4 = e0.d(e0.k());
                            if((v & 0x4000) != 0x4000 && e0.b() > 0) {
                                this.C = new ArrayList();
                                v |= 0x4000;
                            }
                            while(e0.b() > 0) {
                                this.C.add(e0.f());
                            }
                            e0.c(v4);
                            continue;
                        }
                        case 0x88: {
                            this.k |= 8;
                            this.E = e0.f();
                            continue;
                        }
                        case 0x92: {
                            if((this.k & 16) == 16) {
                                p0 = this.F.q();
                            }
                            Q q0 = (Q)e0.g(Q.C, h0);
                            this.F = q0;
                            if(p0 != null) {
                                p0.g(q0);
                                this.F = p0.e();
                            }
                            this.k |= 16;
                            continue;
                        }
                        case 0x98: {
                            this.k |= 0x20;
                            this.G = e0.f();
                            continue;
                        }
                        case 0xA2: {
                            if((v & 0x80) != 0x80) {
                                this.u = new ArrayList();
                                v |= 0x80;
                            }
                            this.u.add(e0.g(Q.C, h0));
                            continue;
                        }
                        case 0xA8: {
                            if((v & 0x100) != 0x100) {
                                this.v = new ArrayList();
                                v |= 0x100;
                            }
                            this.v.add(e0.f());
                            continue;
                        }
                        case 170: {
                            int v5 = e0.d(e0.k());
                            if((v & 0x100) != 0x100 && e0.b() > 0) {
                                this.v = new ArrayList();
                                v |= 0x100;
                            }
                            while(e0.b() > 0) {
                                this.v.add(e0.f());
                            }
                            e0.c(v5);
                            continue;
                        }
                        case 0xB0: {
                            if((v & 0x40000) != 0x40000) {
                                this.H = new ArrayList();
                                v |= 0x40000;
                            }
                            this.H.add(e0.f());
                            continue;
                        }
                        case 0xB2: {
                            int v6 = e0.d(e0.k());
                            if((v & 0x40000) != 0x40000 && e0.b() > 0) {
                                this.H = new ArrayList();
                                v |= 0x40000;
                            }
                            while(e0.b() > 0) {
                                this.H.add(e0.f());
                            }
                            e0.c(v6);
                            continue;
                        }
                        case 0xBA: {
                            if((v & 0x80000) != 0x80000) {
                                this.J = new ArrayList();
                                v |= 0x80000;
                            }
                            this.J.add(e0.g(Q.C, h0));
                            continue;
                        }
                        case 0xC0: {
                            if((v & 0x100000) != 0x100000) {
                                this.K = new ArrayList();
                                v |= 0x100000;
                            }
                            this.K.add(e0.f());
                            continue;
                        }
                        case 0xC2: {
                            int v7 = e0.d(e0.k());
                            if((v & 0x100000) != 0x100000 && e0.b() > 0) {
                                this.K = new ArrayList();
                                v |= 0x100000;
                            }
                            while(e0.b() > 0) {
                                this.K.add(e0.f());
                            }
                            e0.c(v7);
                            continue;
                        }
                        case 0xF2: {
                            if((this.k & 0x40) == 0x40) {
                                p0 = this.M.h();
                            }
                            X x0 = (X)e0.g(X.p, h0);
                            this.M = x0;
                            if(p0 != null) {
                                ((g2.f)p0).j(x0);
                                this.M = ((g2.f)p0).f();
                            }
                            this.k |= 0x40;
                            continue;
                        }
                        case 0xF8: {
                            if((v & 0x400000) != 0x400000) {
                                this.N = new ArrayList();
                                v |= 0x400000;
                            }
                            this.N.add(e0.f());
                            continue;
                        }
                        case 0xFA: {
                            int v8 = e0.d(e0.k());
                            if((v & 0x400000) != 0x400000 && e0.b() > 0) {
                                this.N = new ArrayList();
                                v |= 0x400000;
                            }
                            while(e0.b() > 0) {
                                this.N.add(e0.f());
                            }
                            e0.c(v8);
                            continue;
                        }
                        case 0x102: {
                            if((this.k & 0x80) == 0x80) {
                                p0 = this.O.g();
                            }
                            e0 e00 = (e0)e0.g(e0.n, h0);
                            this.O = e00;
                            if(p0 != null) {
                                ((m)p0).k(e00);
                                this.O = ((m)p0).g();
                            }
                            this.k |= 0x80;
                            break;
                        }
                        default: {
                            if(!this.l(e0, f0, h0, v1)) {
                                goto label_19;
                            }
                        }
                    }
                }
                catch(r r0) {
                    r0.i = this;
                    throw r0;
                }
                catch(IOException iOException0) {
                    r r1 = new r(iOException0.getMessage());
                    r1.i = this;
                    throw r1;
                }
            }
            catch(Throwable throwable0) {
                if((v & 0x20) == 0x20) {
                    this.q = DesugarCollections.unmodifiableList(this.q);
                }
                if((v & 8) == 8) {
                    this.o = DesugarCollections.unmodifiableList(this.o);
                }
                if((v & 16) == 16) {
                    this.p = DesugarCollections.unmodifiableList(this.p);
                }
                if((v & 0x40) == 0x40) {
                    this.s = DesugarCollections.unmodifiableList(this.s);
                }
                if((v & 0x200) == 0x200) {
                    this.x = DesugarCollections.unmodifiableList(this.x);
                }
                if((v & 0x400) == 0x400) {
                    this.y = DesugarCollections.unmodifiableList(this.y);
                }
                if((v & 0x800) == 0x800) {
                    this.z = DesugarCollections.unmodifiableList(this.z);
                }
                if((v & 0x1000) == 0x1000) {
                    this.A = DesugarCollections.unmodifiableList(this.A);
                }
                if((v & 0x2000) == 0x2000) {
                    this.B = DesugarCollections.unmodifiableList(this.B);
                }
                if((v & 0x4000) == 0x4000) {
                    this.C = DesugarCollections.unmodifiableList(this.C);
                }
                if((v & 0x80) == 0x80) {
                    this.u = DesugarCollections.unmodifiableList(this.u);
                }
                if((v & 0x100) == 0x100) {
                    this.v = DesugarCollections.unmodifiableList(this.v);
                }
                if((v & 0x40000) == 0x40000) {
                    this.H = DesugarCollections.unmodifiableList(this.H);
                }
                if((v & 0x80000) == 0x80000) {
                    this.J = DesugarCollections.unmodifiableList(this.J);
                }
                if((v & 0x100000) == 0x100000) {
                    this.K = DesugarCollections.unmodifiableList(this.K);
                }
                if((v & 0x400000) == 0x400000) {
                    this.N = DesugarCollections.unmodifiableList(this.N);
                }
                try {
                    f0.j();
                }
                catch(IOException throwable1) {
                    this.j = c0.c();
                    throw throwable1;
                }
                catch(Throwable unused_ex) {
                }
                this.j = c0.c();
                this.k();
                throw throwable0;
            }
        }
        if((v & 0x20) == 0x20) {
            this.q = DesugarCollections.unmodifiableList(this.q);
        }
        if((v & 8) == 8) {
            this.o = DesugarCollections.unmodifiableList(this.o);
        }
        if((v & 16) == 16) {
            this.p = DesugarCollections.unmodifiableList(this.p);
        }
        if((v & 0x40) == 0x40) {
            this.s = DesugarCollections.unmodifiableList(this.s);
        }
        if((v & 0x200) == 0x200) {
            this.x = DesugarCollections.unmodifiableList(this.x);
        }
        if((v & 0x400) == 0x400) {
            this.y = DesugarCollections.unmodifiableList(this.y);
        }
        if((v & 0x800) == 0x800) {
            this.z = DesugarCollections.unmodifiableList(this.z);
        }
        if((v & 0x1000) == 0x1000) {
            this.A = DesugarCollections.unmodifiableList(this.A);
        }
        if((v & 0x2000) == 0x2000) {
            this.B = DesugarCollections.unmodifiableList(this.B);
        }
        if((v & 0x4000) == 0x4000) {
            this.C = DesugarCollections.unmodifiableList(this.C);
        }
        if((v & 0x80) == 0x80) {
            this.u = DesugarCollections.unmodifiableList(this.u);
        }
        if((v & 0x100) == 0x100) {
            this.v = DesugarCollections.unmodifiableList(this.v);
        }
        if((v & 0x40000) == 0x40000) {
            this.H = DesugarCollections.unmodifiableList(this.H);
        }
        if((v & 0x80000) == 0x80000) {
            this.J = DesugarCollections.unmodifiableList(this.J);
        }
        if((v & 0x100000) == 0x100000) {
            this.K = DesugarCollections.unmodifiableList(this.K);
        }
        if((v & 0x400000) == 0x400000) {
            this.N = DesugarCollections.unmodifiableList(this.N);
        }
        try {
            f0.j();
        }
        catch(IOException throwable2) {
            this.j = c0.c();
            throw throwable2;
        }
        catch(Throwable unused_ex) {
        }
        this.j = c0.c();
        this.k();
    }

    @Override  // m2.a
    public final int a() {
        int v1 = this.Q;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.k & 1) == 1 ? f.c(1, this.l) : 0;
        int v4 = 0;
        for(int v3 = 0; v3 < this.q.size(); ++v3) {
            v4 += f.d(((int)(((Integer)this.q.get(v3)))));
        }
        int v5 = this.q.isEmpty() ? v2 + v4 : v2 + v4 + 1 + f.d(v4);
        this.r = v4;
        if((this.k & 2) == 2) {
            v5 += f.c(3, this.m);
        }
        if((this.k & 4) == 4) {
            v5 += f.c(4, this.n);
        }
        for(int v6 = 0; v6 < this.o.size(); ++v6) {
            v5 += f.e(5, ((m2.a)this.o.get(v6)));
        }
        for(int v7 = 0; v7 < this.p.size(); ++v7) {
            v5 += f.e(6, ((m2.a)this.p.get(v7)));
        }
        int v9 = 0;
        for(int v8 = 0; v8 < this.s.size(); ++v8) {
            v9 += f.d(((int)(((Integer)this.s.get(v8)))));
        }
        int v10 = this.s.isEmpty() ? v5 + v9 : v5 + v9 + 1 + f.d(v9);
        this.t = v9;
        for(int v11 = 0; v11 < this.x.size(); ++v11) {
            v10 += f.e(8, ((m2.a)this.x.get(v11)));
        }
        for(int v12 = 0; v12 < this.y.size(); ++v12) {
            v10 += f.e(9, ((m2.a)this.y.get(v12)));
        }
        for(int v13 = 0; v13 < this.z.size(); ++v13) {
            v10 += f.e(10, ((m2.a)this.z.get(v13)));
        }
        for(int v14 = 0; v14 < this.A.size(); ++v14) {
            v10 += f.e(11, ((m2.a)this.A.get(v14)));
        }
        for(int v15 = 0; v15 < this.B.size(); ++v15) {
            v10 += f.e(13, ((m2.a)this.B.get(v15)));
        }
        int v17 = 0;
        for(int v16 = 0; v16 < this.C.size(); ++v16) {
            v17 += f.d(((int)(((Integer)this.C.get(v16)))));
        }
        int v18 = this.C.isEmpty() ? v10 + v17 : v10 + v17 + 2 + f.d(v17);
        this.D = v17;
        if((this.k & 8) == 8) {
            v18 += f.c(17, this.E);
        }
        if((this.k & 16) == 16) {
            v18 += f.e(18, this.F);
        }
        if((this.k & 0x20) == 0x20) {
            v18 += f.c(19, this.G);
        }
        for(int v19 = 0; v19 < this.u.size(); ++v19) {
            v18 += f.e(20, ((m2.a)this.u.get(v19)));
        }
        int v21 = 0;
        for(int v20 = 0; v20 < this.v.size(); ++v20) {
            v21 += f.d(((int)(((Integer)this.v.get(v20)))));
        }
        int v22 = this.v.isEmpty() ? v18 + v21 : v18 + v21 + 2 + f.d(v21);
        this.w = v21;
        int v24 = 0;
        for(int v23 = 0; v23 < this.H.size(); ++v23) {
            v24 += f.d(((int)(((Integer)this.H.get(v23)))));
        }
        int v25 = this.H.isEmpty() ? v22 + v24 : v22 + v24 + 2 + f.d(v24);
        this.I = v24;
        for(int v26 = 0; v26 < this.J.size(); ++v26) {
            v25 += f.e(23, ((m2.a)this.J.get(v26)));
        }
        int v28 = 0;
        for(int v27 = 0; v27 < this.K.size(); ++v27) {
            v28 += f.d(((int)(((Integer)this.K.get(v27)))));
        }
        int v29 = this.K.isEmpty() ? v25 + v28 : v25 + v28 + 2 + f.d(v28);
        this.L = v28;
        if((this.k & 0x40) == 0x40) {
            v29 += f.e(30, this.M);
        }
        int v30 = 0;
        for(int v = 0; v < this.N.size(); ++v) {
            v30 += f.d(((int)(((Integer)this.N.get(v)))));
        }
        int v31 = this.N.size() * 2 + (v29 + v30);
        if((this.k & 0x80) == 0x80) {
            v31 += f.e(0x20, this.O);
        }
        int v32 = this.h();
        int v33 = this.j.size() + (v32 + v31);
        this.Q = v33;
        return v33;
    }

    @Override  // m2.a
    public final m2.j b() {
        return h.f();
    }

    @Override  // m2.a
    public final m2.j c() {
        m2.j j0 = h.f();
        ((h)j0).g(this);
        return j0;
    }

    @Override  // m2.a
    public final void d(f f0) {
        this.a();
        e2.c c0 = new e2.c(this);
        if((this.k & 1) == 1) {
            f0.o(1, this.l);
        }
        if(this.q.size() > 0) {
            f0.x(18);
            f0.x(this.r);
        }
        for(int v1 = 0; v1 < this.q.size(); ++v1) {
            f0.p(((int)(((Integer)this.q.get(v1)))));
        }
        if((this.k & 2) == 2) {
            f0.o(3, this.m);
        }
        if((this.k & 4) == 4) {
            f0.o(4, this.n);
        }
        for(int v2 = 0; v2 < this.o.size(); ++v2) {
            f0.q(5, ((m2.a)this.o.get(v2)));
        }
        for(int v3 = 0; v3 < this.p.size(); ++v3) {
            f0.q(6, ((m2.a)this.p.get(v3)));
        }
        if(this.s.size() > 0) {
            f0.x(58);
            f0.x(this.t);
        }
        for(int v4 = 0; v4 < this.s.size(); ++v4) {
            f0.p(((int)(((Integer)this.s.get(v4)))));
        }
        for(int v5 = 0; v5 < this.x.size(); ++v5) {
            f0.q(8, ((m2.a)this.x.get(v5)));
        }
        for(int v6 = 0; v6 < this.y.size(); ++v6) {
            f0.q(9, ((m2.a)this.y.get(v6)));
        }
        for(int v7 = 0; v7 < this.z.size(); ++v7) {
            f0.q(10, ((m2.a)this.z.get(v7)));
        }
        for(int v8 = 0; v8 < this.A.size(); ++v8) {
            f0.q(11, ((m2.a)this.A.get(v8)));
        }
        for(int v9 = 0; v9 < this.B.size(); ++v9) {
            f0.q(13, ((m2.a)this.B.get(v9)));
        }
        if(this.C.size() > 0) {
            f0.x(130);
            f0.x(this.D);
        }
        for(int v10 = 0; v10 < this.C.size(); ++v10) {
            f0.p(((int)(((Integer)this.C.get(v10)))));
        }
        if((this.k & 8) == 8) {
            f0.o(17, this.E);
        }
        if((this.k & 16) == 16) {
            f0.q(18, this.F);
        }
        if((this.k & 0x20) == 0x20) {
            f0.o(19, this.G);
        }
        for(int v11 = 0; v11 < this.u.size(); ++v11) {
            f0.q(20, ((m2.a)this.u.get(v11)));
        }
        if(this.v.size() > 0) {
            f0.x(170);
            f0.x(this.w);
        }
        for(int v12 = 0; v12 < this.v.size(); ++v12) {
            f0.p(((int)(((Integer)this.v.get(v12)))));
        }
        if(this.H.size() > 0) {
            f0.x(0xB2);
            f0.x(this.I);
        }
        for(int v13 = 0; v13 < this.H.size(); ++v13) {
            f0.p(((int)(((Integer)this.H.get(v13)))));
        }
        for(int v14 = 0; v14 < this.J.size(); ++v14) {
            f0.q(23, ((m2.a)this.J.get(v14)));
        }
        if(this.K.size() > 0) {
            f0.x(0xC2);
            f0.x(this.L);
        }
        for(int v15 = 0; v15 < this.K.size(); ++v15) {
            f0.p(((int)(((Integer)this.K.get(v15)))));
        }
        if((this.k & 0x40) == 0x40) {
            f0.q(30, this.M);
        }
        for(int v = 0; v < this.N.size(); ++v) {
            f0.o(0x1F, ((int)(((Integer)this.N.get(v)))));
        }
        if((this.k & 0x80) == 0x80) {
            f0.q(0x20, this.O);
        }
        c0.H0(19000, f0);
        f0.t(this.j);
    }

    @Override  // m2.v
    public final m2.a getDefaultInstanceForType() {
        return j.R;
    }

    @Override  // m2.v
    public final boolean isInitialized() {
        int v = this.P;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        if((this.k & 2) == 2) {
            for(int v1 = 0; v1 < this.o.size(); ++v1) {
                if(!((W)this.o.get(v1)).isInitialized()) {
                    this.P = 0;
                    return false;
                }
            }
            for(int v2 = 0; v2 < this.p.size(); ++v2) {
                if(!((Q)this.p.get(v2)).isInitialized()) {
                    this.P = 0;
                    return false;
                }
            }
            for(int v3 = 0; v3 < this.u.size(); ++v3) {
                if(!((Q)this.u.get(v3)).isInitialized()) {
                    this.P = 0;
                    return false;
                }
            }
            for(int v4 = 0; v4 < this.x.size(); ++v4) {
                if(!((g2.l)this.x.get(v4)).isInitialized()) {
                    this.P = 0;
                    return false;
                }
            }
            for(int v5 = 0; v5 < this.y.size(); ++v5) {
                if(!((y)this.y.get(v5)).isInitialized()) {
                    this.P = 0;
                    return false;
                }
            }
            for(int v6 = 0; v6 < this.z.size(); ++v6) {
                if(!((G)this.z.get(v6)).isInitialized()) {
                    this.P = 0;
                    return false;
                }
            }
            for(int v7 = 0; v7 < this.A.size(); ++v7) {
                if(!((T)this.A.get(v7)).isInitialized()) {
                    this.P = 0;
                    return false;
                }
            }
            for(int v8 = 0; v8 < this.B.size(); ++v8) {
                if(!((t)this.B.get(v8)).isInitialized()) {
                    this.P = 0;
                    return false;
                }
            }
            if((this.k & 16) == 16 && !this.F.isInitialized()) {
                this.P = 0;
                return false;
            }
            for(int v9 = 0; v9 < this.J.size(); ++v9) {
                if(!((Q)this.J.get(v9)).isInitialized()) {
                    this.P = 0;
                    return false;
                }
            }
            if((this.k & 0x40) == 0x40 && !this.M.isInitialized()) {
                this.P = 0;
                return false;
            }
            if(!this.g()) {
                this.P = 0;
                return false;
            }
            this.P = 1;
            return true;
        }
        this.P = 0;
        return false;
    }

    public final void n() {
        this.l = 6;
        this.m = 0;
        this.n = 0;
        this.o = Collections.EMPTY_LIST;
        this.p = Collections.EMPTY_LIST;
        this.q = Collections.EMPTY_LIST;
        this.s = Collections.EMPTY_LIST;
        this.u = Collections.EMPTY_LIST;
        this.v = Collections.EMPTY_LIST;
        this.x = Collections.EMPTY_LIST;
        this.y = Collections.EMPTY_LIST;
        this.z = Collections.EMPTY_LIST;
        this.A = Collections.EMPTY_LIST;
        this.B = Collections.EMPTY_LIST;
        this.C = Collections.EMPTY_LIST;
        this.E = 0;
        this.F = Q.B;
        this.G = 0;
        this.H = Collections.EMPTY_LIST;
        this.J = Collections.EMPTY_LIST;
        this.K = Collections.EMPTY_LIST;
        this.M = X.o;
        this.N = Collections.EMPTY_LIST;
        this.O = e0.m;
    }
}

