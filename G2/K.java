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

public final class k extends m2.k {
    public int l;
    public int m;
    public List n;
    public List o;

    @Override  // m2.j
    public final a a() {
        a a0 = this.e();
        if(!((l)a0).isInitialized()) {
            throw new p();
        }
        return a0;
    }

    @Override  // m2.j
    public final j b(e e0, h h0) {
        l l1;
        l l0;
        try {
            try {
                l0 = null;
                l.r.getClass();
                l1 = new l(e0, h0);
                goto label_14;
            }
            catch(r r0) {
                l l2 = (l)r0.i;
                try {
                    throw r0;
                }
                catch(Throwable throwable0) {
                    l0 = l2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(l0 != null) {
            this.g(l0);
        }
        throw throwable0;
    label_14:
        this.g(l1);
        return this;
    }

    @Override  // m2.j
    public final j c(o o0) {
        this.g(((l)o0));
        return this;
    }

    @Override
    public final Object clone() {
        k k0 = k.f();
        k0.g(this.e());
        return k0;
    }

    public final l e() {
        l l0 = new l(this);
        int v = this.l;
        l0.l = this.m;
        if((v & 2) == 2) {
            this.n = DesugarCollections.unmodifiableList(this.n);
            this.l &= -3;
        }
        l0.m = this.n;
        if((this.l & 4) == 4) {
            this.o = DesugarCollections.unmodifiableList(this.o);
            this.l &= -5;
        }
        l0.n = this.o;
        l0.k = (v & 1) == 1 ? 1 : 0;
        return l0;
    }

    public static k f() {
        k k0 = new k();  // 初始化器: Lm2/k;-><init>()V
        k0.m = 6;
        k0.n = Collections.EMPTY_LIST;
        k0.o = Collections.EMPTY_LIST;
        return k0;
    }

    public final void g(l l0) {
        if(l0 == l.q) {
            return;
        }
        if((l0.k & 1) == 1) {
            int v = l0.l;
            this.l |= 1;
            this.m = v;
        }
        if(!l0.m.isEmpty()) {
            if(this.n.isEmpty()) {
                this.n = l0.m;
                this.l &= -3;
            }
            else {
                if((this.l & 2) != 2) {
                    this.n = new ArrayList(this.n);
                    this.l |= 2;
                }
                this.n.addAll(l0.m);
            }
        }
        if(!l0.n.isEmpty()) {
            if(this.o.isEmpty()) {
                this.o = l0.n;
                this.l &= -5;
            }
            else {
                if((this.l & 4) != 4) {
                    this.o = new ArrayList(this.o);
                    this.l |= 4;
                }
                this.o.addAll(l0.n);
            }
        }
        this.d(l0);
        this.i = this.i.k(l0.j);
    }
}

