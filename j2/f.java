package j2;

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

public final class f extends j implements v {
    public int j;
    public List k;
    public List l;

    @Override  // m2.j
    public final a a() {
        a a0 = this.d();
        ((j2.j)a0).isInitialized();
        return a0;
    }

    @Override  // m2.j
    public final j b(e e0, h h0) {
        j2.j j1;
        j2.j j0;
        try {
            try {
                j0 = null;
                j2.j.p.getClass();
                j1 = new j2.j(e0, h0);
                goto label_14;
            }
            catch(r r0) {
                j2.j j2 = (j2.j)r0.i;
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
            this.e(j0);
        }
        throw throwable0;
    label_14:
        this.e(j1);
        return this;
    }

    @Override  // m2.j
    public final j c(o o0) {
        this.e(((j2.j)o0));
        return this;
    }

    @Override
    public final Object clone() {
        f f0 = new f();  // 初始化器: Lm2/j;-><init>()V
        f0.k = Collections.EMPTY_LIST;
        f0.l = Collections.EMPTY_LIST;
        f0.e(this.d());
        return f0;
    }

    public final j2.j d() {
        j2.j j0 = new j2.j(this);
        if((this.j & 1) == 1) {
            this.k = DesugarCollections.unmodifiableList(this.k);
            this.j &= -2;
        }
        j0.j = this.k;
        if((this.j & 2) == 2) {
            this.l = DesugarCollections.unmodifiableList(this.l);
            this.j &= -3;
        }
        j0.k = this.l;
        return j0;
    }

    public final void e(j2.j j0) {
        if(j0 == j2.j.o) {
            return;
        }
        if(!j0.j.isEmpty()) {
            if(this.k.isEmpty()) {
                this.k = j0.j;
                this.j &= -2;
            }
            else {
                if((this.j & 1) != 1) {
                    this.k = new ArrayList(this.k);
                    this.j |= 1;
                }
                this.k.addAll(j0.j);
            }
        }
        if(!j0.k.isEmpty()) {
            if(this.l.isEmpty()) {
                this.l = j0.k;
                this.j &= -3;
            }
            else {
                if((this.j & 2) != 2) {
                    this.l = new ArrayList(this.l);
                    this.j |= 2;
                }
                this.l.addAll(j0.k);
            }
        }
        this.i = this.i.k(j0.i);
    }
}

