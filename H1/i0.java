package H1;

import E1.g;
import E1.s;
import N1.K;
import N1.c;
import Q1.M;
import android.support.v4.media.session.a;
import m1.d;
import m1.e;
import z1.i;
import z1.n;
import z1.t;

public abstract class i0 extends e0 implements g {
    public final r0 j;
    public final Object k;
    public static final s[] l;

    static {
        n n0 = new n(t.a.b(i0.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;");
        i0.l = new s[]{t.a.f(n0)};
    }

    public i0() {
        this.j = t0.n(null, new h0(this, 1));
        h0 h00 = new h0(this, 0);
        this.k = a.K(e.i, h00);
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof i0 && i.a(this.s(), ((i0)object0).s());
    }

    @Override  // H1.s
    public final I1.e f() {
        return (I1.e)((d)this.k).getValue();
    }

    @Override  // E1.b
    public final String getName() {
        return "<set-" + this.s().k + '>';
    }

    @Override
    public final int hashCode() {
        return this.s().hashCode();
    }

    @Override  // H1.s
    public final c n() {
        s s0 = i0.l[0];
        Object object0 = this.j.d();
        i.d(object0, "<get-descriptor>(...)");
        return (M)object0;
    }

    @Override  // H1.e0
    public final K r() {
        s s0 = i0.l[0];
        Object object0 = this.j.d();
        i.d(object0, "<get-descriptor>(...)");
        return (M)object0;
    }

    @Override
    public final String toString() {
        return "setter of " + this.s();
    }
}

