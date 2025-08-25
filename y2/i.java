package y2;

import B2.n;
import D2.k;
import N1.E;
import N1.H;
import N1.z;
import P1.b;
import P1.d;
import Q1.B;
import i2.f;
import java.util.List;
import m2.h;
import n1.u;

public final class i {
    public final n a;
    public final z b;
    public final j c;
    public final e d;
    public final a e;
    public final H f;
    public final j g;
    public final l h;
    public final V1.a i;
    public final m j;
    public final Iterable k;
    public final A2.m l;
    public final j m;
    public final b n;
    public final d o;
    public final h p;
    public final k q;
    public final P1.a r;
    public final List s;
    public final g t;

    public i(n n0, z z0, e e0, a a0, H h0, l l0, m m0, Iterable iterable0, A2.m m1, b b0, d d0, h h1, D2.l l1, Z.n n1, List list0, int v) {
        D2.l l2;
        j j0 = j.b;
        j j1 = j.d;
        V1.a a1 = V1.a.a;
        j j2 = y2.h.a;
        if((v & 0x10000) == 0) {
            l2 = l1;
        }
        else {
            k.b.getClass();
            l2 = D2.j.b;
        }
        List list1 = (v & 0x80000) == 0 ? list0 : n1.m.j(C2.l.a);
        z1.i.e(z0, "moduleDescriptor");
        z1.i.e(h1, "extensionRegistryLite");
        z1.i.e(l2, "kotlinTypeChecker");
        super();
        this.a = n0;
        this.b = z0;
        this.c = j0;
        this.d = e0;
        this.e = a0;
        this.f = h0;
        this.g = j1;
        this.h = l0;
        this.i = a1;
        this.j = m0;
        this.k = iterable0;
        this.l = m1;
        this.m = j2;
        this.n = b0;
        this.o = d0;
        this.p = h1;
        this.q = l2;
        this.r = P1.a.e;
        this.s = list1;
        this.t = new g(this);
    }

    public final y2.k a(E e0, f f0, B b0, i2.g g0, i2.a a0, e2.h h0) {
        z1.i.e(e0, "descriptor");
        z1.i.e(f0, "nameResolver");
        z1.i.e(a0, "metadataVersion");
        return new y2.k(this, f0, e0, b0, g0, a0, h0, null, u.i);
    }

    public final N1.e b(l2.b b0) {
        z1.i.e(b0, "classId");
        return this.t.a(b0, null);
    }
}

