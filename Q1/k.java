package Q1;

import B2.i;
import C2.T;
import C2.W;
import C2.x;
import N1.L;
import N1.N;
import N1.O;
import N1.b;
import N1.c;
import N1.e;
import N1.j;
import N1.l;
import N1.n;
import O1.g;
import O1.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import l2.f;
import y1.a;
import z1.k;

public class K extends V implements L {
    public List A;
    public w B;
    public w C;
    public ArrayList D;
    public Q1.L E;
    public M F;
    public t G;
    public t H;
    public final boolean n;
    public i o;
    public k p;
    public final int q;
    public n r;
    public Collection s;
    public final L t;
    public final int u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final boolean z;

    public K(j j0, L l0, O1.i i0, int v, n n0, boolean z, f f0, int v1, N n1, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5) {
        if(j0 != null) {
            if(i0 != null) {
                if(v != 0) {
                    if(n0 != null) {
                        if(f0 != null) {
                            if(v1 != 0) {
                                if(n1 != null) {
                                    super(j0, i0, f0, null, n1);
                                    this.n = z;
                                    this.s = null;
                                    this.A = Collections.EMPTY_LIST;
                                    this.q = v;
                                    this.r = n0;
                                    if(l0 == null) {
                                        l0 = this;
                                    }
                                    this.t = l0;
                                    this.u = v1;
                                    this.v = z1;
                                    this.w = z2;
                                    this.x = z3;
                                    this.y = z4;
                                    this.z = z5;
                                    return;
                                }
                                K.H0(6);
                                throw null;
                            }
                            K.H0(5);
                            throw null;
                        }
                        K.H0(4);
                        throw null;
                    }
                    K.H0(3);
                    throw null;
                }
                K.H0(2);
                throw null;
            }
            K.H0(1);
            throw null;
        }
        K.H0(0);
        throw null;
    }

    @Override  // N1.U
    public final boolean D0() {
        return this.v;
    }

    @Override  // N1.x
    public boolean E() {
        return this.y;
    }

    @Override  // Q1.V, N1.b
    public final w F() {
        return this.B;
    }

    @Override  // N1.L
    public final boolean G() {
        return this.z;
    }

