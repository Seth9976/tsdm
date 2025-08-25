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
import m2.s;
import m2.t;
import m2.v;

public final class m extends j implements v {
    public final int j;
    public int k;
    public List l;

    public m(int v) {
        this.j = v;
        super();
    }

    @Override  // m2.j
    public final a a() {
        switch(this.j) {
            case 0: {
                a a1 = this.d();
                if(!((n)a1).isInitialized()) {
                    throw new p();
                }
                return a1;
            }
            case 1: {
                a a2 = this.e();
                if(!((K)a2).isInitialized()) {
                    throw new p();
                }
                return a2;
            }
            case 2: {
                a a3 = this.g();
                ((e0)a3).isInitialized();
                return a3;
            }
            default: {
                a a0 = this.f();
                ((L)a0).isInitialized();
                return a0;
            }
        }
    }

    @Override  // m2.j
    public final j b(e e0, h h0) {
        L l1;
        L l0;
        e0 e01;
        e0 e00;
        K k1;
        K k0;
        n n1;
        n n0;
        switch(this.j) {
            case 0: {
                try {
                    try {
                        n0 = null;
                        n.n.getClass();
                        n1 = new n(e0, h0);
                        goto label_31;
                    }
                    catch(r r1) {
                        n n2 = (n)r1.i;
                        try {
                            throw r1;
                        }
                        catch(Throwable throwable1) {
                            n0 = n2;
                        }
                    }
                }
                catch(Throwable throwable1) {
                }
                if(n0 != null) {
                    this.h(n0);
                }
                throw throwable1;
            label_31:
                this.h(n1);
                return this;
            }
            case 1: {
                try {
                    try {
                        k0 = null;
                        K.n.getClass();
                        k1 = new K(e0, h0);
                        goto label_47;
                    }
                    catch(r r2) {
                        K k2 = (K)r2.i;
                        try {
                            throw r2;
                        }
                        catch(Throwable throwable2) {
                            k0 = k2;
                        }
                    }
                }
                catch(Throwable throwable2) {
                }
                if(k0 != null) {
                    this.i(k0);
                }
                throw throwable2;
            label_47:
                this.i(k1);
                return this;
            }
            case 2: {
                try {
                    try {
                        e00 = null;
                        e0.n.getClass();
                        e01 = new e0(e0, h0);
                        goto label_63;
                    }
                    catch(r r3) {
                        e0 e02 = (e0)r3.i;
                        try {
                            throw r3;
                        }
                        catch(Throwable throwable3) {
                            e00 = e02;
                        }
                    }
                }
                catch(Throwable throwable3) {
                }
                if(e00 != null) {
                    this.k(e00);
                }
                throw throwable3;
            label_63:
                this.k(e01);
                return this;
            }
            default: {
                try {
                    try {
                        l0 = null;
                        L.n.getClass();
                        l1 = new L(e0);
                        goto label_15;
                    }
                    catch(r r0) {
                        L l2 = (L)r0.i;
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
                    this.j(l0);
                }
                throw throwable0;
            label_15:
                this.j(l1);
                return this;
            }
        }
    }

    @Override  // m2.j
    public final j c(o o0) {
        switch(this.j) {
            case 0: {
                this.h(((n)o0));
                return this;
            }
            case 1: {
                this.i(((K)o0));
                return this;
            }
            case 2: {
                this.k(((e0)o0));
                return this;
            }
            default: {
                this.j(((L)o0));
                return this;
            }
        }
    }

    @Override
    public final Object clone() {
        switch(this.j) {
            case 0: {
                m m1 = new m(0);
                m1.l = Collections.EMPTY_LIST;
                m1.h(this.d());
                return m1;
            }
            case 1: {
                m m2 = new m(1);
                m2.l = Collections.EMPTY_LIST;
                m2.i(this.e());
                return m2;
            }
            case 2: {
                m m3 = new m(2);
                m3.l = Collections.EMPTY_LIST;
                m3.k(this.g());
                return m3;
            }
            default: {
                m m0 = new m(3);
                m0.l = s.j;
                m0.j(this.f());
                return m0;
            }
        }
    }

    public n d() {
        n n0 = new n(this);
        if((this.k & 1) == 1) {
            this.l = DesugarCollections.unmodifiableList(this.l);
            this.k &= -2;
        }
        n0.j = this.l;
        return n0;
    }

    public K e() {
        K k0 = new K(this);
        if((this.k & 1) == 1) {
            this.l = DesugarCollections.unmodifiableList(this.l);
            this.k &= -2;
        }
        k0.j = this.l;
        return k0;
    }

    public L f() {
        L l0 = new L(this);
        if((this.k & 1) == 1) {
            this.l = ((t)this.l).a();
            this.k &= -2;
        }
        l0.j = (t)this.l;
        return l0;
    }

    public e0 g() {
        e0 e00 = new e0(this);
        if((this.k & 1) == 1) {
            this.l = DesugarCollections.unmodifiableList(this.l);
            this.k &= -2;
        }
        e00.j = this.l;
        return e00;
    }

    public void h(n n0) {
        if(n0 == n.m) {
            return;
        }
        if(!n0.j.isEmpty()) {
            if(this.l.isEmpty()) {
                this.l = n0.j;
                this.k &= -2;
            }
            else {
                if((this.k & 1) != 1) {
                    this.l = new ArrayList(this.l);
                    this.k |= 1;
                }
                this.l.addAll(n0.j);
            }
        }
        this.i = this.i.k(n0.i);
    }

    public void i(K k0) {
        if(k0 == K.m) {
            return;
        }
        if(!k0.j.isEmpty()) {
            if(this.l.isEmpty()) {
                this.l = k0.j;
                this.k &= -2;
            }
            else {
                if((this.k & 1) != 1) {
                    this.l = new ArrayList(this.l);
                    this.k |= 1;
                }
                this.l.addAll(k0.j);
            }
        }
        this.i = this.i.k(k0.i);
    }

    public void j(L l0) {
        if(l0 == L.m) {
            return;
        }
        if(!l0.j.isEmpty()) {
            if(((t)this.l).isEmpty()) {
                this.l = l0.j;
                this.k &= -2;
            }
            else {
                if((this.k & 1) != 1) {
                    this.l = new s(((t)this.l));
                    this.k |= 1;
                }
                ((t)this.l).addAll(l0.j);
            }
        }
        this.i = this.i.k(l0.i);
    }

    public void k(e0 e00) {
        if(e00 == e0.m) {
            return;
        }
        if(!e00.j.isEmpty()) {
            if(this.l.isEmpty()) {
                this.l = e00.j;
                this.k &= -2;
            }
            else {
                if((this.k & 1) != 1) {
                    this.l = new ArrayList(this.l);
                    this.k |= 1;
                }
                this.l.addAll(e00.j);
            }
        }
        this.i = this.i.k(e00.i);
    }
}

