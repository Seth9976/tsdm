package Y1;

import C2.W;
import C2.X;
import C2.x;
import I2.s;
import N1.j;
import N1.n;
import N1.t;
import O1.h;
import O1.i;
import Q1.N;
import Q1.u;
import Q1.v;
import Q1.w;
import S1.g;
import Z1.c;
import java.util.ArrayList;
import java.util.List;
import o2.m;

public final class f extends N implements a {
    public int L;
    public final boolean M;
    public static final e N;
    public static final e O;

    static {
        f.N = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        f.O = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public f(j j0, N n0, i i0, l2.f f0, int v, N1.N n1, boolean z) {
        if(j0 != null) {
            if(i0 != null) {
                if(f0 != null) {
                    if(v != 0) {
                        super(j0, n0, i0, f0, v, n1);
                        this.L = 0;
                        this.M = z;
                        return;
                    }
                    f.H0(3);
                    throw null;
                }
                f.H0(2);
                throw null;
            }
            f.H0(1);
            throw null;
        }
        f.H0(0);
        throw null;
    }

    @Override  // Y1.a
    public final a C(x x0, ArrayList arrayList0, x x1, m1.f f0) {
        ArrayList arrayList1 = b.a.j(arrayList0, this.y0(), this);
        w w0 = x0 == null ? null : m.k(this, x0, h.a);
        u u0 = this.Y0(W.b);
        u0.o = arrayList1;
        u0.s = x1;
        u0.q = w0;
        u0.x = true;
        u0.w = true;
        a a0 = (f)u0.F.V0(u0);
        if(f0 != null) {
            ((v)a0).Z0(((N1.a)f0.i), f0.j);
        }
        if(a0 != null) {
            return a0;
        }
        f.H0(21);
        throw null;
    }

    @Override  // Q1.N
    public static void H0(int v) {
        Object[] arr_object = new Object[(v == 13 || v == 18 || v == 21 ? 2 : 3)];
        switch(v) {
            case 2: 
            case 7: {
                arr_object[0] = "name";
                break;
            }
            case 9: {
                arr_object[0] = "contextReceiverParameters";
                break;
            }
            case 10: {
                arr_object[0] = "typeParameters";
                break;
            }
            case 11: {
                arr_object[0] = "unsubstitutedValueParameters";
                break;
            }
            case 12: {
                arr_object[0] = "visibility";
                break;
            }
            case 14: {
                arr_object[0] = "newOwner";
                break;
            }
            case 3: 
            case 15: {
                arr_object[0] = "kind";
                break;
            }
            case 1: 
            case 6: 
            case 16: {
                arr_object[0] = "annotations";
                break;
            }
            case 4: 
            case 8: 
            case 17: {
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
            case 13: 
            case 18: 
            case 21: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            }
            default: {
                arr_object[0] = "containingDeclaration";
            }
        }
        switch(v) {
            case 13: {
                arr_object[1] = "initialize";
                break;
            }
            case 18: {
                arr_object[1] = "createSubstitutedCopy";
                break;
            }
            case 21: {
                arr_object[1] = "enhance";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
            }
        }
        switch(v) {
            case 5: 
            case 6: 
            case 7: 
            case 8: {
                arr_object[2] = "createJavaMethod";
                break;
            }
            case 9: 
            case 10: 
            case 11: 
            case 12: {
                arr_object[2] = "initialize";
                break;
            }
            case 14: 
            case 15: 
            case 16: 
            case 17: {
                arr_object[2] = "createSubstitutedCopy";
                break;
            }
            case 19: 
            case 20: {
                arr_object[2] = "enhance";
                break;
            }
            case 13: 
            case 18: 
            case 21: {
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s = String.format((v == 13 || v == 18 || v == 21 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 13 || v == 18 || v == 21 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    @Override  // Q1.N
    public final v U0(int v, j j0, t t0, N1.N n0, i i0, l2.f f0) {
        if(j0 != null) {
            if(v != 0) {
                if(i0 != null) {
                    if(f0 == null) {
                        f0 = this.getName();
                    }
                    v v1 = new f(j0, ((N)t0), i0, f0, v, n0, this.M);
                    int v2 = this.L;
                    boolean z = false;
                    switch(v2) {
                        case 1: 
                        case 3: {
                            break;
                        }
                        case 2: 
                        case 4: {
                            z = true;
                            break;
                        }
                        default: {
                            throw null;
                        }
                    }
                    ((f)v1).i1(z, X.e(v2));
                    return v1;
                }
                f.H0(16);
                throw null;
            }
            f.H0(15);
            throw null;
        }
        f.H0(14);
        throw null;
    }

    @Override  // Q1.N
    public final N g1(w w0, w w1, List list0, List list1, List list2, x x0, int v, n n0, n1.v v1) {
        I2.f f0;
        if(list0 != null) {
            if(list1 != null) {
                if(list2 != null) {
                    if(n0 != null) {
                        super.g1(w0, w1, list0, list1, list2, x0, v, n0, v1);
                        for(Object object0: s.h) {
                            I2.i i0 = (I2.i)object0;
                            i0.getClass();
                            if(i0.a != null && !z1.i.a(this.getName(), i0.a)) {
                                continue;
                            }
                            N2.e e0 = i0.b;
                            if(e0 != null) {
                                String s = this.getName().b();
                                z1.i.d(s, "functionDescriptor.name.asString()");
                                if(e0.i.matcher(s).matches()) {
                                    goto label_16;
                                }
                                continue;
                            }
                        label_16:
                            if(i0.c != null && !i0.c.contains(this.getName())) {
                                continue;
                            }
                            I2.e[] arr_e = i0.e;
                            for(int v2 = 0; v2 < arr_e.length; ++v2) {
                                if(arr_e[v2].a(this) != null) {
                                    f0 = new I2.f(false);  // 初始化器: LI2/g;-><init>(Z)V
                                    this.u = f0.a;
                                    return this;
                                }
                            }
                            f0 = ((String)i0.d.l(this)) == null ? I2.f.c : new I2.f(false);  // 初始化器: LI2/g;-><init>(Z)V
                            this.u = f0.a;
                            return this;
                        }
                        f0 = I2.f.b;
                        this.u = f0.a;
                        return this;
                    }
                    f.H0(12);
                    throw null;
                }
                f.H0(11);
                throw null;
            }
            f.H0(10);
            throw null;
        }
        f.H0(9);
        throw null;
    }

    public static f h1(j j0, c c0, l2.f f0, g g0, boolean z) {
        if(j0 != null) {
            if(f0 != null) {
                return new f(j0, null, c0, f0, 1, g0, z);
            }
            f.H0(7);
            throw null;
        }
        f.H0(5);
        throw null;
    }

    public final void i1(boolean z, boolean z1) {
        int v;
        if(!z) {
            v = z1 ? 3 : 1;
        }
        else if(z1) {
            v = 4;
        }
        else {
            v = 2;
        }
        this.L = v;
    }

    @Override  // Q1.v, N1.b
    public final boolean r0() {
        return X.e(this.L);
    }
}

