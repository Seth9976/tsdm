package Y1;

import C2.X;
import C2.x;
import N1.N;
import N1.e;
import N1.j;
import N1.n;
import N1.t;
import O1.h;
import O1.i;
import Q1.k;
import Q1.v;
import Q1.w;
import S1.g;
import java.util.ArrayList;
import java.util.List;
import m1.f;
import n1.u;
import o2.m;

public final class b extends k implements a {
    public Boolean M;
    public Boolean N;

    public b(e e0, b b0, i i0, boolean z, int v, N n0) {
        if(e0 != null) {
            if(i0 != null) {
                if(v != 0) {
                    if(n0 != null) {
                        super(e0, b0, i0, z, v, n0);
                        this.M = null;
                        this.N = null;
                        return;
                    }
                    b.H0(3);
                    throw null;
                }
                b.H0(2);
                throw null;
            }
            b.H0(1);
            throw null;
        }
        b.H0(0);
        throw null;
    }

    @Override  // Y1.a
    public final a C(x x0, ArrayList arrayList0, x x1, f f0) {
        a a0 = this.k1(this.e1(), null, this.n0(), this.s(), this.n());
        w w0 = x0 == null ? null : m.k(a0, x0, h.a);
        w w1 = this.r;
        List list0 = this.t();
        ArrayList arrayList1 = b.a.j(arrayList0, this.y0(), ((t)a0));
        int v = this.j();
        n n0 = this.c();
        ((v)a0).X0(w0, w1, u.i, list0, arrayList1, x1, v, n0);
        if(f0 != null) {
            ((v)a0).Z0(((N1.a)f0.i), f0.j);
        }
        return a0;
    }

    @Override  // Q1.k
    public static void H0(int v) {
        Object[] arr_object = new Object[(v == 11 || v == 18 ? 2 : 3)];
        switch(v) {
            case 3: 
            case 6: 
            case 10: {
                arr_object[0] = "source";
                break;
            }
            case 7: 
            case 12: {
                arr_object[0] = "newOwner";
                break;
            }
            case 2: 
            case 8: 
            case 13: {
                arr_object[0] = "kind";
                break;
            }
            case 14: {
                arr_object[0] = "sourceElement";
                break;
            }
            case 1: 
            case 5: 
            case 9: 
            case 15: {
                arr_object[0] = "annotations";
                break;
            }
            case 16: {
                arr_object[0] = "enhancedValueParameterTypes";
                break;
            }
            case 17: {
                arr_object[0] = "enhancedReturnType";
                break;
            }
            case 11: 
            case 18: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            }
            default: {
                arr_object[0] = "containingDeclaration";
            }
        }
        switch(v) {
            case 11: {
                arr_object[1] = "createSubstitutedCopy";
                break;
            }
            case 18: {
                arr_object[1] = "enhance";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
            }
        }
        switch(v) {
            case 4: 
            case 5: 
            case 6: {
                arr_object[2] = "createJavaConstructor";
                break;
            }
            case 7: 
            case 8: 
            case 9: 
            case 10: {
                arr_object[2] = "createSubstitutedCopy";
                break;
            }
            case 12: 
            case 13: 
            case 14: 
            case 15: {
                arr_object[2] = "createDescriptor";
                break;
            }
            case 16: 
            case 17: {
                arr_object[2] = "enhance";
                break;
            }
            case 11: 
            case 18: {
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s = String.format((v == 11 || v == 18 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 11 || v == 18 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    @Override  // Q1.k
    public final v U0(int v, j j0, t t0, N n0, i i0, l2.f f0) {
        return this.k1(j0, t0, v, i0, n0);
    }

    @Override  // Q1.v
    public final void a1(boolean z) {
        this.M = Boolean.valueOf(z);
    }

    @Override  // Q1.v
    public final void b1(boolean z) {
        this.N = Boolean.valueOf(z);
    }

    @Override  // Q1.k
    public final k d1(int v, j j0, t t0, N n0, i i0, l2.f f0) {
        return this.k1(j0, t0, v, i0, n0);
    }

    public static b j1(e e0, i i0, boolean z, g g0) {
        if(e0 != null) {
            return new b(e0, null, i0, z, 1, g0);
        }
        b.H0(4);
        throw null;
    }

    public final b k1(j j0, t t0, int v, i i0, N n0) {
        if(j0 != null) {
            if(v != 0) {
                if(i0 != null) {
                    if(n0 != null) {
                        if(v != 1 && v != 4) {
                            throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + j0 + "\nkind: " + X.o(v));
                        }
                        b b0 = new b(((e)j0), ((b)t0), i0, this.L, v, n0);
                        Boolean boolean0 = this.M;
                        boolean0.getClass();
                        b0.M = boolean0;
                        Boolean boolean1 = this.N;
                        boolean1.getClass();
                        b0.N = boolean1;
                        return b0;
                    }
                    b.H0(10);
                    throw null;
                }
                b.H0(9);
                throw null;
            }
            b.H0(8);
            throw null;
        }
        b.H0(7);
        throw null;
    }

    @Override  // Q1.v, N1.b
    public final boolean r0() {
        return this.N.booleanValue();
    }
}

