package g2;

import O2.p;
import j..util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m2.a;
import m2.h;
import m2.j;
import m2.o;
import m2.r;
import m2.v;

public final class f extends j implements v {
    public final int j;
    public int k;
    public Object l;
    public int m;

    public f(int v) {
        this.j = v;
        super();
    }

    @Override  // m2.j
    public final a a() {
        switch(this.j) {
            case 0: {
                a a1 = this.e();
                if(!((g)a1).isInitialized()) {
                    throw new p();
                }
                return a1;
            }
            case 1: {
                a a2 = this.f();
                if(!((X)a2).isInitialized()) {
                    throw new p();
                }
                return a2;
            }
            default: {
                a a0 = this.d();
                if(!((e)a0).isInitialized()) {
                    throw new p();
                }
                return a0;
            }
        }
    }

    @Override  // m2.j
    public final j b(m2.e e0, h h0) {
        e e2;
        e e1;
        X x1;
        X x0;
        g g1;
        g g0;
        switch(this.j) {
            case 0: {
                try {
                    try {
                        g0 = null;
                        g1 = (g)g.p.a(e0, h0);
                        goto label_30;
                    }
                    catch(r r1) {
                        g g2 = (g)r1.i;
                        try {
                            throw r1;
                        }
                        catch(Throwable throwable1) {
                            g0 = g2;
                        }
                    }
                }
                catch(Throwable throwable1) {
                }
                if(g0 != null) {
                    this.i(g0);
                }
                throw throwable1;
            label_30:
                this.i(g1);
                return this;
            }
            case 1: {
                try {
                    try {
                        x0 = null;
                        X.p.getClass();
                        x1 = new X(e0, h0);
                        goto label_46;
                    }
                    catch(r r2) {
                        X x2 = (X)r2.i;
                        try {
                            throw r2;
                        }
                        catch(Throwable throwable2) {
                            x0 = x2;
                        }
                    }
                }
                catch(Throwable throwable2) {
                }
                if(x0 != null) {
                    this.j(x0);
                }
                throw throwable2;
            label_46:
                this.j(x1);
                return this;
            }
            default: {
                try {
                    try {
                        e1 = null;
                        e.p.getClass();
                        e2 = new e(e0, h0);
                        goto label_15;
                    }
                    catch(r r0) {
                        e e3 = (e)r0.i;
                        try {
                            throw r0;
                        }
                        catch(Throwable throwable0) {
                            e1 = e3;
                        }
                    }
                }
                catch(Throwable throwable0) {
                }
                if(e1 != null) {
                    this.h(e1);
                }
                throw throwable0;
            label_15:
                this.h(e2);
                return this;
            }
        }
    }

    @Override  // m2.j
    public final j c(o o0) {
        switch(this.j) {
            case 0: {
                this.i(((g)o0));
                return this;
            }
            case 1: {
                this.j(((X)o0));
                return this;
            }
            default: {
                this.h(((e)o0));
                return this;
            }
        }
    }

    @Override
    public final Object clone() {
        switch(this.j) {
            case 0: {
                f f1 = new f(0);
                f1.l = Collections.EMPTY_LIST;
                f1.i(this.e());
                return f1;
            }
            case 1: {
                f f2 = f.g();
                f2.j(this.f());
                return f2;
            }
            default: {
                f f0 = new f(2);
                f0.l = d.x;
                f0.h(this.d());
                return f0;
            }
        }
    }

    public e d() {
        e e0 = new e(this);
        int v = this.k;
        int v1 = (v & 1) == 1 ? 1 : 0;
        e0.k = this.m;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        e0.l = (d)this.l;
        e0.j = v1;
        return e0;
    }

    public g e() {
        g g0 = new g(this);
        int v = this.k;
        g0.k = this.m;
        if((v & 2) == 2) {
            this.l = DesugarCollections.unmodifiableList(((List)this.l));
            this.k &= -3;
        }
        g0.l = (List)this.l;
        g0.j = (v & 1) == 1 ? 1 : 0;
        return g0;
    }

    public X f() {
        X x0 = new X(this);
        int v = this.k;
        int v1 = 1;
        if((v & 1) == 1) {
            this.l = DesugarCollections.unmodifiableList(((List)this.l));
            this.k &= -2;
        }
        x0.k = (List)this.l;
        if((v & 2) != 2) {
            v1 = 0;
        }
        x0.l = this.m;
        x0.j = v1;
        return x0;
    }

    public static f g() {
        f f0 = new f(1);
        f0.l = Collections.EMPTY_LIST;
        f0.m = -1;
        return f0;
    }

    public void h(e e0) {
        if(e0 == e.o) {
            return;
        }
        int v = e0.j;
        if((v & 1) == 1) {
            int v1 = e0.k;
            this.k |= 1;
            this.m = v1;
        }
        if((v & 2) == 2) {
            d d0 = e0.l;
            if((this.k & 2) == 2) {
                d d1 = (d)this.l;
                if(d1 == d.x) {
                    this.l = d0;
                }
                else {
                    b b0 = b.e();
                    b0.f(d1);
                    b0.f(d0);
                    this.l = b0.d();
                }
            }
            else {
                this.l = d0;
            }
            this.k |= 2;
        }
        this.i = this.i.k(e0.i);
    }

    public void i(g g0) {
        if(g0 == g.o) {
            return;
        }
        if((g0.j & 1) == 1) {
            int v = g0.k;
            this.k |= 1;
            this.m = v;
        }
        if(!g0.l.isEmpty()) {
            if(((List)this.l).isEmpty()) {
                this.l = g0.l;
                this.k &= -3;
            }
            else {
                if((this.k & 2) != 2) {
                    this.l = new ArrayList(((List)this.l));
                    this.k |= 2;
                }
                ((List)this.l).addAll(g0.l);
            }
        }
        this.i = this.i.k(g0.i);
    }

    public void j(X x0) {
        if(x0 == X.o) {
            return;
        }
        if(!x0.k.isEmpty()) {
            if(((List)this.l).isEmpty()) {
                this.l = x0.k;
                this.k &= -2;
            }
            else {
                if((this.k & 1) != 1) {
                    this.l = new ArrayList(((List)this.l));
                    this.k |= 1;
                }
                ((List)this.l).addAll(x0.k);
            }
        }
        if((x0.j & 1) == 1) {
            this.k |= 2;
            this.m = x0.l;
        }
        this.i = this.i.k(x0.i);
    }
}

