package Q1;

import C2.x;
import N1.K;
import N1.N;
import N1.b;
import N1.c;
import N1.j;
import N1.k;
import N1.l;
import N1.n;
import N1.t;
import O1.i;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import l2.f;

public final class L extends I implements K {
    public x u;
    public final L v;

    public L(N1.L l0, i i0, int v, n n0, boolean z, boolean z1, boolean z2, int v1, L l1, N n1) {
        if(i0 != null) {
            if(v != 0) {
                if(n0 != null) {
                    if(v1 != 0) {
                        if(n1 != null) {
                            super(v, n0, l0, i0, f.g(("<get-" + l0.getName() + ">")), z, z1, z2, v1, n1);
                            this.v = l1 == null ? this : l1;
                            return;
                        }
                        L.H0(5);
                        throw null;
                    }
                    L.H0(4);
                    throw null;
                }
                L.H0(3);
                throw null;
            }
            L.H0(2);
            throw null;
        }
        L.H0(1);
        throw null;
    }

    @Override  // Q1.I
    public static void H0(int v) {
        Object[] arr_object = new Object[(v == 6 || v == 7 || v == 8 ? 2 : 3)];
        switch(v) {
            case 1: {
                arr_object[0] = "annotations";
                break;
            }
            case 2: {
                arr_object[0] = "modality";
                break;
            }
            case 3: {
                arr_object[0] = "visibility";
                break;
            }
            case 4: {
                arr_object[0] = "kind";
                break;
            }
            case 5: {
                arr_object[0] = "source";
                break;
            }
            case 6: 
            case 7: 
            case 8: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            }
            default: {
                arr_object[0] = "correspondingProperty";
            }
        }
        switch(v) {
            case 6: {
                arr_object[1] = "getOverriddenDescriptors";
                break;
            }
            case 7: {
                arr_object[1] = "getValueParameters";
                break;
            }
            case 8: {
                arr_object[1] = "getOriginal";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
            }
        }
        if(v != 6 && v != 7 && v != 8) {
            arr_object[2] = "<init>";
        }
        String s = String.format((v == 6 || v == 7 || v == 8 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 6 || v == 7 || v == 8 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    @Override  // Q1.p
    public final k R0() {
        return this.U0();
    }

    public final L U0() {
        L l0 = this.v;
        if(l0 != null) {
            return l0;
        }
        L.H0(8);
        throw null;
    }

    public final void V0(x x0) {
        if(x0 == null) {
            x0 = this.S0().d();
        }
        this.u = x0;
    }

    @Override  // N1.b
    public final b a() {
        return this.U0();
    }

    @Override  // N1.c
    public final c a() {
        return this.U0();
    }

    @Override  // Q1.p, N1.j
    public final j a() {
        return this.U0();
    }

    @Override  // N1.t
    public final t a() {
        return this.U0();
    }

    @Override  // N1.b
    public final x o() {
        return this.u;
    }

    @Override  // N1.c
    public final Collection p() {
        return this.T0(true);
    }

    @Override  // N1.j
    public final Object x0(l l0, Object object0) {
        return l0.k(this, object0);
    }

    @Override  // N1.b
    public final List y0() {
        List list0 = Collections.EMPTY_LIST;
        if(list0 != null) {
            return list0;
        }
        L.H0(7);
        throw null;
    }
}

