package j2;

import g2.a;
import j..util.DesugarCollections;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m2.c;
import m2.d;
import m2.e;
import m2.f;
import m2.j;
import m2.o;
import m2.r;
import m2.u;

public final class i extends o {
    public final d i;
    public int j;
    public int k;
    public int l;
    public Object m;
    public h n;
    public List o;
    public int p;
    public List q;
    public int r;
    public byte s;
    public int t;
    public static final i u;
    public static final a v;

    static {
        i.v = new a(28);
        i i0 = new i();
        i.u = i0;
        i0.k = 1;
        i0.l = 0;
        i0.m = "";
        i0.n = h.j;
        i0.o = Collections.EMPTY_LIST;
        i0.q = Collections.EMPTY_LIST;
    }

    public i() {
        this.p = -1;
        this.r = -1;
        this.s = -1;
        this.t = -1;
        this.i = d.i;
    }

    public i(g g0) {
        this.p = -1;
        this.r = -1;
        this.s = -1;
        this.t = -1;
        this.i = g0.i;
    }

    public i(e e0) {
        h h1;
        this.p = -1;
        this.r = -1;
        this.s = -1;
        this.t = -1;
        this.k = 1;
        this.l = 0;
        this.m = "";
        h h0 = h.j;
        this.n = h0;
        this.o = Collections.EMPTY_LIST;
        this.q = Collections.EMPTY_LIST;
        c c0 = new c();
        f f0 = f.k(c0, 1);
        int v = 0;
        boolean z = false;
        while(!z) {
            try {
                try {
                    int v1 = e0.n();
                    switch(v1) {
                        case 0: {
                        label_20:
                            z = true;
                            continue;
                        }
                        case 8: {
                            this.j |= 1;
                            this.k = e0.k();
                            continue;
                        }
                        case 16: {
                            this.j |= 2;
                            this.l = e0.k();
                            continue;
                        }
                        case 24: {
                            int v2 = e0.k();
                            switch(v2) {
                                case 0: {
                                    h1 = h0;
                                    break;
                                }
                                case 1: {
                                    h1 = h.k;
                                    break;
                                }
                                case 2: {
                                    h1 = h.l;
                                    break;
                                }
                                default: {
                                    h1 = null;
                                }
                            }
                            if(h1 == null) {
                                f0.x(24);
                                f0.x(v2);
                            }
                            else {
                                this.j |= 8;
                                this.n = h1;
                            }
                            continue;
                        }
                        case 0x20: {
                            if((v & 16) != 16) {
                                this.o = new ArrayList();
                                v |= 16;
                            }
                            this.o.add(e0.k());
                            continue;
                        }
                        case 34: {
                            int v3 = e0.d(e0.k());
                            if((v & 16) != 16 && e0.b() > 0) {
                                this.o = new ArrayList();
                                v |= 16;
                            }
                            while(e0.b() > 0) {
                                this.o.add(e0.k());
                            }
                            e0.c(v3);
                            continue;
                        }
                        case 40: {
                            if((v & 0x20) != 0x20) {
                                this.q = new ArrayList();
                                v |= 0x20;
                            }
                            this.q.add(e0.k());
                            continue;
                        }
                        case 42: {
                            int v4 = e0.d(e0.k());
                            if((v & 0x20) != 0x20 && e0.b() > 0) {
                                this.q = new ArrayList();
                                v |= 0x20;
                            }
                            while(e0.b() > 0) {
                                this.q.add(e0.k());
                            }
                            e0.c(v4);
                            continue;
                        }
                        case 50: {
                            u u0 = e0.e();
                            this.j |= 4;
                            this.m = u0;
                            continue;
                        }
                        default: {
                            if(!e0.q(v1, f0)) {
                                goto label_20;
                            }
                            continue;
                        }
                    }
                }
                catch(r r0) {
                }
                catch(IOException iOException0) {
                    goto label_83;
                }
                r0.i = this;
                throw r0;
            label_83:
                r r1 = new r(iOException0.getMessage());
                r1.i = this;
                throw r1;
            }
            catch(Throwable throwable0) {
            }
            if((v & 16) == 16) {
                this.o = DesugarCollections.unmodifiableList(this.o);
            }
            if((v & 0x20) == 0x20) {
                this.q = DesugarCollections.unmodifiableList(this.q);
            }
            try {
                f0.j();
                this.i = c0.c();
                throw throwable0;
            }
            catch(IOException unused_ex) {
                this.i = c0.c();
                throw throwable0;
            }
            catch(Throwable throwable1) {
            }
            this.i = c0.c();
            throw throwable1;
        }
        if((v & 16) == 16) {
            this.o = DesugarCollections.unmodifiableList(this.o);
        }
        if((v & 0x20) == 0x20) {
            this.q = DesugarCollections.unmodifiableList(this.q);
        }
        try {
            f0.j();
        }
        catch(IOException unused_ex) {
            this.i = c0.c();
            return;
        }
        catch(Throwable throwable2) {
            this.i = c0.c();
            throw throwable2;
        }
        this.i = c0.c();
    }

