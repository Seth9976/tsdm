package g2;

import j..util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m2.a;
import m2.e;
import m2.h;
import m2.j;
import m2.v;

public final class o extends j implements v {
    public int j;
    public p k;
    public List l;
    public w m;
    public q n;

    @Override  // m2.j
    public final a a() {
        a a0 = this.d();
        if(!((r)a0).isInitialized()) {
            throw new O2.p();
        }
        return a0;
    }

    @Override  // m2.j
    public final j b(e e0, h h0) {
        r r2;
        r r1;
        try {
            try {
                r1 = null;
                r.r.getClass();
                r2 = new r(e0, h0);
                goto label_14;
            }
            catch(m2.r r0) {
                r r3 = (r)r0.i;
                try {
                    throw r0;
                }
                catch(Throwable throwable0) {
                    r1 = r3;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(r1 != null) {
            this.f(r1);
        }
        throw throwable0;
    label_14:
        this.f(r2);
        return this;
    }

    @Override  // m2.j
    public final j c(m2.o o0) {
        this.f(((r)o0));
        return this;
    }

    @Override
    public final Object clone() {
        o o0 = o.e();
        o0.f(this.d());
        return o0;
    }

    public final r d() {
        r r0 = new r(this);
        int v = this.j;
        int v1 = (v & 1) == 1 ? 1 : 0;
        r0.k = this.k;
        if((v & 2) == 2) {
            this.l = DesugarCollections.unmodifiableList(this.l);
            this.j &= -3;
        }
        r0.l = this.l;
        if((v & 4) == 4) {
            v1 |= 2;
        }
        r0.m = this.m;
        if((v & 8) == 8) {
            v1 |= 4;
        }
        r0.n = this.n;
        r0.j = v1;
        return r0;
    }

    public static o e() {
        o o0 = new o();  // 初始化器: Lm2/j;-><init>()V
        o0.k = p.j;
        o0.l = Collections.EMPTY_LIST;
        o0.m = w.t;
        o0.n = q.j;
        return o0;
    }

    public final void f(r r0) {
        if(r0 == r.q) {
            return;
        }
        if((r0.j & 1) == 1) {
            p p0 = r0.k;
            p0.getClass();
            this.j |= 1;
            this.k = p0;
        }
        if(!r0.l.isEmpty()) {
            if(this.l.isEmpty()) {
                this.l = r0.l;
                this.j &= -3;
            }
            else {
                if((this.j & 2) != 2) {
                    this.l = new ArrayList(this.l);
                    this.j |= 2;
                }
                this.l.addAll(r0.l);
            }
        }
        if((r0.j & 2) == 2) {
            w w0 = r0.m;
            if((this.j & 4) == 4) {
                w w1 = this.m;
                if(w1 == w.t) {
                    this.m = w0;
                }
                else {
                    u u0 = u.e();
                    u0.f(w1);
                    u0.f(w0);
                    this.m = u0.d();
                }
            }
            else {
                this.m = w0;
            }
            this.j |= 4;
        }
        if((r0.j & 4) == 4) {
            q q0 = r0.n;
            q0.getClass();
            this.j |= 8;
            this.n = q0;
        }
        this.i = this.i.k(r0.i);
    }
}

