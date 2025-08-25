package g2;

import j..util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m2.c;
import m2.d;
import m2.e;
import m2.f;
import m2.h;
import m2.j;
import m2.o;

public final class r extends o {
    public final d i;
    public int j;
    public p k;
    public List l;
    public w m;
    public q n;
    public byte o;
    public int p;
    public static final r q;
    public static final a r;

    static {
        r.r = new a(6);
        r r0 = new r();
        r.q = r0;
        r0.k = p.j;
        r0.l = Collections.EMPTY_LIST;
        r0.m = w.t;
        r0.n = q.j;
    }

    public r() {
        this.o = -1;
        this.p = -1;
        this.i = d.i;
    }

    public r(g2.o o0) {
        this.o = -1;
        this.p = -1;
        this.i = o0.i;
    }

    public r(e e0, h h0) {
        this.o = -1;
        this.p = -1;
        p p0 = p.j;
        this.k = p0;
        this.l = Collections.EMPTY_LIST;
        this.m = w.t;
        q q0 = q.j;
        this.n = q0;
        c c0 = new c();
        f f0 = f.k(c0, 1);
        int v = 0;
        boolean z = false;
        while(!z) {
            try {
                p p1 = null;
                int v1 = e0.n();
                if(v1 != 0) {
                    switch(v1) {
                        case 8: {
                            int v2 = e0.k();
                            switch(v2) {
                                case 0: {
                                    p1 = p0;
                                    break;
                                }
                                case 1: {
                                    p1 = p.k;
                                    break;
                                }
                                case 2: {
                                    p1 = p.l;
                                }
                            }
                            if(p1 == null) {
                                f0.x(8);
                                f0.x(v2);
                            }
                            else {
                                this.j |= 1;
                                this.k = p1;
                            }
                            continue;
                        }
                        case 18: {
                            if((v & 2) != 2) {
                                this.l = new ArrayList();
                                v = 2;
                            }
                            this.l.add(e0.g(w.u, h0));
                            continue;
                        }
                        case 26: {
                            if((this.j & 2) == 2) {
                                w w0 = this.m;
                                w0.getClass();
                                p1 = u.e();
                                ((u)p1).f(w0);
                            }
                            w w1 = (w)e0.g(w.u, h0);
                            this.m = w1;
                            if(p1 != null) {
                                ((u)p1).f(w1);
                                this.m = ((u)p1).d();
                            }
                            this.j |= 2;
                            continue;
                        }
                        case 0x20: {
                            int v3 = e0.k();
                            switch(v3) {
                                case 0: {
                                    p1 = q0;
                                    break;
                                }
                                case 1: {
                                    p1 = q.k;
                                    break;
                                }
                                case 2: {
                                    p1 = q.l;
                                }
                            }
                            if(p1 == null) {
                                f0.x(0x20);
                                f0.x(v3);
                            }
                            else {
                                this.j |= 4;
                                this.n = p1;
                            }
                            continue;
                        }
                        default: {
                            if(e0.q(v1, f0)) {
                                continue;
                            }
                        }
                    }
                }
                try {
                    try {
                        z = true;
                        continue;
                    }
                    catch(m2.r r0) {
                    }
                    catch(IOException iOException0) {
                        goto label_80;
                    }
                    r0.i = this;
                    throw r0;
                label_80:
                    m2.r r1 = new m2.r(iOException0.getMessage());
                    r1.i = this;
                    throw r1;
                }
                catch(Throwable throwable0) {
                }
            }
            catch(m2.r r0) {
                r0.i = this;
                throw r0;
            }
            catch(IOException iOException0) {
                goto label_80;
            }
            catch(Throwable throwable0) {
            }
            if((v & 2) == 2) {
                this.l = DesugarCollections.unmodifiableList(this.l);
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
        if((v & 2) == 2) {
            this.l = DesugarCollections.unmodifiableList(this.l);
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
        int v1 = this.p;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.j & 1) == 1 ? f.b(1, this.k.i) : 0;
        for(int v = 0; v < this.l.size(); ++v) {
            v2 += f.e(2, ((m2.a)this.l.get(v)));
        }
        if((this.j & 2) == 2) {
            v2 += f.e(3, this.m);
        }
        if((this.j & 4) == 4) {
            v2 += f.b(4, this.n.i);
        }
        int v3 = this.i.size() + v2;
        this.p = v3;
        return v3;
    }

    @Override  // m2.a
    public final j b() {
        return g2.o.e();
    }

    @Override  // m2.a
    public final j c() {
        j j0 = g2.o.e();
        ((g2.o)j0).f(this);
        return j0;
    }

    @Override  // m2.a
    public final void d(f f0) {
        this.a();
        if((this.j & 1) == 1) {
            f0.n(1, this.k.i);
        }
        for(int v = 0; v < this.l.size(); ++v) {
            f0.q(2, ((m2.a)this.l.get(v)));
        }
        if((this.j & 2) == 2) {
            f0.q(3, this.m);
        }
        if((this.j & 4) == 4) {
            f0.n(4, this.n.i);
        }
        f0.t(this.i);
    }

    @Override  // m2.v
    public final boolean isInitialized() {
        int v = this.o;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        for(int v1 = 0; v1 < this.l.size(); ++v1) {
            if(!((w)this.l.get(v1)).isInitialized()) {
                this.o = 0;
                return false;
            }
        }
        if((this.j & 2) == 2 && !this.m.isInitialized()) {
            this.o = 0;
            return false;
        }
        this.o = 1;
        return true;
    }
}

