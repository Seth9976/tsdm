package Q1;

import C2.x;
import N1.K;
import N1.L;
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
import l2.h;
import s2.d;

public final class M extends I implements K {
    public U u;
    public final M v;

    public M(L l0, i i0, int v, n n0, boolean z, boolean z1, boolean z2, int v1, M m0, N n1) {
        if(i0 != null) {
            if(v != 0) {
                if(n0 != null) {
                    if(v1 != 0) {
                        if(n1 != null) {
                            super(v, n0, l0, i0, f.g(("<set-" + l0.getName() + ">")), z, z1, z2, v1, n1);
                            this.v = m0 == null ? this : m0;
                            return;
                        }
                        M.H0(5);
                        throw null;
                    }
                    M.H0(4);
                    throw null;
                }
                M.H0(3);
                throw null;
            }
            M.H0(2);
            throw null;
        }
        M.H0(1);
        throw null;
    }

    @Override  // Q1.I
    public static void H0(int v) {
        Object[] arr_object = new Object[(v == 10 || v == 11 || v == 12 || v == 13 ? 2 : 3)];
        switch(v) {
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
            case 6: {
                arr_object[0] = "parameter";
                break;
            }
            case 7: {
                arr_object[0] = "setterDescriptor";
                break;
            }
            case 8: {
                arr_object[0] = "type";
                break;
            }
            case 1: 
            case 9: {
                arr_object[0] = "annotations";
                break;
            }
            case 10: 
            case 11: 
            case 12: 
            case 13: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            }
            default: {
                arr_object[0] = "correspondingProperty";
            }
        }
        switch(v) {
            case 10: {
                arr_object[1] = "getOverriddenDescriptors";
                break;
            }
            case 11: {
                arr_object[1] = "getValueParameters";
                break;
            }
            case 12: {
                arr_object[1] = "getReturnType";
                break;
            }
            case 13: {
                arr_object[1] = "getOriginal";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
            }
        }
        switch(v) {
            case 6: {
                arr_object[2] = "initialize";
                break;
            }
            case 7: 
            case 8: 
            case 9: {
                arr_object[2] = "createSetterParameter";
                break;
            }
            case 10: 
            case 11: 
            case 12: 
            case 13: {
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s = String.format((v == 10 || v == 11 || v == 12 || v == 13 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalArgumentException illegalArgumentException0 = v == 10 || v == 11 || v == 12 || v == 13 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalArgumentException0;
    }

    @Override  // Q1.p
    public final k R0() {
        return this.V0();
    }

    public static U U0(M m0, x x0, i i0) {
        if(x0 != null) {
            if(i0 != null) {
                return new U(m0, null, 0, i0, h.g, x0, false, false, false, null, N.c);
            }
            M.H0(9);
            throw null;
        }
        M.H0(8);
        throw null;
    }

    public final M V0() {
        M m0 = this.v;
        if(m0 != null) {
            return m0;
        }
        M.H0(13);
        throw null;
    }

    @Override  // N1.b
    public final b a() {
        return this.V0();
    }

    @Override  // N1.c
    public final c a() {
        return this.V0();
    }

    @Override  // Q1.p, N1.j
    public final j a() {
        return this.V0();
    }

    @Override  // N1.t
    public final t a() {
        return this.V0();
    }

    @Override  // N1.b
    public final x o() {
        return d.e(this).w();
    }

    @Override  // N1.c
    public final Collection p() {
        return this.T0(false);
    }

    @Override  // N1.j
    public final Object x0(l l0, Object object0) {
        return l0.x(this, object0);
    }

    @Override  // N1.b
    public final List y0() {
        U u0 = this.u;
        if(u0 == null) {
            throw new IllegalStateException();
        }
        List list0 = Collections.singletonList(u0);
        if(list0 != null) {
            return list0;
        }
        M.H0(11);
        throw null;
    }
}

