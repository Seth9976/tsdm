package z2;

import A2.m;
import A2.w;
import B2.n;
import C2.f;
import N1.z;
import Q1.E;
import g2.C;
import g2.K;
import g2.L;
import h2.a;
import s2.d;
import v2.s;
import z1.i;

public final class c extends E implements N1.E {
    public final a o;
    public final e2.c p;
    public final m q;
    public g2.E r;
    public w s;

    public c(l2.c c0, n n0, z z0, g2.E e0, a a0) {
        i.e(c0, "fqName");
        i.e(z0, "module");
        super(z0, c0);
        this.o = a0;
        L l0 = e0.l;
        i.d(l0, "proto.strings");
        K k0 = e0.m;
        i.d(k0, "proto.qualifiedNames");
        e2.c c1 = new e2.c(l0, k0);
        this.p = c1;
        this.q = new m(e0, c1, a0, new f(this, 27));
        this.r = e0;
    }

    public final void T0(y2.i i0) {
        i.e(i0, "components");
        g2.E e0 = this.r;
        if(e0 == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.r = null;
        C c0 = e0.n;
        i.d(c0, "proto.`package`");
        s s0 = new s(this, 1);
        this.s = new w(this, c0, this.p, this.o, null, i0, "scope of " + this, s0);
    }

    @Override  // N1.E
    public final v2.n s0() {
        v2.n n0 = this.s;
        if(n0 != null) {
            return n0;
        }
        i.h("_memberScope");
        throw null;
    }

    @Override  // Q1.E
    public final String toString() {
        return "builtins package fragment for " + this.m + " from " + d.j(this);
    }
}

