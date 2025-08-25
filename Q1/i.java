package Q1;

import B2.q;
import C2.g;
import C2.x;
import E2.h;
import N1.O;
import N1.Q;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import o2.b;
import o2.c;
import s2.d;

public final class i extends g {
    public final O c;
    public final j d;

    public i(j j0, q q0, O o0) {
        if(q0 != null) {
            this.d = j0;
            super(q0);
            this.c = o0;
            return;
        }
        i.m(0);
        throw null;
    }

    @Override  // C2.g
    public final Collection b() {
        Collection collection0 = this.d.T0();
        if(collection0 != null) {
            return collection0;
        }
        i.m(1);
        throw null;
    }

    @Override  // C2.g
    public final x c() {
        return E2.i.c(h.o, new String[0]);
    }

    @Override  // C2.g
    public final O d() {
        O o0 = this.c;
        if(o0 != null) {
            return o0;
        }
        i.m(5);
        throw null;
    }

    @Override  // C2.g
    public final boolean f(N1.g g0) {
        if(g0 instanceof Q) {
            z1.i.e(this.d, "a");
            return c.a.d(this.d, ((Q)g0), true, b.j);
        }
        return false;
    }

    @Override  // C2.L
    public final K1.i g() {
        K1.i i0 = d.e(this.d);
        if(i0 != null) {
            return i0;
        }
        i.m(4);
        throw null;
    }

    @Override  // C2.L
    public final boolean h() {
        return true;
    }

    @Override  // C2.L
    public final N1.g i() {
        N1.g g0 = this.d;
        if(g0 != null) {
            return g0;
        }
        i.m(3);
        throw null;
    }

    @Override  // C2.L
    public final List k() {
        List list0 = Collections.EMPTY_LIST;
        if(list0 != null) {
            return list0;
        }
        i.m(2);
        throw null;
    }

    @Override  // C2.g
    public final List l(List list0) {
        List list1 = this.d.S0(list0);
        if(list1 != null) {
            return list1;
        }
        i.m(8);
        throw null;
    }

    public static void m(int v) {
        IllegalStateException illegalStateException0;
        int v1;
        String s;
        switch(v) {
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 8: {
                s = "@NotNull method %s.%s must not return null";
                break;
            }
            default: {
                s = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
            }
        }
        switch(v) {
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 8: {
                v1 = 2;
                break;
            }
            default: {
                v1 = 3;
            }
        }
        Object[] arr_object = new Object[v1];
        switch(v) {
            case 6: {
                arr_object[0] = "type";
                break;
            }
            case 7: {
                arr_object[0] = "supertypes";
                break;
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 8: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                break;
            }
            case 9: {
                arr_object[0] = "classifier";
                break;
            }
            default: {
                arr_object[0] = "storageManager";
            }
        }
        switch(v) {
            case 1: {
                arr_object[1] = "computeSupertypes";
                break;
            }
            case 2: {
                arr_object[1] = "getParameters";
                break;
            }
            case 3: {
                arr_object[1] = "getDeclarationDescriptor";
                break;
            }
            case 4: {
                arr_object[1] = "getBuiltIns";
                break;
            }
            case 5: {
                arr_object[1] = "getSupertypeLoopChecker";
                break;
            }
            case 8: {
                arr_object[1] = "processSupertypesWithoutCycles";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
            }
        }
        switch(v) {
            case 6: {
                arr_object[2] = "reportSupertypeLoopError";
                break;
            }
            case 7: {
                arr_object[2] = "processSupertypesWithoutCycles";
                break;
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 8: {
                break;
            }
            case 9: {
                arr_object[2] = "isSameClassifier";
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s1 = String.format(s, arr_object);
        switch(v) {
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 8: {
                illegalStateException0 = new IllegalStateException(s1);
                break;
            }
            default: {
                illegalStateException0 = new IllegalArgumentException(s1);
            }
        }
        throw illegalStateException0;
    }

    @Override
    public final String toString() {
        return this.d.getName().i;
    }
}

