package g2;

import O2.p;
import j..util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m2.a;
import m2.e;
import m2.h;
import m2.j;
import m2.k;
import m2.o;
import m2.r;

public final class x extends k {
    public int l;
    public int m;
    public int n;
    public int o;
    public Q p;
    public int q;
    public List r;
    public Q s;
    public int t;
    public List u;
    public List v;
    public List w;
    public X x;
    public List y;
    public n z;

    @Override  // m2.j
    public final a a() {
        a a0 = this.e();
        if(!((y)a0).isInitialized()) {
            throw new p();
        }
        return a0;
    }

    @Override  // m2.j
    public final j b(e e0, h h0) {
        y y1;
        y y0;
        try {
            try {
                y0 = null;
                y.D.getClass();
                y1 = new y(e0, h0);
                goto label_14;
            }
            catch(r r0) {
                y y2 = (y)r0.i;
                try {
                    throw r0;
                }
                catch(Throwable throwable0) {
                    y0 = y2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(y0 != null) {
            this.g(y0);
        }
        throw throwable0;
    label_14:
        this.g(y1);
        return this;
    }

    @Override  // m2.j
    public final j c(o o0) {
        this.g(((y)o0));
        return this;
    }

    @Override
    public final Object clone() {
        x x0 = x.f();
        x0.g(this.e());
        return x0;
    }

    public final y e() {
        y y0 = new y(this);
        int v = this.l;
        int v1 = (v & 1) == 1 ? 1 : 0;
        y0.l = this.m;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        y0.m = this.n;
        if((v & 4) == 4) {
            v1 |= 4;
        }
        y0.n = this.o;
        if((v & 8) == 8) {
            v1 |= 8;
        }
        y0.o = this.p;
        if((v & 16) == 16) {
            v1 |= 16;
        }
        y0.p = this.q;
        if((v & 0x20) == 0x20) {
            this.r = DesugarCollections.unmodifiableList(this.r);
            this.l &= -33;
        }
        y0.q = this.r;
        if((v & 0x40) == 0x40) {
            v1 |= 0x20;
        }
        y0.r = this.s;
        if((v & 0x80) == 0x80) {
            v1 |= 0x40;
        }
        y0.s = this.t;
        if((this.l & 0x100) == 0x100) {
            this.u = DesugarCollections.unmodifiableList(this.u);
            this.l &= 0xFFFFFEFF;
        }
        y0.t = this.u;
        if((this.l & 0x200) == 0x200) {
            this.v = DesugarCollections.unmodifiableList(this.v);
            this.l &= 0xFFFFFDFF;
        }
        y0.u = this.v;
        if((this.l & 0x400) == 0x400) {
            this.w = DesugarCollections.unmodifiableList(this.w);
            this.l &= 0xFFFFFBFF;
        }
        y0.w = this.w;
        if((v & 0x800) == 0x800) {
            v1 |= 0x80;
        }
        y0.x = this.x;
        if((this.l & 0x1000) == 0x1000) {
            this.y = DesugarCollections.unmodifiableList(this.y);
            this.l &= 0xFFFFEFFF;
        }
        y0.y = this.y;
        if((v & 0x2000) == 0x2000) {
            v1 |= 0x100;
        }
        y0.z = this.z;
        y0.k = v1;
        return y0;
    }

    public static x f() {
        x x0 = new x();  // 初始化器: Lm2/k;-><init>()V
        x0.m = 6;
        x0.n = 6;
        x0.p = Q.B;
        x0.r = Collections.EMPTY_LIST;
        x0.s = Q.B;
        x0.u = Collections.EMPTY_LIST;
        x0.v = Collections.EMPTY_LIST;
        x0.w = Collections.EMPTY_LIST;
        x0.x = X.o;
        x0.y = Collections.EMPTY_LIST;
        x0.z = n.m;
        return x0;
    }

    public final void g(y y0) {
        if(y0 == y.C) {
            return;
        }
        int v = y0.k;
        if((v & 1) == 1) {
            int v1 = y0.l;
            this.l |= 1;
            this.m = v1;
        }
        if((v & 2) == 2) {
            this.l |= 2;
            this.n = y0.m;
        }
        if((v & 4) == 4) {
            this.l |= 4;
            this.o = y0.n;
        }
        if((v & 8) == 8) {
            Q q0 = y0.o;
            if((this.l & 8) == 8) {
                Q q1 = this.p;
                if(q1 == Q.B) {
                    this.p = q0;
                }
                else {
                    P p0 = Q.p(q1);
                    p0.g(q0);
                    this.p = p0.e();
                }
            }
            else {
                this.p = q0;
            }
            this.l |= 8;
        }
        if((y0.k & 16) == 16) {
            this.l |= 16;
            this.q = y0.p;
        }
        if(!y0.q.isEmpty()) {
            if(this.r.isEmpty()) {
                this.r = y0.q;
                this.l &= -33;
            }
            else {
                if((this.l & 0x20) != 0x20) {
                    this.r = new ArrayList(this.r);
                    this.l |= 0x20;
                }
                this.r.addAll(y0.q);
            }
        }
        if((y0.k & 0x20) == 0x20) {
            Q q2 = y0.r;
            if((this.l & 0x40) == 0x40) {
                Q q3 = this.s;
                if(q3 == Q.B) {
                    this.s = q2;
                }
                else {
                    P p1 = Q.p(q3);
                    p1.g(q2);
                    this.s = p1.e();
                }
            }
            else {
                this.s = q2;
            }
            this.l |= 0x40;
        }
        if((y0.k & 0x40) == 0x40) {
            this.l |= 0x80;
            this.t = y0.s;
        }
        if(!y0.t.isEmpty()) {
            if(this.u.isEmpty()) {
                this.u = y0.t;
                this.l &= 0xFFFFFEFF;
            }
            else {
                if((this.l & 0x100) != 0x100) {
                    this.u = new ArrayList(this.u);
                    this.l |= 0x100;
                }
                this.u.addAll(y0.t);
            }
        }
        if(!y0.u.isEmpty()) {
            if(this.v.isEmpty()) {
                this.v = y0.u;
                this.l &= 0xFFFFFDFF;
            }
            else {
                if((this.l & 0x200) != 0x200) {
                    this.v = new ArrayList(this.v);
                    this.l |= 0x200;
                }
                this.v.addAll(y0.u);
            }
        }
        if(!y0.w.isEmpty()) {
            if(this.w.isEmpty()) {
                this.w = y0.w;
                this.l &= 0xFFFFFBFF;
            }
            else {
                if((this.l & 0x400) != 0x400) {
                    this.w = new ArrayList(this.w);
                    this.l |= 0x400;
                }
                this.w.addAll(y0.w);
            }
        }
        if((y0.k & 0x80) == 0x80) {
            X x0 = y0.x;
            if((this.l & 0x800) == 0x800) {
                X x1 = this.x;
                if(x1 == X.o) {
                    this.x = x0;
                }
                else {
                    f f0 = X.g(x1);
                    f0.j(x0);
                    this.x = f0.f();
                }
            }
            else {
                this.x = x0;
            }
            this.l |= 0x800;
        }
        if(!y0.y.isEmpty()) {
            if(this.y.isEmpty()) {
                this.y = y0.y;
                this.l &= 0xFFFFEFFF;
            }
            else {
                if((this.l & 0x1000) != 0x1000) {
                    this.y = new ArrayList(this.y);
                    this.l |= 0x1000;
                }
                this.y.addAll(y0.y);
            }
        }
        if((y0.k & 0x100) == 0x100) {
            n n0 = y0.z;
            if((this.l & 0x2000) == 0x2000) {
                n n1 = this.z;
                if(n1 == n.m) {
                    this.z = n0;
                }
                else {
                    m m0 = new m(0);
                    m0.l = Collections.EMPTY_LIST;
                    m0.h(n1);
                    m0.h(n0);
                    this.z = m0.d();
                }
            }
            else {
                this.z = n0;
            }
            this.l |= 0x2000;
        }
        this.d(y0);
        this.i = this.i.k(y0.j);
    }
}

