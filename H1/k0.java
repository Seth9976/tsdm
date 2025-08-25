package H1;

import N1.L;
import N1.c;
import Q1.K;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import m1.d;
import m1.e;
import z1.a;
import z1.i;

public abstract class k0 extends s implements E1.s {
    public final D j;
    public final String k;
    public final String l;
    public final Object m;
    public final Object n;
    public final r0 o;
    public static final Object p;

    static {
        k0.p = new Object();
    }

    public k0(D d0, K k0) {
        i.e(d0, "container");
        i.e(k0, "descriptor");
        String s = k0.getName().b();
        i.d(s, "descriptor.name.asString()");
        this(d0, s, w0.b(k0).f(), k0, a.i);
    }

    public k0(D d0, String s, String s1, K k0, Object object0) {
        this.j = d0;
        this.k = s;
        this.l = s1;
        this.m = object0;
        j0 j00 = new j0(this, 1);
        this.n = android.support.v4.media.session.a.K(e.i, j00);
        this.o = t0.n(k0, new j0(this, 0));
    }

    public k0(D d0, String s, String s1, Object object0) {
        i.e(d0, "container");
        i.e(s, "name");
        i.e(s1, "signature");
        this(d0, s, s1, null, object0);
    }

    // 去混淆评级： 低(25)
    @Override
    public final boolean equals(Object object0) {
        k0 k00 = y0.c(object0);
        return k00 == null ? false : i.a(this.j, k00.j) && i.a(this.k, k00.k) && i.a(this.l, k00.l) && i.a(this.m, k00.m);
    }

    @Override  // H1.s
    public final I1.e f() {
        return this.t().f();
    }

    @Override  // E1.b
    public final String getName() {
        return this.k;
    }

    @Override  // H1.s
    public final D h() {
        return this.j;
    }

    @Override
    public final int hashCode() {
        return this.l.hashCode() + (this.k.hashCode() + this.j.hashCode() * 0x1F) * 0x1F;
    }

    @Override  // E1.b
    public final boolean i() {
        return false;
    }

    @Override  // H1.s
    public final I1.e m() {
        this.t().getClass();
        return null;
    }

    @Override  // H1.s
    public final c n() {
        return this.s();
    }

    @Override  // H1.s
    public final boolean q() {
        return !i.a(this.m, a.i);
    }

    public final Member r() {
        if(!this.s().G()) {
            return null;
        }
        t0 t00 = w0.b(this.s());
        if(t00 instanceof n) {
            j2.e e0 = ((n)t00).l;
            if((e0.j & 16) == 16) {
                j2.c c0 = e0.o;
                if((c0.j & 1) == 1 && (c0.j & 2) == 2) {
                    String s = ((n)t00).m.p(c0.k);
                    String s1 = ((n)t00).m.p(c0.l);
                    return this.j.f(s, s1);
                }
                return null;
            }
        }
        return (Field)((d)this.n).getValue();
    }

    public final L s() {
        Object object0 = this.o.d();
        i.d(object0, "_descriptor()");
        return (L)object0;
    }

    public abstract g0 t();

    @Override
    public final String toString() {
        return v0.c(this.s());
    }
}

