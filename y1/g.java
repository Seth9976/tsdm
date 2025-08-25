package Y1;

import C2.Z;
import C2.x;
import K1.s;
import N1.L;
import N1.N;
import N1.O;
import N1.j;
import N1.n;
import O1.h;
import O1.i;
import Q1.K;
import Q1.M;
import Q1.U;
import Q1.w;
import Z1.c;
import java.util.ArrayList;
import m1.f;
import n1.u;
import o2.m;
import z1.k;

public class g extends K implements a {
    public final boolean I;
    public final f J;

    public g(j j0, i i0, int v, n n0, boolean z, l2.f f0, N n1, L l0, int v1, boolean z1, f f1) {
        if(j0 != null) {
            if(i0 != null) {
                if(v != 0) {
                    if(n0 != null) {
                        if(f0 != null) {
                            if(n1 != null) {
                                if(v1 != 0) {
                                    super(j0, l0, i0, v, n0, z, f0, v1, n1, false, false, false, false, false);
                                    this.I = z1;
                                    this.J = f1;
                                    return;
                                }
                                g.H0(6);
                                throw null;
                            }
                            g.H0(5);
                            throw null;
                        }
                        g.H0(4);
                        throw null;
                    }
                    g.H0(3);
                    throw null;
                }
                g.H0(2);
                throw null;
            }
            g.H0(1);
            throw null;
        }
        g.H0(0);
        throw null;
    }

    @Override  // Y1.a
    public final a C(x x0, ArrayList arrayList0, x x1, f f0) {
        M m2;
        Q1.L l4;
        w w0 = null;
        L l0 = this.a() == this ? null : this.a();
        j j0 = this.l();
        i i0 = this.s();
        int v = this.j();
        n n0 = this.c();
        l2.f f1 = this.getName();
        N n1 = this.n();
        int v1 = this.n0();
        g g0 = new g(j0, i0, v, n0, this.n, f1, n1, l0, v1, this.I, f0);
        Q1.L l1 = this.E;
        if(l1 == null) {
            l4 = null;
        }
        else {
            i i1 = l1.s();
            int v2 = l1.j();
            n n2 = l1.c();
            boolean z = l1.m;
            int v3 = this.n0();
            Q1.L l2 = l0 == null ? null : l0.b();
            N n3 = l1.n();
            Q1.L l3 = new Q1.L(g0, i1, v2, n2, z, l1.n, l1.q, v3, l2, n3);
            l3.t = l1.t;
            l3.u = x1;
            l4 = l3;
        }
        M m0 = this.F;
        if(m0 == null) {
            m2 = null;
        }
        else {
            i i2 = m0.s();
            int v4 = m0.j();
            n n4 = m0.c();
            boolean z1 = m0.m;
            int v5 = this.n0();
            M m1 = l0 == null ? null : l0.e();
            N n5 = m0.n();
            m2 = new M(g0, i2, v4, n4, z1, m0.n, m0.q, v5, m1, n5);
            m2.t = m2.t;
            U u0 = (U)m0.y0().get(0);
            if(u0 != null) {
                m2.u = u0;
                goto label_43;
            }
            M.H0(6);
            throw null;
        }
    label_43:
        g0.W0(l4, m2, this.G, this.H);
        k k0 = this.p;
        if(k0 != null) {
            g0.X0(this.o, ((y1.a)k0));
        }
        g0.M(this.p());
        if(x0 != null) {
            w0 = m.k(this, x0, h.a);
        }
        g0.Z0(x1, this.t(), this.B, w0, u.i);
        return g0;
    }

    @Override  // Q1.K
    public static void H0(int v) {
        Object[] arr_object = new Object[(v == 21 ? 2 : 3)];
        switch(v) {
            case 1: 
            case 8: {
                arr_object[0] = "annotations";
                break;
            }
            case 2: 
            case 9: {
                arr_object[0] = "modality";
                break;
            }
            case 3: 
            case 10: {
                arr_object[0] = "visibility";
                break;
            }
            case 4: 
            case 11: {
                arr_object[0] = "name";
                break;
            }
            case 13: {
                arr_object[0] = "newOwner";
                break;
            }
            case 14: {
                arr_object[0] = "newModality";
                break;
            }
            case 15: {
                arr_object[0] = "newVisibility";
                break;
            }
            case 6: 
            case 16: {
                arr_object[0] = "kind";
                break;
            }
            case 17: {
                arr_object[0] = "newName";
                break;
            }
            case 5: 
            case 12: 
            case 18: {
                arr_object[0] = "source";
                break;
            }
            case 19: {
                arr_object[0] = "enhancedValueParameterTypes";
                break;
            }
            case 20: {
                arr_object[0] = "enhancedReturnType";
                break;
            }
            case 21: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            }
            case 22: {
                arr_object[0] = "inType";
                break;
            }
            default: {
                arr_object[0] = "containingDeclaration";
            }
        }
        arr_object[1] = v == 21 ? "enhance" : "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        switch(v) {
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 12: {
                arr_object[2] = "create";
                break;
            }
            case 13: 
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: {
                arr_object[2] = "createSubstitutedCopy";
                break;
            }
            case 19: 
            case 20: {
                arr_object[2] = "enhance";
                break;
            }
            case 21: {
                break;
            }
            case 22: {
                arr_object[2] = "setInType";
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s = String.format((v == 21 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalArgumentException illegalArgumentException0 = v == 21 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalArgumentException0;
    }

    @Override  // Q1.K
    public final boolean Q() {
        x x0 = this.d();
        if(this.I) {
            z1.i.e(x0, "type");
            if((K1.i.F(x0) || s.a(x0)) && !Z.e(x0) || K1.i.G(x0)) {
                z1.i.d(W1.x.p, "ENHANCED_NULLABILITY_ANNOTATION");
                return !D2.g.u(x0, W1.x.p) || K1.i.G(x0);
            }
        }
        return false;
    }

    @Override  // Q1.K
    public final K U0(j j0, int v, n n0, L l0, int v1, l2.f f0) {
        O o0 = N.c;
        if(j0 != null) {
            if(v != 0) {
                if(n0 != null) {
                    if(v1 != 0) {
                        if(f0 != null) {
                            return new g(j0, this.s(), v, n0, this.n, f0, o0, l0, v1, this.I, this.J);
                        }
                        g.H0(17);
                        throw null;
                    }
                    g.H0(16);
                    throw null;
                }
                g.H0(15);
                throw null;
            }
            g.H0(14);
            throw null;
        }
        g.H0(13);
        throw null;
    }

    @Override  // Q1.K
    public final void Y0(x x0) {
    }

    @Override  // Q1.K, N1.b
    public final Object Z(N1.a a0) {
        return this.J == null || !((N1.a)this.J.i).equals(a0) ? null : this.J.j;
    }

    public static g a1(j j0, c c0, n n0, boolean z, l2.f f0, S1.g g0, boolean z1) {
        if(j0 != null) {
            if(f0 != null) {
                return new g(j0, c0, 1, n0, z, f0, g0, null, 1, z1, null);
            }
            g.H0(11);
            throw null;
        }
        g.H0(7);
        throw null;
    }

    @Override  // Q1.V, N1.b
    public final boolean r0() {
        return false;
    }
}

