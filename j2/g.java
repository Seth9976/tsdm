package j2;

import j..util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m2.a;
import m2.e;
import m2.j;
import m2.o;
import m2.r;
import m2.v;

public final class g extends j implements v {
    public int j;
    public int k;
    public int l;
    public Object m;
    public h n;
    public List o;
    public List p;

    @Override  // m2.j
    public final a a() {
        a a0 = this.d();
        ((i)a0).isInitialized();
        return a0;
    }

    @Override  // m2.j
    public final j b(e e0, m2.h h0) {
        i i1;
        i i0;
        try {
            try {
                i0 = null;
                i.v.getClass();
                i1 = new i(e0);
                goto label_14;
            }
            catch(r r0) {
                i i2 = (i)r0.i;
                try {
                    throw r0;
                }
                catch(Throwable throwable0) {
                    i0 = i2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(i0 != null) {
            this.f(i0);
        }
        throw throwable0;
    label_14:
        this.f(i1);
        return this;
    }

    @Override  // m2.j
    public final j c(o o0) {
        this.f(((i)o0));
        return this;
    }

    @Override
    public final Object clone() {
        g g0 = g.e();
        g0.f(this.d());
        return g0;
    }

    public final i d() {
        i i0 = new i(this);
        int v = this.j;
        int v1 = (v & 1) == 1 ? 1 : 0;
        i0.k = this.k;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        i0.l = this.l;
        if((v & 4) == 4) {
            v1 |= 4;
        }
        i0.m = this.m;
        if((v & 8) == 8) {
            v1 |= 8;
        }
        i0.n = this.n;
        if((v & 16) == 16) {
            this.o = DesugarCollections.unmodifiableList(this.o);
            this.j &= -17;
        }
        i0.o = this.o;
        if((this.j & 0x20) == 0x20) {
            this.p = DesugarCollections.unmodifiableList(this.p);
            this.j &= -33;
        }
        i0.q = this.p;
        i0.j = v1;
        return i0;
    }

    public static g e() {
        g g0 = new g();  // 初始化器: Lm2/j;-><init>()V
        g0.k = 1;
        g0.m = "";
        g0.n = h.j;
        g0.o = Collections.EMPTY_LIST;
        g0.p = Collections.EMPTY_LIST;
        return g0;
    }

    public final void f(i i0) {
        if(i0 == i.u) {
            return;
        }
        int v = i0.j;
        if((v & 1) == 1) {
            this.j |= 1;
            this.k = i0.k;
        }
        if((v & 2) == 2) {
            this.j |= 2;
            this.l = i0.l;
        }
        if((v & 4) == 4) {
            this.j |= 4;
            this.m = i0.m;
        }
        if((v & 8) == 8) {
            h h0 = i0.n;
            h0.getClass();
            this.j |= 8;
            this.n = h0;
        }
        if(!i0.o.isEmpty()) {
            if(this.o.isEmpty()) {
                this.o = i0.o;
                this.j &= -17;
            }
            else {
                if((this.j & 16) != 16) {
                    this.o = new ArrayList(this.o);
                    this.j |= 16;
                }
                this.o.addAll(i0.o);
            }
        }
        if(!i0.q.isEmpty()) {
            if(this.p.isEmpty()) {
                this.p = i0.q;
                this.j &= -33;
            }
            else {
                if((this.j & 0x20) != 0x20) {
                    this.p = new ArrayList(this.p);
                    this.j |= 0x20;
                }
                this.p.addAll(i0.q);
            }
        }
        this.i = this.i.k(i0.i);
    }
}

