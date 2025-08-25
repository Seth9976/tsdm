package I2;

import A2.z;
import C2.B;
import C2.b0;
import C2.x;
import K1.n;
import N1.e;
import N1.j;
import N1.t;
import Q1.U;
import Q1.o;
import Q1.w;
import b.a;
import java.util.Collection;
import java.util.List;
import n1.l;
import o2.g;
import s2.d;
import w2.c;
import y1.b;
import z1.i;
import z1.k;

public final class h extends k implements b {
    public final int j;
    public static final h k;
    public static final h l;
    public static final h m;
    public static final h n;
    public static final h o;
    public static final h p;
    public static final h q;
    public static final h r;
    public static final h s;

    static {
        h.k = new h(1, 0);
        h.l = new h(1, 1);
        h.m = new h(1, 2);
        h.n = new h(1, 3);
        h.o = new h(1, 4);
        h.p = new h(1, 5);
        h.q = new h(1, 6);
        h.r = new h(1, 7);
        h.s = new h(1, 8);
    }

    public h(int v, int v1) {
        this.j = v1;
        super(v);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        boolean z3;
        boolean z1;
        boolean z = true;
        String s = null;
        switch(this.j) {
            case 0: {
                i.e(((t)object0), "$this$null");
                return null;
            }
            case 1: {
                i.e(((t)object0), "$this$null");
                return null;
            }
            case 2: {
                i.e(((t)object0), "$this$null");
                return null;
            }
            case 3: {
                i.e(((t)object0), "$this$$receiver");
                List list0 = ((t)object0).y0();
                i.d(list0, "valueParameters");
                U u0 = (U)l.N(list0);
                return u0 != null && !d.a(u0) && u0.r == null ? null : "last parameter should not have a default value or be a vararg";
            }
            case 4: {
                i.e(((t)object0), "$this$$receiver");
                j j0 = ((t)object0).l();
                i.d(j0, "containingDeclaration");
                if(!(j0 instanceof e) || !K1.i.b(((e)j0), n.a)) {
                    Collection collection0 = ((t)object0).p();
                    i.d(collection0, "overriddenDescriptors");
                    if(!collection0.isEmpty()) {
                        for(Object object1: collection0) {
                            j j1 = ((t)object1).l();
                            i.d(j1, "it.containingDeclaration");
                            if(j1 instanceof e && K1.i.b(((e)j1), n.a)) {
                                return null;
                            }
                            if(false) {
                                break;
                            }
                        }
                    }
                    j j2 = ((t)object0).l();
                    e e0 = j2 instanceof e ? ((e)j2) : null;
                    if(e0 == null) {
                    label_46:
                        StringBuilder stringBuilder0 = new StringBuilder("must override \'\'equals()\'\' in Any");
                        j j3 = ((t)object0).l();
                        i.d(j3, "containingDeclaration");
                        if(g.e(j3)) {
                            j j4 = ((t)object0).l();
                            i.c(j4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                            B b1 = ((e)j4).q();
                            i.d(b1, "containingDeclaration as…ssDescriptor).defaultType");
                            b0 b01 = a.Z(b1);
                            stringBuilder0.append(" or define \'\'equals(other: " + n2.g.d.Y(b01) + "): Boolean\'\'");
                        }
                        s = stringBuilder0.toString();
                        i.d(s, "StringBuilder().apply(builderAction).toString()");
                    }
                    else {
                        if(!g.e(e0)) {
                            e0 = null;
                        }
                        if(e0 == null) {
                            goto label_46;
                        }
                        else {
                            B b0 = e0.q();
                            if(b0 == null) {
                                goto label_46;
                            }
                            else {
                                b0 b00 = a.Z(b0);
                                if(b00 == null) {
                                    goto label_46;
                                }
                                else {
                                    x x0 = ((t)object0).o();
                                    if(x0 == null || !i.a(((o)(((t)object0))).getName(), I2.t.d) || !K1.i.B(x0, n.h) && !K1.i.E(x0) || ((t)object0).y0().size() != 1) {
                                        goto label_46;
                                    }
                                    else {
                                        x x1 = ((U)((t)object0).y0().get(0)).d();
                                        i.d(x1, "valueParameters[0].type");
                                        if(!i.a(a.Z(x1), b00) || !((t)object0).w0().isEmpty() || ((t)object0).g0() != null) {
                                            goto label_46;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return s;
            }
            case 5: {
                i.e(((t)object0), "$this$$receiver");
                w w0 = ((t)object0).F();
                if(w0 == null) {
                    w0 = ((t)object0).g0();
                }
                if(w0 == null) {
                    z = false;
                }
                else {
                    x x2 = ((t)object0).o();
                    if(x2 == null) {
                        z1 = false;
                    }
                    else {
                        x x3 = w0.d();
                        z1 = D2.d.a.b(x2, x3);
                    }
                    if(!z1) {
                        w2.d d0 = w0.S0();
                        i.d(d0, "receiver.value");
                        if(d0 instanceof c) {
                            e e1 = ((c)d0).i;
                            if(e1.z()) {
                                l2.b b2 = d.f(e1);
                                if(b2 == null) {
                                    z3 = false;
                                }
                                else {
                                    N1.g g0 = N1.w.e(d.j(e1), b2);
                                    z z2 = g0 instanceof z ? ((z)g0) : null;
                                    if(z2 == null) {
                                        z3 = false;
                                    }
                                    else {
                                        x x4 = ((t)object0).o();
                                        if(x4 == null) {
                                            z3 = false;
                                        }
                                        else {
                                            B b3 = z2.T0();
                                            z3 = D2.d.a.b(x4, b3);
                                        }
                                    }
                                }
                            }
                            else {
                                z3 = false;
                            }
                        }
                        else {
                            z3 = false;
                        }
                        if(!z3) {
                            return "receiver must be a supertype of the return type";
                        }
                    }
                }
                return z ? null : "receiver must be a supertype of the return type";
            }
            case 6: {
                i.e(((K1.i)object0), "$this$null");
                return ((K1.i)object0).s(K1.k.n);
            }
            case 7: {
                i.e(((K1.i)object0), "$this$null");
                return ((K1.i)object0).s(K1.k.r);
            }
            default: {
                i.e(((K1.i)object0), "$this$null");
                return ((K1.i)object0).w();
            }
        }
    }
}

