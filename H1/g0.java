package H1;

import E1.n;
import E1.s;
import N1.K;
import N1.c;
import Q1.L;
import android.support.v4.media.session.a;
import m1.d;
import m1.e;
import z1.i;
import z1.t;

public abstract class g0 extends e0 implements n {
    public final r0 j;
    public final Object k;
    public static final s[] l;

    static {
        z1.n n0 = new z1.n(t.a.b(g0.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;");
        g0.l = new s[]{t.a.f(n0)};
    }

    public g0() {
        this.j = t0.n(null, new f0(this, 1));
        f0 f00 = new f0(this, 0);
        this.k = a.K(e.i, f00);
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof g0 && i.a(this.s(), ((g0)object0).s());
    }

    @Override  // H1.s
    public final I1.e f() {
        return (I1.e)((d)this.k).getValue();
    }

    @Override  // E1.b
    public final String getName() {
        return "<get-" + this.s().k + '>';
    }

    @Override
    public final int hashCode() {
        return this.s().hashCode();
    }

    @Override  // H1.s
    public final c n() {
        s s0 = g0.l[0];
        Object object0 = this.j.d();
        i.d(object0, "<get-descriptor>(...)");
        return (L)object0;
    }

    @Override  // H1.e0
    public final K r() {
        s s0 = g0.l[0];
        Object object0 = this.j.d();
        i.d(object0, "<get-descriptor>(...)");
        return (L)object0;
    }

    @Override
    public final String toString() {
        return "getter of " + this.s();
    }
}