    @Override  // Q1.V
    public static void H0(int v) {
        IllegalStateException illegalStateException0;
        int v1;
        String s;
        if(v == 28 || v == 38 || v == 39 || v == 41 || v == 42) {
            s = "@NotNull method %s.%s must not return null";
        }
        else {
            switch(v) {
                case 21: 
                case 22: 
                case 23: 
                case 24: 
                case 25: 
                case 26: {
                    s = "@NotNull method %s.%s must not return null";
                    break;
                }
                default: {
                    s = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                }
            }
        }
        if(v == 28 || v == 38 || v == 39 || v == 41 || v == 42) {
            v1 = 2;
        }
        else {
            switch(v) {
                case 21: 
                case 22: 
                case 23: 
                case 24: 
                case 25: 
                case 26: {
                    v1 = 2;
                    break;
                }
                default: {
                    v1 = 3;
                }
            }
        }
        Object[] arr_object = new Object[v1];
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
            case 4: 
            case 11: {
                arr_object[0] = "name";
                break;
            }
            case 14: {
                arr_object[0] = "inType";
                break;
            }
            case 15: 
            case 17: {
                arr_object[0] = "outType";
                break;
            }
            case 16: 
            case 18: {
                arr_object[0] = "typeParameters";
                break;
            }
            case 19: {
                arr_object[0] = "contextReceiverParameters";
                break;
            }
            case 3: 
            case 10: 
            case 20: {
                arr_object[0] = "visibility";
                break;
            }
            case 27: {
                arr_object[0] = "originalSubstitutor";
                break;
            }
            case 29: {
                arr_object[0] = "copyConfiguration";
                break;
            }
            case 30: {
                arr_object[0] = "substitutor";
                break;
            }
            case 0x1F: {
                arr_object[0] = "accessorDescriptor";
                break;
            }
            case 0x20: {
                arr_object[0] = "newOwner";
                break;
            }
            case 33: {
                arr_object[0] = "newModality";
                break;
            }
            case 34: {
                arr_object[0] = "newVisibility";
                break;
            }
            case 5: 
            case 12: 
            case 35: {
                arr_object[0] = "kind";
                break;
            }
            case 36: {
                arr_object[0] = "newName";
                break;
            }
            case 6: 
            case 13: 
            case 37: {
                arr_object[0] = "source";
                break;
            }
            case 40: {
                arr_object[0] = "overriddenDescriptors";
                break;
            }
            case 21: 
            case 22: 
            case 23: 
            case 24: 
            case 25: 
            case 26: 
            case 28: 
            case 38: 
            case 39: 
            case 41: 
            case 42: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            }
            default: {
                arr_object[0] = "containingDeclaration";
            }
        }
        switch(v) {
            case 21: {
                arr_object[1] = "getTypeParameters";
                break;
            }
            case 22: {
                arr_object[1] = "getContextReceiverParameters";
                break;
            }
            case 23: {
                arr_object[1] = "getReturnType";
                break;
            }
            case 24: {
                arr_object[1] = "getModality";
                break;
            }
            case 25: {
                arr_object[1] = "getVisibility";
                break;
            }
            case 26: {
                arr_object[1] = "getAccessors";
                break;
            }
            case 28: {
                arr_object[1] = "getSourceToUseForCopy";
                break;
            }
            case 38: {
                arr_object[1] = "getOriginal";
                break;
            }
            case 39: {
                arr_object[1] = "getKind";
                break;
            }
            case 41: {
                arr_object[1] = "getOverriddenDescriptors";
                break;
            }
            case 42: {
                arr_object[1] = "copy";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
            }
        }
        switch(v) {
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: {
                arr_object[2] = "create";
                break;
            }
            case 14: {
                arr_object[2] = "setInType";
                break;
            }
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: {
                arr_object[2] = "setType";
                break;
            }
            case 20: {
                arr_object[2] = "setVisibility";
                break;
            }
            case 27: {
                arr_object[2] = "substitute";
                break;
            }
            case 29: {
                arr_object[2] = "doSubstitute";
                break;
            }
            case 30: 
            case 0x1F: {
                arr_object[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            }
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: {
                arr_object[2] = "createSubstitutedCopy";
                break;
            }
            case 40: {
                arr_object[2] = "setOverriddenDescriptors";
                break;
            }
            case 21: 
            case 22: 
            case 23: 
            case 24: 
            case 25: 
            case 26: 
            case 28: 
            case 38: 
            case 39: 
            case 41: 
            case 42: {
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s1 = String.format(s, arr_object);
        if(v == 28 || v == 38 || v == 39 || v == 41 || v == 42) {
            illegalStateException0 = new IllegalStateException(s1);
        }
        else {
            switch(v) {
                case 21: 
                case 22: 
                case 23: 
                case 24: 
                case 25: 
                case 26: {
                    illegalStateException0 = new IllegalStateException(s1);
                    break;
                }
                default: {
                    illegalStateException0 = new IllegalArgumentException(s1);
                }
            }
        }
        throw illegalStateException0;
    }

    @Override  // N1.c
    public final void M(Collection collection0) {
        if(collection0 != null) {
            this.s = collection0;
            return;
        }
        K.H0(40);
        throw null;
    }

    @Override  // N1.U
    public boolean Q() {
        return this.w;
    }

    @Override  // Q1.p
    public final N1.k R0() {
        return this.a();
    }

    public final K S0(e e0, int v, n n0) {
        J j0 = new J(this);
        if(e0 != null) {
            j0.a = e0;
            j0.d = null;
            if(v != 0) {
                j0.b = v;
                if(n0 != null) {
                    j0.c = n0;
                    j0.e = 2;
                    j0.g = false;
                    K k0 = j0.b();
                    if(k0 != null) {
                        return k0;
                    }
                    K.H0(42);
                    throw null;
                }
                J.a(8);
                throw null;
            }
            J.a(6);
            throw null;
        }
        J.a(0);
        throw null;
    }

    public static K T0(e e0, int v, n n0, boolean z, f f0, int v1, N n1) {
        g g0 = h.a;
        if(e0 != null) {
            if(v != 0) {
                if(n0 != null) {
                    if(f0 != null) {
                        if(v1 != 0) {
                            if(n1 != null) {
                                return new K(e0, null, g0, v, n0, z, f0, v1, n1, false, false, false, false, false);
                            }
                            K.H0(13);
                            throw null;
                        }
                        K.H0(12);
                        throw null;
                    }
                    K.H0(11);
                    throw null;
                }
                K.H0(10);
                throw null;
            }
            K.H0(9);
            throw null;
        }
        K.H0(7);
        throw null;
    }

    public K U0(j j0, int v, n n0, L l0, int v1, f f0) {
        O o0 = N.c;
        if(j0 != null) {
            if(v != 0) {
                if(n0 != null) {
                    if(v1 != 0) {
                        if(f0 != null) {
                            O1.i i0 = this.s();
                            boolean z = this.Q();
                            boolean z1 = this.E();
                            return new K(j0, l0, i0, v, n0, this.n, f0, v1, o0, this.v, z, this.x, z1, this.z);
                        }
                        K.H0(36);
                        throw null;
                    }
                    K.H0(35);
                    throw null;
                }
                K.H0(34);
                throw null;
            }
            K.H0(33);
            throw null;
        }
        K.H0(0x20);
        throw null;
    }

    public static N1.t V0(W w0, N1.K k0) {
        if(k0 != null) {
            N1.t t0 = ((I)k0).t;
            return t0 == null ? null : t0.f(w0);
        }
        K.H0(0x1F);
        throw null;
    }

    @Override  // N1.c
    public final c W(e e0, int v, n n0) {
        return this.S0(e0, v, n0);
    }

    public final void W0(Q1.L l0, M m0, t t0, t t1) {
        this.E = l0;
        this.F = m0;
        this.G = t0;
        this.H = t1;
    }

    public final void X0(i i0, a a0) {
        if(a0 == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter \'compileTimeInitializerFactory\' of kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl.setCompileTimeInitializer must not be null");
        }
        this.p = (k)a0;
        if(i0 == null) {
            i0 = (i)a0.d();
        }
        this.o = i0;
    }

    @Override  // N1.U
    public final boolean Y() {
        return this.n;
    }

    public void Y0(x x0) {
    }

    @Override  // N1.b
    public Object Z(N1.a a0) {
        return null;
    }

    public final void Z0(x x0, List list0, w w0, w w1, List list1) {
        if(x0 != null) {
            if(list0 != null) {
                if(list1 != null) {
                    this.m = x0;
                    this.D = new ArrayList(list0);
                    this.C = w1;
                    this.B = w0;
                    this.A = list1;
                    return;
                }
                K.H0(19);
                throw null;
            }
            K.H0(18);
            throw null;
        }
        K.H0(17);
        throw null;
    }

    @Override  // N1.L
    public final L a() {
        L l0 = this.t;
        L l1 = l0 == this ? this : l0.a();
        if(l1 != null) {
            return l1;
        }
        K.H0(38);
        throw null;
    }

    @Override  // N1.b
    public final b a() {
        return this.a();
    }

    @Override  // N1.c
    public final c a() {
        return this.a();
    }

    @Override  // Q1.p, N1.j
    public final j a() {
        return this.a();
    }

    @Override  // N1.L
    public final Q1.L b() {
        return this.E;
    }

    @Override  // N1.x, N1.m
    public final n c() {
        n n0 = this.r;
        if(n0 != null) {
            return n0;
        }
        K.H0(25);
        throw null;
    }

    @Override  // N1.L
    public final M e() {
        return this.F;
    }

    @Override  // N1.L
    public final L f(W w0) {
        if(w0 != null) {
            if(w0.a.e()) {
                return this;
            }
            J j0 = new J(this);
            T t0 = w0.f();
            if(t0 != null) {
                j0.f = t0;
                j0.d = this.a();
                return j0.b();
            }
            J.a(15);
            throw null;
        }
        K.H0(27);
        throw null;
    }

    @Override  // N1.P
    public final N1.k f(W w0) {
        return this.f(w0);
    }

    @Override  // Q1.V, N1.b
    public final w g0() {
        return this.C;
    }

    @Override  // N1.x
    public final int j() {
        int v = this.q;
        if(v != 0) {
            return v;
        }
        K.H0(24);
        throw null;
    }

    @Override  // N1.U
    public final q2.g j0() {
        return this.o == null ? null : ((q2.g)this.o.d());
    }

    @Override  // N1.L
    public final t l0() {
        return this.H;
    }

    @Override  // N1.x
    public final boolean m0() {
        return false;
    }

    @Override  // N1.c
    public final int n0() {
        int v = this.u;
        if(v != 0) {
            return v;
        }
        K.H0(39);
        throw null;
    }

    @Override  // Q1.V, N1.b
    public final x o() {
        x x0 = this.d();
        if(x0 != null) {
            return x0;
        }
        K.H0(23);
        throw null;
    }

    @Override  // N1.c, N1.b
    public final Collection p() {
        Collection collection0 = this.s;
        if(collection0 == null) {
            collection0 = Collections.EMPTY_LIST;
        }
        if(collection0 != null) {
            return collection0;
        }
        K.H0(41);
        throw null;
    }

    @Override  // Q1.V, N1.b
    public final List t() {
        List list0 = this.D;
        if(list0 == null) {
            throw new IllegalStateException("typeParameters == null for " + o.Q0(this));
        }
        return list0;
    }

    @Override  // N1.L
    public final t t0() {
        return this.G;
    }

    @Override  // N1.L
    public final ArrayList v() {
        ArrayList arrayList0 = new ArrayList(2);
        Q1.L l0 = this.E;
        if(l0 != null) {
            arrayList0.add(l0);
        }
        M m0 = this.F;
        if(m0 != null) {
            arrayList0.add(m0);
        }
        return arrayList0;
    }

    @Override  // N1.b
    public final List w0() {
        List list0 = this.A;
        if(list0 != null) {
            return list0;
        }
        K.H0(22);
        throw null;
    }

    @Override  // N1.j
    public final Object x0(l l0, Object object0) {
        return l0.p(this, object0);
    }

    @Override  // N1.x
    public final boolean z() {
        return this.x;
    }
}

