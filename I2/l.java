package I2;

import C2.B;
import C2.G;
import C2.I;
import C2.Z;
import C2.b0;
import C2.x;
import E1.C;
import K1.m;
import K1.n;
import N1.Q;
import N1.w;
import N1.z;
import Q1.U;
import Y1.f;
import java.util.List;
import s2.d;
import z1.i;

public final class l implements e {
    public final int a;
    public static final l b;
    public static final l c;

    static {
        l.b = new l(0);
        l.c = new l(1);
    }

    public l(int v) {
        this.a = v;
        super();
    }

    @Override  // I2.e
    public final String a(f f0) {
        return C.Q(this, f0);
    }

    @Override  // I2.e
    public final boolean b(f f0) {
        B b0;
        if(this.a != 0) {
            List list0 = f0.y0();
            i.d(list0, "functionDescriptor.valueParameters");
            if(!list0.isEmpty()) {
                for(Object object0: list0) {
                    i.d(((U)object0), "it");
                    if(d.a(((U)object0)) || ((U)object0).r != null) {
                        return false;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            return true;
        }
        U u0 = (U)f0.y0().get(1);
        i.d(u0, "secondParameter");
        z z0 = d.j(u0);
        m.d.getClass();
        N1.e e0 = w.d(z0, n.Q);
        if(e0 == null) {
            b0 = null;
        }
        else {
            I.j.getClass();
            List list1 = e0.H().k();
            i.d(list1, "kPropertyClass.typeConstructor.parameters");
            Object object1 = n1.l.T(list1);
            i.d(object1, "kPropertyClass.typeConstructor.parameters.single()");
            List list2 = n1.m.j(new G(((Q)object1)));
            b0 = C2.d.q(I.k, e0, list2);
        }
        if(b0 != null) {
            x x0 = u0.d();
            i.d(x0, "secondParameter.type");
            b0 b00 = Z.g(x0, false);
            return D2.d.a.b(b0, b00);
        }
        return false;
    }

    @Override  // I2.e
    public final String c() {
        return this.a == 0 ? "second parameter must be of type KProperty<*> or its supertype" : "should not have varargs or parameters with default values";
    }
}

