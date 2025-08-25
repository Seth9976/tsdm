package H1;

import A2.l;
import A2.p;
import A2.q;
import B2.a;
import E1.s;
import E1.t;
import E1.w;
import N1.Q;
import N1.e;
import N1.j;
import S1.c;
import e2.h;
import m1.m;
import z1.i;
import z1.n;

public final class n0 implements t {
    public final Q i;
    public final r0 j;
    public final o0 k;
    public static final s[] l;

    static {
        n n0 = new n(z1.t.a.b(n0.class), "upperBounds", "getUpperBounds()Ljava/util/List;");
        n0.l = new s[]{z1.t.a.f(n0)};
    }

    public n0(o0 o00, Q q0) {
        i.e(q0, "descriptor");
        A a0;
        super();
        this.i = q0;
        c c0 = null;
        this.j = t0.n(null, new l(this, 12));
        if(o00 == null) {
            j j0 = q0.l();
            i.d(j0, "descriptor.containingDeclaration");
            if(j0 instanceof e) {
                a0 = n0.e(((e)j0));
                i.d(a0, "when (val declaration = … $declaration\")\n        }");
                o00 = a0;
            }
            else {
                if(!(j0 instanceof N1.c)) {
                    throw new p0("Unknown type parameter container: " + j0, 0);
                }
                j j1 = ((N1.c)j0).l();
                i.d(j1, "declaration.containingDeclaration");
                if(j1 instanceof e) {
                    a0 = j0.x0(new a(n0.e(((e)j1))), m.a);
                    i.d(a0, "when (val declaration = … $declaration\")\n        }");
                    o00 = a0;
                }
                else {
                    q q1 = j0 instanceof q ? ((q)j0) : null;
                    if(q1 == null) {
                        throw new p0("Non-class callable descriptor must be deserialized: " + j0, 0);
                    }
                    p p0 = q1.w();
                    h h0 = p0 instanceof h ? ((h)p0) : null;
                    c c1 = h0 == null ? null : h0.k;
                    if(c1 instanceof c) {
                        c0 = c1;
                    }
                    if(c0 != null) {
                        Class class0 = c0.a;
                        if(class0 != null) {
                            a0 = j0.x0(new a(((A)n1.j.p(class0))), m.a);
                            i.d(a0, "when (val declaration = … $declaration\")\n        }");
                            o00 = a0;
                            this.k = o00;
                            return;
                        }
                    }
                    throw new p0("Container of deserialized member is not resolved: " + q1, 0);
                }
            }
        }
        this.k = o00;
    }

    public final String c() {
        String s = this.i.getName().b();
        i.d(s, "descriptor.name.asString()");
        return s;
    }

    public static A e(e e0) {
        Class class0 = y0.j(e0);
        E1.c c0 = class0 == null ? null : n1.j.p(class0);
        if(((A)c0) == null) {
            throw new p0("Type parameter container is not resolved: " + e0.l(), 0);
        }
        return (A)c0;
    }

    // 去混淆评级： 低(30)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof n0 && i.a(this.k, ((n0)object0).k) && this.c().equals(((n0)object0).c());
    }

    @Override
    public final int hashCode() {
        return this.c().hashCode() + this.k.hashCode() * 0x1F;
    }

    @Override
    public final String toString() {
        w w0;
        StringBuilder stringBuilder0 = new StringBuilder();
        switch(P.i.b(this.i.B())) {
            case 0: {
                w0 = w.i;
                break;
            }
            case 1: {
                w0 = w.j;
                break;
            }
            case 2: {
                w0 = w.k;
                break;
            }
            default: {
                throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
            }
        }
        switch(w0.ordinal()) {
            case 0: {
                break;
            }
            case 1: {
                stringBuilder0.append("in ");
                break;
            }
            case 2: {
                stringBuilder0.append("out ");
                break;
            }
            default: {
                throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
            }
        }
        stringBuilder0.append(this.c());
        return stringBuilder0.toString();
    }
}

