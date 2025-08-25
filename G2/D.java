package g2;

import j..util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m2.e;
import m2.h;
import m2.j;
import m2.o;
import m2.r;

public final class d extends o {
    public final m2.d i;
    public int j;
    public c k;
    public long l;
    public float m;
    public double n;
    public int o;
    public int p;
    public int q;
    public g r;
    public List s;
    public int t;
    public int u;
    public byte v;
    public int w;
    public static final d x;
    public static final a y;

    static {
        d.y = new a(2);
        d d0 = new d();
        d.x = d0;
        d0.g();
    }

    public d() {
        this.v = -1;
        this.w = -1;
        this.i = m2.d.i;
    }

    public d(b b0) {
        this.v = -1;
        this.w = -1;
        this.i = b0.i;
    }

    public d(e e0, h h0) {
        f f1;
        this.v = -1;
        this.w = -1;
        this.g();
        m2.c c0 = new m2.c();
        m2.f f0 = m2.f.k(c0, 1);
        int v = 0;
        boolean z = false;
        while(!z) {
            try {
                try {
                    int v1 = e0.n();
                    switch(v1) {
                        case 0: {
                            z = true;
                            continue;
                        }
                        case 8: {
                            int v2 = e0.k();
                            c c1 = c.b(v2);
                            if(c1 == null) {
                                f0.x(8);
                                f0.x(v2);
                            }
                            else {
                                this.j |= 1;
                                this.k = c1;
                            }
                            continue;
                        }
                        case 16: {
                            this.j |= 2;
                            long v3 = e0.l();
                            this.l = -(v3 & 1L) ^ v3 >>> 1;
                            continue;
                        }
                        case 29: {
                            this.j |= 4;
                            this.m = Float.intBitsToFloat(e0.i());
                            continue;
                        }
                        case 33: {
                            this.j |= 8;
                            this.n = Double.longBitsToDouble(e0.j());
                            continue;
                        }
                        case 40: {
                            this.j |= 16;
                            this.o = e0.k();
                            continue;
                        }
                        case 0x30: {
                            this.j |= 0x20;
                            this.p = e0.k();
                            continue;
                        }
                        case 56: {
                            this.j |= 0x40;
                            this.q = e0.k();
                            continue;
                        }
                        case 66: {
                            if((this.j & 0x80) == 0x80) {
                                g g0 = this.r;
                                g0.getClass();
                                f1 = new f(0);
                                f1.l = Collections.EMPTY_LIST;
                                f1.i(g0);
                            }
                            else {
                                f1 = null;
                            }
                            g g1 = (g)e0.g(g.p, h0);
                            this.r = g1;
                            if(f1 != null) {
                                f1.i(g1);
                                this.r = f1.e();
                            }
                            this.j |= 0x80;
                            continue;
                        }
                        case 74: {
                            if((v & 0x100) != 0x100) {
                                this.s = new ArrayList();
                                v = 0x100;
                            }
                            this.s.add(e0.g(d.y, h0));
                            continue;
                        }
                        case 80: {
                            this.j |= 0x200;
                            this.u = e0.k();
                            continue;
                        }
                        case 88: {
                            this.j |= 0x100;
                            this.t = e0.k();
                            continue;
                        }
                        default: {
                            if(!e0.q(v1, f0)) {
                                z = true;
                                continue;
                            }
                            continue;
                        }
                    }
                }
                catch(r r0) {
                }
                catch(IOException iOException0) {
                    goto label_75;
                }
                r0.i = this;
                throw r0;
            label_75:
                r r1 = new r(iOException0.getMessage());
                r1.i = this;
                throw r1;
            }
            catch(Throwable throwable0) {
            }
            if((v & 0x100) == 0x100) {
                this.s = DesugarCollections.unmodifiableList(this.s);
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
        if((v & 0x100) == 0x100) {
            this.s = DesugarCollections.unmodifiableList(this.s);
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
        int v1 = this.w;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.j & 1) == 1 ? m2.f.b(1, this.k.i) : 0;
        if((this.j & 2) == 2) {
            v2 += m2.f.h(this.l >> 0x3F ^ this.l << 1) + 1;
        }
        if((this.j & 4) == 4) {
            v2 += 5;
        }
        if((this.j & 8) == 8) {
            v2 += 9;
        }
        if((this.j & 16) == 16) {
            v2 += m2.f.c(5, this.o);
        }
        if((this.j & 0x20) == 0x20) {
            v2 += m2.f.c(6, this.p);
        }
        if((this.j & 0x40) == 0x40) {
            v2 += m2.f.c(7, this.q);
        }
        if((this.j & 0x80) == 0x80) {
            v2 += m2.f.e(8, this.r);
        }
        for(int v = 0; v < this.s.size(); ++v) {
            v2 += m2.f.e(9, ((m2.a)this.s.get(v)));
        }
        if((this.j & 0x200) == 0x200) {
            v2 += m2.f.c(10, this.u);
        }
        if((this.j & 0x100) == 0x100) {
            v2 += m2.f.c(11, this.t);
        }
        int v3 = this.i.size() + v2;
        this.w = v3;
        return v3;
    }

    @Override  // m2.a
    public final j b() {
        return b.e();
    }

    @Override  // m2.a
    public final j c() {
        j j0 = b.e();
        ((b)j0).f(this);
        return j0;
    }

    @Override  // m2.a
    public final void d(m2.f f0) {
        this.a();
        if((this.j & 1) == 1) {
            f0.n(1, this.k.i);
        }
        if((this.j & 2) == 2) {
            long v1 = this.l;
            f0.z(2, 0);
            f0.y(v1 >> 0x3F ^ v1 << 1);
        }
        if((this.j & 4) == 4) {
            float f1 = this.m;
            f0.z(3, 5);
            f0.v(Float.floatToRawIntBits(f1));
        }
        if((this.j & 8) == 8) {
            double f2 = this.n;
            f0.z(4, 1);
            f0.w(Double.doubleToRawLongBits(f2));
        }
        if((this.j & 16) == 16) {
            f0.o(5, this.o);
        }
        if((this.j & 0x20) == 0x20) {
            f0.o(6, this.p);
        }
        if((this.j & 0x40) == 0x40) {
            f0.o(7, this.q);
        }
        if((this.j & 0x80) == 0x80) {
            f0.q(8, this.r);
        }
        for(int v = 0; v < this.s.size(); ++v) {
            f0.q(9, ((m2.a)this.s.get(v)));
        }
        if((this.j & 0x200) == 0x200) {
            f0.o(10, this.u);
        }
        if((this.j & 0x100) == 0x100) {
            f0.o(11, this.t);
        }
        f0.t(this.i);
    }

    public final void g() {
        this.k = c.j;
        this.l = 0L;
        this.m = 0.0f;
        this.n = 0.0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = g.o;
        this.s = Collections.EMPTY_LIST;
        this.t = 0;
        this.u = 0;
    }

    @Override  // m2.v
    public final boolean isInitialized() {
        int v = this.v;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        if((this.j & 0x80) == 0x80 && !this.r.isInitialized()) {
            this.v = 0;
            return false;
        }
        for(int v1 = 0; v1 < this.s.size(); ++v1) {
            if(!((d)this.s.get(v1)).isInitialized()) {
                this.v = 0;
                return false;
            }
        }
        this.v = 1;
        return true;
    }
}

