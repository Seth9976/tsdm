package H1;

import A2.z;
import C2.O;
import C2.Z;
import C2.x;
import E1.C;
import E1.d;
import E1.s;
import N1.Q;
import N1.e;
import N1.g;
import java.lang.reflect.Array;
import java.util.List;
import n1.l;
import y1.a;
import z1.i;
import z1.j;
import z1.n;
import z1.t;

public final class m0 implements j {
    public final x a;
    public final r0 b;
    public final r0 c;
    public final r0 d;
    public static final s[] e;

    static {
        n n0 = new n(t.a.b(m0.class), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;");
        n n1 = new n(t.a.b(m0.class), "arguments", "getArguments()Ljava/util/List;");
        m0.e = new s[]{t.a.f(n0), t.a.f(n1)};
    }

    public m0(x x0, a a0) {
        i.e(x0, "type");
        super();
        this.a = x0;
        r0 r00 = a0 instanceof r0 ? ((r0)a0) : null;
        if(r00 == null) {
            r00 = a0 == null ? null : t0.n(null, a0);
        }
        this.b = r00;
        this.c = t0.n(null, new l0(this, 1));
        this.d = t0.n(null, new A2.j(this, a0));
    }

    public final d a(x x0) {
        g g0 = x0.I0().i();
        if(g0 instanceof e) {
            Class class0 = y0.j(((e)g0));
            if(class0 == null) {
                return null;
            }
            if(class0.isArray()) {
                O o0 = (O)l.V(x0.v0());
                if(o0 != null) {
                    x x1 = o0.b();
                    if(x1 != null) {
                        d d0 = this.a(x1);
                        if(d0 == null) {
                            throw new p0("Cannot determine classifier for array element type: " + this, 0);
                        }
                        return new A(Array.newInstance(n1.j.m(C.D(d0)), 0).getClass());
                    }
                }
                return new A(class0);
            }
            if(!Z.e(x0)) {
                Class class1 = (Class)T1.d.b.get(class0);
                if(class1 != null) {
                    class0 = class1;
                }
                return new A(class0);
            }
            return new A(class0);
        }
        if(g0 instanceof Q) {
            return new n0(null, ((Q)g0));
        }
        if(g0 instanceof z) {
            throw new p0("An operation is not implemented: Type alias classifiers are not yet supported");  // 初始化器: Ljava/lang/Error;-><init>(Ljava/lang/String;)V
        }
        return null;
    }

    public final List b() {
        s s0 = m0.e[1];
        Object object0 = this.d.d();
        i.d(object0, "<get-arguments>(...)");
        return (List)object0;
    }

    public final d c() {
        s s0 = m0.e[0];
        return (d)this.c.d();
    }

    // 去混淆评级： 低(40)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof m0 && i.a(this.a, ((m0)object0).a) && i.a(this.c(), ((m0)object0).c()) && this.b().equals(((m0)object0).b());
    }

    @Override
    public final int hashCode() {
        int v = this.a.hashCode();
        d d0 = this.c();
        return d0 == null ? this.b().hashCode() + v * 961 : this.b().hashCode() + (v * 0x1F + d0.hashCode()) * 0x1F;
    }

    @Override
    public final String toString() {
        return v0.d(this.a);
    }
}

