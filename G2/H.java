package g2;

import O2.p;
import j..util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m2.a;
import m2.e;
import m2.k;
import m2.o;
import m2.r;

public final class h extends k {
    public List A;
    public int B;
    public Q C;
    public int D;
    public List E;
    public List F;
    public List G;
    public X H;
    public List I;
    public e0 J;
    public int l;
    public int m;
    public int n;
    public int o;
    public List p;
    public List q;
    public List r;
    public List s;
    public List t;
    public List u;
    public List v;
    public List w;
    public List x;
    public List y;
    public List z;

    @Override  // m2.j
    public final a a() {
        a a0 = this.e();
        if(!((j)a0).isInitialized()) {
            throw new p();
        }
        return a0;
    }

    @Override  // m2.j
    public final m2.j b(e e0, m2.h h0) {
        j j1;
        j j0;
        try {
            try {
                j0 = null;
                j.S.getClass();
                j1 = new j(e0, h0);
                goto label_14;
            }
            catch(r r0) {
                j j2 = (j)r0.i;
                try {
                    throw r0;
                }
                catch(Throwable throwable0) {
                    j0 = j2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(j0 != null) {
            this.g(j0);
        }
        throw throwable0;
    label_14:
        this.g(j1);
        return this;
    }

    @Override  // m2.j
    public final m2.j c(o o0) {
        this.g(((j)o0));
        return this;
    }

    @Override
    public final Object clone() {
        h h0 = h.f();
        h0.g(this.e());
        return h0;
    }

    public final j e() {
        j j0 = new j(this);
        int v = this.l;
        int v1 = (v & 1) == 1 ? 1 : 0;
        j0.l = this.m;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        j0.m = this.n;
        if((v & 4) == 4) {
            v1 |= 4;
        }
        j0.n = this.o;
        if((v & 8) == 8) {
            this.p = DesugarCollections.unmodifiableList(this.p);
            this.l &= -9;
        }
        j0.o = this.p;
        if((this.l & 16) == 16) {
            this.q = DesugarCollections.unmodifiableList(this.q);
            this.l &= -17;
        }
        j0.p = this.q;
        if((this.l & 0x20) == 0x20) {
            this.r = DesugarCollections.unmodifiableList(this.r);
            this.l &= -33;
        }
        j0.q = this.r;
        if((this.l & 0x40) == 0x40) {
            this.s = DesugarCollections.unmodifiableList(this.s);
            this.l &= -65;
        }
        j0.s = this.s;
        if((this.l & 0x80) == 0x80) {
            this.t = DesugarCollections.unmodifiableList(this.t);
            this.l &= 0xFFFFFF7F;
        }
        j0.u = this.t;
        if((this.l & 0x100) == 0x100) {
            this.u = DesugarCollections.unmodifiableList(this.u);
            this.l &= 0xFFFFFEFF;
        }
        j0.v = this.u;
        if((this.l & 0x200) == 0x200) {
            this.v = DesugarCollections.unmodifiableList(this.v);
            this.l &= 0xFFFFFDFF;
        }
        j0.x = this.v;
        if((this.l & 0x400) == 0x400) {
            this.w = DesugarCollections.unmodifiableList(this.w);
            this.l &= 0xFFFFFBFF;
        }
        j0.y = this.w;
        if((this.l & 0x800) == 0x800) {
            this.x = DesugarCollections.unmodifiableList(this.x);
            this.l &= 0xFFFFF7FF;
        }
        j0.z = this.x;
        if((this.l & 0x1000) == 0x1000) {
            this.y = DesugarCollections.unmodifiableList(this.y);
            this.l &= 0xFFFFEFFF;
        }
        j0.A = this.y;
        if((this.l & 0x2000) == 0x2000) {
            this.z = DesugarCollections.unmodifiableList(this.z);
            this.l &= 0xFFFFDFFF;
        }
        j0.B = this.z;
        if((this.l & 0x4000) == 0x4000) {
            this.A = DesugarCollections.unmodifiableList(this.A);
            this.l &= 0xFFFFBFFF;
        }
        j0.C = this.A;
        if((v & 0x8000) == 0x8000) {
            v1 |= 8;
        }
        j0.E = this.B;
        if((v & 0x10000) == 0x10000) {
            v1 |= 16;
        }
        j0.F = this.C;
        if((v & 0x20000) == 0x20000) {
            v1 |= 0x20;
        }
        j0.G = this.D;
        if((this.l & 0x40000) == 0x40000) {
            this.E = DesugarCollections.unmodifiableList(this.E);
            this.l &= 0xFFFBFFFF;
        }
        j0.H = this.E;
        if((this.l & 0x80000) == 0x80000) {
            this.F = DesugarCollections.unmodifiableList(this.F);
            this.l &= 0xFFF7FFFF;
        }
        j0.J = this.F;
        if((this.l & 0x100000) == 0x100000) {
            this.G = DesugarCollections.unmodifiableList(this.G);
            this.l &= 0xFFEFFFFF;
        }
        j0.K = this.G;
        if((v & 0x200000) == 0x200000) {
            v1 |= 0x40;
        }
        j0.M = this.H;
        if((this.l & 0x400000) == 0x400000) {
            this.I = DesugarCollections.unmodifiableList(this.I);
            this.l &= 0xFFBFFFFF;
        }
        j0.N = this.I;
        if((v & 0x800000) == 0x800000) {
            v1 |= 0x80;
        }
        j0.O = this.J;
        j0.k = v1;
        return j0;
    }

    public static h f() {
        h h0 = new h();  // 初始化器: Lm2/k;-><init>()V
        h0.m = 6;
        h0.p = Collections.EMPTY_LIST;
        h0.q = Collections.EMPTY_LIST;
        h0.r = Collections.EMPTY_LIST;
        h0.s = Collections.EMPTY_LIST;
        h0.t = Collections.EMPTY_LIST;
        h0.u = Collections.EMPTY_LIST;
        h0.v = Collections.EMPTY_LIST;
        h0.w = Collections.EMPTY_LIST;
        h0.x = Collections.EMPTY_LIST;
        h0.y = Collections.EMPTY_LIST;
        h0.z = Collections.EMPTY_LIST;
        h0.A = Collections.EMPTY_LIST;
        h0.C = Q.B;
        h0.E = Collections.EMPTY_LIST;
        h0.F = Collections.EMPTY_LIST;
        h0.G = Collections.EMPTY_LIST;
        h0.H = X.o;
        h0.I = Collections.EMPTY_LIST;
        h0.J = e0.m;
        return h0;
    }

    public final void g(j j0) {
        if(j0 == j.R) {
            return;
        }
        int v = j0.k;
        if((v & 1) == 1) {
            int v1 = j0.l;
            this.l |= 1;
            this.m = v1;
        }
        if((v & 2) == 2) {
            this.l |= 2;
            this.n = j0.m;
        }
        if((v & 4) == 4) {
            this.l |= 4;
            this.o = j0.n;
        }
        if(!j0.o.isEmpty()) {
            if(this.p.isEmpty()) {
                this.p = j0.o;
                this.l &= -9;
            }
            else {
                if((this.l & 8) != 8) {
                    this.p = new ArrayList(this.p);
                    this.l |= 8;
                }
                this.p.addAll(j0.o);
            }
        }
        if(!j0.p.isEmpty()) {
            if(this.q.isEmpty()) {
                this.q = j0.p;
                this.l &= -17;
            }
            else {
                if((this.l & 16) != 16) {
                    this.q = new ArrayList(this.q);
                    this.l |= 16;
                }
                this.q.addAll(j0.p);
            }
        }
        if(!j0.q.isEmpty()) {
            if(this.r.isEmpty()) {
                this.r = j0.q;
                this.l &= -33;
            }
            else {
                if((this.l & 0x20) != 0x20) {
                    this.r = new ArrayList(this.r);
                    this.l |= 0x20;
                }
                this.r.addAll(j0.q);
            }
        }
        if(!j0.s.isEmpty()) {
            if(this.s.isEmpty()) {
                this.s = j0.s;
                this.l &= -65;
            }
            else {
                if((this.l & 0x40) != 0x40) {
                    this.s = new ArrayList(this.s);
                    this.l |= 0x40;
                }
                this.s.addAll(j0.s);
            }
        }
        if(!j0.u.isEmpty()) {
            if(this.t.isEmpty()) {
                this.t = j0.u;
                this.l &= 0xFFFFFF7F;
            }
            else {
                if((this.l & 0x80) != 0x80) {
                    this.t = new ArrayList(this.t);
                    this.l |= 0x80;
                }
                this.t.addAll(j0.u);
            }
        }
        if(!j0.v.isEmpty()) {
            if(this.u.isEmpty()) {
                this.u = j0.v;
                this.l &= 0xFFFFFEFF;
            }
            else {
                if((this.l & 0x100) != 0x100) {
                    this.u = new ArrayList(this.u);
                    this.l |= 0x100;
                }
                this.u.addAll(j0.v);
            }
        }
        if(!j0.x.isEmpty()) {
            if(this.v.isEmpty()) {
                this.v = j0.x;
                this.l &= 0xFFFFFDFF;
            }
            else {
                if((this.l & 0x200) != 0x200) {
                    this.v = new ArrayList(this.v);
                    this.l |= 0x200;
                }
                this.v.addAll(j0.x);
            }
        }
        if(!j0.y.isEmpty()) {
            if(this.w.isEmpty()) {
                this.w = j0.y;
                this.l &= 0xFFFFFBFF;
            }
            else {
                if((this.l & 0x400) != 0x400) {
                    this.w = new ArrayList(this.w);
                    this.l |= 0x400;
                }
                this.w.addAll(j0.y);
            }
        }
        if(!j0.z.isEmpty()) {
            if(this.x.isEmpty()) {
                this.x = j0.z;
                this.l &= 0xFFFFF7FF;
            }
            else {
                if((this.l & 0x800) != 0x800) {
                    this.x = new ArrayList(this.x);
                    this.l |= 0x800;
                }
                this.x.addAll(j0.z);
            }
        }
        if(!j0.A.isEmpty()) {
            if(this.y.isEmpty()) {
                this.y = j0.A;
                this.l &= 0xFFFFEFFF;
            }
            else {
                if((this.l & 0x1000) != 0x1000) {
                    this.y = new ArrayList(this.y);
                    this.l |= 0x1000;
                }
                this.y.addAll(j0.A);
            }
        }
        if(!j0.B.isEmpty()) {
            if(this.z.isEmpty()) {
                this.z = j0.B;
                this.l &= 0xFFFFDFFF;
            }
            else {
                if((this.l & 0x2000) != 0x2000) {
                    this.z = new ArrayList(this.z);
                    this.l |= 0x2000;
                }
                this.z.addAll(j0.B);
            }
        }
        if(!j0.C.isEmpty()) {
            if(this.A.isEmpty()) {
                this.A = j0.C;
                this.l &= 0xFFFFBFFF;
            }
            else {
                if((this.l & 0x4000) != 0x4000) {
                    this.A = new ArrayList(this.A);
                    this.l |= 0x4000;
                }
                this.A.addAll(j0.C);
            }
        }
        int v2 = j0.k;
        if((v2 & 8) == 8) {
            this.l |= 0x8000;
            this.B = j0.E;
        }
        if((v2 & 16) == 16) {
            Q q0 = j0.F;
            if((this.l & 0x10000) == 0x10000) {
                Q q1 = this.C;
                if(q1 == Q.B) {
                    this.C = q0;
                }
                else {
                    P p0 = Q.p(q1);
                    p0.g(q0);
                    this.C = p0.e();
                }
            }
            else {
                this.C = q0;
            }
            this.l |= 0x10000;
        }
        if((j0.k & 0x20) == 0x20) {
            this.l |= 0x20000;
            this.D = j0.G;
        }
        if(!j0.H.isEmpty()) {
            if(this.E.isEmpty()) {
                this.E = j0.H;
                this.l &= 0xFFFBFFFF;
            }
            else {
                if((this.l & 0x40000) != 0x40000) {
                    this.E = new ArrayList(this.E);
                    this.l |= 0x40000;
                }
                this.E.addAll(j0.H);
            }
        }
        if(!j0.J.isEmpty()) {
            if(this.F.isEmpty()) {
                this.F = j0.J;
                this.l &= 0xFFF7FFFF;
            }
            else {
                if((this.l & 0x80000) != 0x80000) {
                    this.F = new ArrayList(this.F);
                    this.l |= 0x80000;
                }
                this.F.addAll(j0.J);
            }
        }
        if(!j0.K.isEmpty()) {
            if(this.G.isEmpty()) {
                this.G = j0.K;
                this.l &= 0xFFEFFFFF;
            }
            else {
                if((this.l & 0x100000) != 0x100000) {
                    this.G = new ArrayList(this.G);
                    this.l |= 0x100000;
                }
                this.G.addAll(j0.K);
            }
        }
        if((j0.k & 0x40) == 0x40) {
            X x0 = j0.M;
            if((this.l & 0x200000) == 0x200000) {
                X x1 = this.H;
                if(x1 == X.o) {
                    this.H = x0;
                }
                else {
                    f f0 = X.g(x1);
                    f0.j(x0);
                    this.H = f0.f();
                }
            }
            else {
                this.H = x0;
            }
            this.l |= 0x200000;
        }
        if(!j0.N.isEmpty()) {
            if(this.I.isEmpty()) {
                this.I = j0.N;
                this.l &= 0xFFBFFFFF;
            }
            else {
                if((this.l & 0x400000) != 0x400000) {
                    this.I = new ArrayList(this.I);
                    this.l |= 0x400000;
                }
                this.I.addAll(j0.N);
            }
        }
        if((j0.k & 0x80) == 0x80) {
            e0 e00 = j0.O;
            if((this.l & 0x800000) == 0x800000) {
                e0 e01 = this.J;
                if(e01 == e0.m) {
                    this.J = e00;
                }
                else {
                    m m0 = new m(2);
                    m0.l = Collections.EMPTY_LIST;
                    m0.k(e01);
                    m0.k(e00);
                    this.J = m0.g();
                }
            }
            else {
                this.J = e00;
            }
            this.l |= 0x800000;
        }
        this.d(j0);
        this.i = this.i.k(j0.j);
    }
}

