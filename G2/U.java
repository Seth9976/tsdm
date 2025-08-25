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
import m2.o;
import m2.r;
import m2.v;

public final class u extends j implements v {
    public int j;
    public int k;
    public int l;
    public g2.v m;
    public Q n;
    public int o;
    public List p;
    public List q;

    @Override  // m2.j
    public final a a() {
        a a0 = this.d();
        if(!((w)a0).isInitialized()) {
            throw new p();
        }
        return a0;
    }

    @Override  // m2.j
    public final j b(e e0, h h0) {
        w w1;
        w w0;
        try {
            try {
                w0 = null;
                w.u.getClass();
                w1 = new w(e0, h0);
                goto label_14;
            }
            catch(r r0) {
                w w2 = (w)r0.i;
                try {
                    throw r0;
                }
                catch(Throwable throwable0) {
                    w0 = w2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(w0 != null) {
            this.f(w0);
        }
        throw throwable0;
    label_14:
        this.f(w1);
        return this;
    }

    @Override  // m2.j
    public final j c(o o0) {
        this.f(((w)o0));
        return this;
    }

    @Override
    public final Object clone() {
        u u0 = u.e();
        u0.f(this.d());
        return u0;
    }

    public final w d() {
        w w0 = new w(this);
        int v = this.j;
        int v1 = (v & 1) == 1 ? 1 : 0;
        w0.k = this.k;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        w0.l = this.l;
        if((v & 4) == 4) {
            v1 |= 4;
        }
        w0.m = this.m;
        if((v & 8) == 8) {
            v1 |= 8;
        }
        w0.n = this.n;
        if((v & 16) == 16) {
            v1 |= 16;
        }
        w0.o = this.o;
        if((v & 0x20) == 0x20) {
            this.p = DesugarCollections.unmodifiableList(this.p);
            this.j &= -33;
        }
        w0.p = this.p;
        if((this.j & 0x40) == 0x40) {
            this.q = DesugarCollections.unmodifiableList(this.q);
            this.j &= -65;
        }
        w0.q = this.q;
        w0.j = v1;
        return w0;
    }

    public static u e() {
        u u0 = new u();  // 初始化器: Lm2/j;-><init>()V
        u0.m = g2.v.j;
        u0.n = Q.B;
        u0.p = Collections.EMPTY_LIST;
        u0.q = Collections.EMPTY_LIST;
        return u0;
    }

    public final void f(w w0) {
        if(w0 == w.t) {
            return;
        }
        int v = w0.j;
        if((v & 1) == 1) {
            this.j |= 1;
            this.k = w0.k;
        }
        if((v & 2) == 2) {
            this.j |= 2;
            this.l = w0.l;
        }
        if((v & 4) == 4) {
            g2.v v1 = w0.m;
            v1.getClass();
            this.j |= 4;
            this.m = v1;
        }
        if((w0.j & 8) == 8) {
            Q q0 = w0.n;
            if((this.j & 8) == 8) {
                Q q1 = this.n;
                if(q1 == Q.B) {
                    this.n = q0;
                }
                else {
                    P p0 = Q.p(q1);
                    p0.g(q0);
                    this.n = p0.e();
                }
            }
            else {
                this.n = q0;
            }
            this.j |= 8;
        }
        if((w0.j & 16) == 16) {
            this.j |= 16;
            this.o = w0.o;
        }
        if(!w0.p.isEmpty()) {
            if(this.p.isEmpty()) {
                this.p = w0.p;
                this.j &= -33;
            }
            else {
                if((this.j & 0x20) != 0x20) {
                    this.p = new ArrayList(this.p);
                    this.j |= 0x20;
                }
                this.p.addAll(w0.p);
            }
        }
        if(!w0.q.isEmpty()) {
            if(this.q.isEmpty()) {
                this.q = w0.q;
                this.j &= -65;
            }
            else {
                if((this.j & 0x40) != 0x40) {
                    this.q = new ArrayList(this.q);
                    this.j |= 0x40;
                }
                this.q.addAll(w0.q);
            }
        }
        this.i = this.i.k(w0.i);
    }
}

