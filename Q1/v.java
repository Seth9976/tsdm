package Q1;

import C2.x;
import N1.N;
import N1.U;
import N1.j;
import O1.i;
import java.util.Collections;
import java.util.List;
import l2.f;

public abstract class V extends p implements U {
    public x m;

    public V(j j0, i i0, f f0, x x0, N n0) {
        if(j0 != null) {
            if(i0 != null) {
                if(f0 != null) {
                    if(n0 != null) {
                        super(j0, i0, f0, n0);
                        this.m = x0;
                        return;
                    }
                    V.H0(3);
                    throw null;
                }
                V.H0(2);
                throw null;
            }
            V.H0(1);
            throw null;
        }
        V.H0(0);
        throw null;
    }

    @Override  // N1.b
    public w F() {
        return null;
    }

    @Override  // Q1.p
    public static void H0(int v) {
        IllegalArgumentException illegalArgumentException0;
        int v1;
        String s;
        switch(v) {
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: {
                s = "@NotNull method %s.%s must not return null";
                break;
            }
            default: {
                s = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
            }
        }
        switch(v) {
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: {
                v1 = 2;
                break;
            }
            default: {
                v1 = 3;
            }
        }
        Object[] arr_object = new Object[v1];
        switch(v) {
            case 1: {
                arr_object[0] = "annotations";
                break;
            }
            case 2: {
                arr_object[0] = "name";
                break;
            }
            case 3: {
                arr_object[0] = "source";
                break;
            }
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            }
            default: {
                arr_object[0] = "containingDeclaration";
            }
        }
        switch(v) {
            case 4: {
                arr_object[1] = "getType";
                break;
            }
            case 5: {
                arr_object[1] = "getOriginal";
                break;
            }
            case 6: {
                arr_object[1] = "getValueParameters";
                break;
            }
            case 7: {
                arr_object[1] = "getOverriddenDescriptors";
                break;
            }
            case 8: {
                arr_object[1] = "getTypeParameters";
                break;
            }
            case 9: {
                arr_object[1] = "getContextReceiverParameters";
                break;
            }
            case 10: {
                arr_object[1] = "getReturnType";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
            }
        }
        switch(v) {
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: {
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s1 = String.format(s, arr_object);
        switch(v) {
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: {
                illegalArgumentException0 = new IllegalStateException(s1);
                break;
            }
            default: {
                illegalArgumentException0 = new IllegalArgumentException(s1);
            }
        }
        throw illegalArgumentException0;
    }

    @Override  // N1.T, O1.b
    public final x d() {
        x x0 = this.m;
        if(x0 != null) {
            return x0;
        }
        V.H0(4);
        throw null;
    }

    @Override  // N1.b
    public w g0() {
        return null;
    }

    @Override  // N1.b
    public x o() {
        x x0 = this.d();
        if(x0 != null) {
            return x0;
        }
        V.H0(10);
        throw null;
    }

    @Override  // N1.b
    public boolean r0() {
        return false;
    }

    @Override  // N1.b
    public List t() {
        List list0 = Collections.EMPTY_LIST;
        if(list0 != null) {
            return list0;
        }
        V.H0(8);
        throw null;
    }

    @Override  // N1.b
    public final List y0() {
        List list0 = Collections.EMPTY_LIST;
        if(list0 != null) {
            return list0;
        }
        V.H0(6);
        throw null;
    }
}

