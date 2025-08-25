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
import m2.l;
import m2.r;

public final class y extends l {
    public byte A;
    public int B;
    public static final y C;
    public static final a D;
    public final d j;
    public int k;
    public int l;
    public int m;
    public int n;
    public Q o;
    public int p;
    public List q;
    public Q r;
    public int s;
    public List t;
    public List u;
    public int v;
    public List w;
    public X x;
    public List y;
    public n z;

    static {
        y.D = new a(9);
        y y0 = new y();
        y.C = y0;
        y0.n();
    }

    public y() {
        this.v = -1;
        this.A = -1;
        this.B = -1;
        this.j = d.i;
    }

    public y(x x0) {
        super(x0);
        this.v = -1;
        this.A = -1;
        this.B = -1;
        this.j = x0.i;
    }

    public y(e e0, h h0) {
        this.v = -1;
        this.A = -1;
        this.B = -1;
        this.n();
        c c0 = new c();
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
                        label_14:
                            z = true;
                            continue;
                        }
                        case 8: {
                            this.k |= 2;
                            this.m = e0.k();
                            continue;
                        }
                        case 16: {
                            this.k |= 4;
                            this.n = e0.k();
                            continue;
                        }
                        case 26: {
                            if((this.k & 8) == 8) {
                                Q q0 = this.o;
                                q0.getClass();
                                p0 = Q.p(q0);
                            }
                            Q q1 = (Q)e0.g(Q.C, h0);
                            this.o = q1;
                            if(p0 != null) {
                                p0.g(q1);
                                this.o = p0.e();
                            }
                            this.k |= 8;
                            continue;
                        }
                        case 34: {
                            if((v & 0x20) != 0x20) {
                                this.q = new ArrayList();
                                v |= 0x20;
                            }
                            this.q.add(e0.g(W.v, h0));
                            continue;
                        }
                        case 42: {
                            if((this.k & 0x20) == 0x20) {
                                Q q2 = this.r;
                                q2.getClass();
                                p0 = Q.p(q2);
                            }
                            Q q3 = (Q)e0.g(Q.C, h0);
                            this.r = q3;
                            if(p0 != null) {
                                p0.g(q3);
                                this.r = p0.e();
                            }
                            this.k |= 0x20;
                            continue;
                        }
                        case 50: {
                            if((v & 0x400) != 0x400) {
                                this.w = new ArrayList();
                                v |= 0x400;
                            }
                            this.w.add(e0.g(Z.u, h0));
                            continue;
                        }
                        case 56: {
                            this.k |= 16;
                            this.p = e0.k();
                            continue;
                        }
                        case 0x40: {
                            this.k |= 0x40;
                            this.s = e0.k();
                            continue;
                        }
                        case 72: {
                            this.k |= 1;
                            this.l = e0.k();
                            continue;
                        }
                        case 82: {
                            if((v & 0x100) != 0x100) {
                                this.t = new ArrayList();
                                v |= 0x100;
                            }
                            this.t.add(e0.g(Q.C, h0));
                            continue;
                        }
                        case 88: {
                            if((v & 0x200) != 0x200) {
                                this.u = new ArrayList();
                                v |= 0x200;
                            }
                            this.u.add(e0.k());
                            continue;
                        }
                        case 90: {
                            int v2 = e0.d(e0.k());
                            if((v & 0x200) != 0x200 && e0.b() > 0) {
                                this.u = new ArrayList();
                                v |= 0x200;
                            }
                            while(e0.b() > 0) {
                                this.u.add(e0.k());
                            }
                            e0.c(v2);
                            continue;
                        }
                        case 0xF2: {
                            if((this.k & 0x80) == 0x80) {
                                X x0 = this.x;
                                x0.getClass();
                                p0 = X.g(x0);
                            }
                            X x1 = (X)e0.g(X.p, h0);
                            this.x = x1;
                            if(p0 != null) {
                                ((g2.f)p0).j(x1);
                                this.x = ((g2.f)p0).f();
                            }
                            this.k |= 0x80;
                            continue;
                        }
                        case 0xF8: {
                            if((v & 0x1000) != 0x1000) {
                                this.y = new ArrayList();
                                v |= 0x1000;
                            }
                            this.y.add(e0.k());
                            continue;
                        }
                        case 0xFA: {
                            int v3 = e0.d(e0.k());
                            if((v & 0x1000) != 0x1000 && e0.b() > 0) {
                                this.y = new ArrayList();
                                v |= 0x1000;
                            }
                            while(e0.b() > 0) {
                                this.y.add(e0.k());
                            }
                            e0.c(v3);
                            continue;
                        }
                        case 0x102: {
                            if((this.k & 0x100) == 0x100) {
                                n n0 = this.z;
                                n0.getClass();
                                p0 = new m(0);
                                p0.l = Collections.EMPTY_LIST;
                                ((m)p0).h(n0);
                            }
                            n n1 = (n)e0.g(n.n, h0);
                            this.z = n1;
                            if(p0 != null) {
                                ((m)p0).h(n1);
                                this.z = ((m)p0).d();
                            }
                            break;
                        }
                        default: {
                            if(!this.l(e0, f0, h0, v1)) {
                                goto label_14;
                            }
                            continue;
                        }
                    }
                    this.k |= 0x100;
                    continue;
                }
                catch(r r0) {
                }
                catch(IOException iOException0) {
                    goto label_127;
                }
                r0.i = this;
                throw r0;
            label_127:
                r r1 = new r(iOException0.getMessage());
                r1.i = this;
                throw r1;
            }
            catch(Throwable throwable0) {
            }
            if((v & 0x20) == 0x20) {
                this.q = DesugarCollections.unmodifiableList(this.q);
            }
            if((v & 0x400) == 0x400) {
                this.w = DesugarCollections.unmodifiableList(this.w);
            }
            if((v & 0x100) == 0x100) {
                this.t = DesugarCollections.unmodifiableList(this.t);
            }
            if((v & 0x200) == 0x200) {
                this.u = DesugarCollections.unmodifiableList(this.u);
            }
            if((v & 0x1000) == 0x1000) {
                this.y = DesugarCollections.unmodifiableList(this.y);
            }
            try {
                f0.j();
                goto label_145;
            }
            catch(IOException unused_ex) {
                goto label_145;
            }
            catch(Throwable throwable1) {
            }
            this.j = c0.c();
            throw throwable1;
        label_145:
            this.j = c0.c();
            this.k();
            throw throwable0;
        }
        if((v & 0x20) == 0x20) {
            this.q = DesugarCollections.unmodifiableList(this.q);
        }
        if((v & 0x400) == 0x400) {
            this.w = DesugarCollections.unmodifiableList(this.w);
        }
        if((v & 0x100) == 0x100) {
            this.t = DesugarCollections.unmodifiableList(this.t);
        }
        if((v & 0x200) == 0x200) {
            this.u = DesugarCollections.unmodifiableList(this.u);
        }
        if((v & 0x1000) == 0x1000) {
            this.y = DesugarCollections.unmodifiableList(this.y);
        }
        try {
            f0.j();
            goto label_163;
        }
        catch(IOException unused_ex) {
            goto label_163;
        }
        catch(Throwable throwable2) {
        }
        this.j = c0.c();
        throw throwable2;
    label_163:
        this.j = c0.c();
        this.k();
    }

    @Override  // m2.a
    public final int a() {
        int v1 = this.B;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.k & 2) == 2 ? f.c(1, this.m) : 0;
        if((this.k & 4) == 4) {
            v2 += f.c(2, this.n);
        }
        if((this.k & 8) == 8) {
            v2 += f.e(3, this.o);
        }
        for(int v3 = 0; v3 < this.q.size(); ++v3) {
            v2 += f.e(4, ((m2.a)this.q.get(v3)));
        }
        if((this.k & 0x20) == 0x20) {
            v2 += f.e(5, this.r);
        }
        for(int v4 = 0; v4 < this.w.size(); ++v4) {
            v2 += f.e(6, ((m2.a)this.w.get(v4)));
        }
        if((this.k & 16) == 16) {
            v2 += f.c(7, this.p);
        }
        if((this.k & 0x40) == 0x40) {
            v2 += f.c(8, this.s);
        }
        if((this.k & 1) == 1) {
            v2 += f.c(9, this.l);
        }
        for(int v5 = 0; v5 < this.t.size(); ++v5) {
            v2 += f.e(10, ((m2.a)this.t.get(v5)));
        }
        int v7 = 0;
        for(int v6 = 0; v6 < this.u.size(); ++v6) {
            v7 += f.d(((int)(((Integer)this.u.get(v6)))));
        }
        int v8 = this.u.isEmpty() ? v2 + v7 : v2 + v7 + 1 + f.d(v7);
        this.v = v7;
        if((this.k & 0x80) == 0x80) {
            v8 += f.e(30, this.x);
        }
        int v9 = 0;
        for(int v = 0; v < this.y.size(); ++v) {
            v9 += f.d(((int)(((Integer)this.y.get(v)))));
        }
        int v10 = this.y.size() * 2 + (v8 + v9);
        if((this.k & 0x100) == 0x100) {
            v10 += f.e(0x20, this.z);
        }
        int v11 = this.h();
        int v12 = this.j.size() + (v11 + v10);
        this.B = v12;
        return v12;
    }

    @Override  // m2.a
    public final j b() {
        return x.f();
    }

    @Override  // m2.a
    public final j c() {
        j j0 = x.f();
        ((x)j0).g(this);
        return j0;
    }

    @Override  // m2.a
    public final void d(f f0) {
        this.a();
        e2.c c0 = new e2.c(this);
        if((this.k & 2) == 2) {
            f0.o(1, this.m);
        }
        if((this.k & 4) == 4) {
            f0.o(2, this.n);
        }
        if((this.k & 8) == 8) {
            f0.q(3, this.o);
        }
        for(int v1 = 0; v1 < this.q.size(); ++v1) {
            f0.q(4, ((m2.a)this.q.get(v1)));
        }
        if((this.k & 0x20) == 0x20) {
            f0.q(5, this.r);
        }
        for(int v2 = 0; v2 < this.w.size(); ++v2) {
            f0.q(6, ((m2.a)this.w.get(v2)));
        }
        if((this.k & 16) == 16) {
            f0.o(7, this.p);
        }
        if((this.k & 0x40) == 0x40) {
            f0.o(8, this.s);
        }
        if((this.k & 1) == 1) {
            f0.o(9, this.l);
        }
        for(int v3 = 0; v3 < this.t.size(); ++v3) {
            f0.q(10, ((m2.a)this.t.get(v3)));
        }
        if(this.u.size() > 0) {
            f0.x(90);
            f0.x(this.v);
        }
        for(int v4 = 0; v4 < this.u.size(); ++v4) {
            f0.p(((int)(((Integer)this.u.get(v4)))));
        }
        if((this.k & 0x80) == 0x80) {
            f0.q(30, this.x);
        }
        for(int v = 0; v < this.y.size(); ++v) {
            f0.o(0x1F, ((int)(((Integer)this.y.get(v)))));
        }
        if((this.k & 0x100) == 0x100) {
            f0.q(0x20, this.z);
        }
        c0.H0(19000, f0);
        f0.t(this.j);
    }

    @Override  // m2.v
    public final m2.a getDefaultInstanceForType() {
        return y.C;
    }

    @Override  // m2.v
    public final boolean isInitialized() {
        int v = this.A;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        int v1 = this.k;
        if((v1 & 4) == 4) {
            if((v1 & 8) == 8 && !this.o.isInitialized()) {
                this.A = 0;
                return false;
            }
            for(int v2 = 0; v2 < this.q.size(); ++v2) {
                if(!((W)this.q.get(v2)).isInitialized()) {
                    this.A = 0;
                    return false;
                }
            }
            if((this.k & 0x20) == 0x20 && !this.r.isInitialized()) {
                this.A = 0;
                return false;
            }
            for(int v3 = 0; v3 < this.t.size(); ++v3) {
                if(!((Q)this.t.get(v3)).isInitialized()) {
                    this.A = 0;
                    return false;
                }
            }
            for(int v4 = 0; v4 < this.w.size(); ++v4) {
                if(!((Z)this.w.get(v4)).isInitialized()) {
                    this.A = 0;
                    return false;
                }
            }
            if((this.k & 0x80) == 0x80 && !this.x.isInitialized()) {
                this.A = 0;
                return false;
            }
            if((this.k & 0x100) == 0x100 && !this.z.isInitialized()) {
                this.A = 0;
                return false;
            }
            if(!this.g()) {
                this.A = 0;
                return false;
            }
            this.A = 1;
            return true;
        }
        this.A = 0;
        return false;
    }

    public final void n() {
        this.l = 6;
        this.m = 6;
        this.n = 0;
        this.o = Q.B;
        this.p = 0;
        this.q = Collections.EMPTY_LIST;
        this.r = Q.B;
        this.s = 0;
        this.t = Collections.EMPTY_LIST;
        this.u = Collections.EMPTY_LIST;
        this.w = Collections.EMPTY_LIST;
        this.x = X.o;
        this.y = Collections.EMPTY_LIST;
        this.z = n.m;
    }
}