    @Override  // m2.a
    public final int a() {
        d d0;
        int v1 = this.t;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.j & 1) == 1 ? f.c(1, this.k) : 0;
        if((this.j & 2) == 2) {
            v2 += f.c(2, this.l);
        }
        if((this.j & 8) == 8) {
            v2 += f.b(3, this.n.i);
        }
        int v4 = 0;
        for(int v3 = 0; v3 < this.o.size(); ++v3) {
            v4 += f.d(((int)(((Integer)this.o.get(v3)))));
        }
        int v5 = this.o.isEmpty() ? v2 + v4 : v2 + v4 + 1 + f.d(v4);
        this.p = v4;
        int v6 = 0;
        for(int v = 0; v < this.q.size(); ++v) {
            v6 += f.d(((int)(((Integer)this.q.get(v)))));
        }
        int v7 = this.q.isEmpty() ? v5 + v6 : v5 + v6 + 1 + f.d(v6);
        this.r = v6;
        if((this.j & 4) == 4) {
            Object object0 = this.m;
            if(object0 instanceof String) {
                String s = (String)object0;
                try {
                    d0 = new u(s.getBytes("UTF-8"));
                    this.m = d0;
                }
                catch(UnsupportedEncodingException unsupportedEncodingException0) {
                    throw new RuntimeException("UTF-8 not supported?", unsupportedEncodingException0);
                }
            }
            else {
                d0 = (d)object0;
            }
            v7 += d0.size() + f.g(d0.size()) + 1;
        }
        int v8 = this.i.size() + v7;
        this.t = v8;
        return v8;
    }

    @Override  // m2.a
    public final j b() {
        return g.e();
    }

    @Override  // m2.a
    public final j c() {
        j j0 = g.e();
        ((g)j0).f(this);
        return j0;
    }

    @Override  // m2.a
    public final void d(f f0) {
        d d0;
        this.a();
        if((this.j & 1) == 1) {
            f0.o(1, this.k);
        }
        if((this.j & 2) == 2) {
            f0.o(2, this.l);
        }
        if((this.j & 8) == 8) {
            f0.n(3, this.n.i);
        }
        if(this.o.size() > 0) {
            f0.x(34);
            f0.x(this.p);
        }
        for(int v1 = 0; v1 < this.o.size(); ++v1) {
            f0.p(((int)(((Integer)this.o.get(v1)))));
        }
        if(this.q.size() > 0) {
            f0.x(42);
            f0.x(this.r);
        }
        for(int v = 0; v < this.q.size(); ++v) {
            f0.p(((int)(((Integer)this.q.get(v)))));
        }
        if((this.j & 4) == 4) {
            Object object0 = this.m;
            if(object0 instanceof String) {
                String s = (String)object0;
                try {
                    d0 = new u(s.getBytes("UTF-8"));
                    this.m = d0;
                }
                catch(UnsupportedEncodingException unsupportedEncodingException0) {
                    throw new RuntimeException("UTF-8 not supported?", unsupportedEncodingException0);
                }
            }
            else {
                d0 = (d)object0;
            }
            f0.z(6, 2);
            f0.x(d0.size());
            f0.t(d0);
        }
        f0.t(this.i);
    }

    @Override  // m2.v
    public final boolean isInitialized() {
        if(this.s == 1) {
            return true;
        }
        this.s = 1;
        return true;
    }
}

