package Q1;

import C2.T;
import C2.x;
import N1.e;
import N1.j;
import N1.n;
import N1.s;
import N1.t;
import O1.i;
import java.util.LinkedHashMap;
import java.util.List;
import l2.f;

public final class u implements s {
    public i A;
    public boolean B;
    public final LinkedHashMap C;
    public Boolean D;
    public boolean E;
    public final v F;
    public T i;
    public j j;
    public int k;
    public n l;
    public t m;
    public int n;
    public List o;
    public final List p;
    public w q;
    public w r;
    public x s;
    public f t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public n1.u z;

    public u(v v0, T t0, j j0, int v1, n n0, int v2, List list0, List list1, w w0, x x0) {
        if(t0 != null) {
            if(j0 != null) {
                if(v1 != 0) {
                    if(n0 != null) {
                        if(v2 != 0) {
                            if(list0 != null) {
                                if(list1 != null) {
                                    if(x0 != null) {
                                        super();
                                        this.F = v0;
                                        this.m = null;
                                        this.r = v0.r;
                                        this.u = true;
                                        this.v = false;
                                        this.w = false;
                                        this.x = false;
                                        this.y = v0.A;
                                        this.z = null;
                                        this.A = null;
                                        this.B = v0.B;
                                        this.C = new LinkedHashMap();
                                        this.D = null;
                                        this.E = false;
                                        this.i = t0;
                                        this.j = j0;
                                        this.k = v1;
                                        this.l = n0;
                                        this.n = v2;
                                        this.o = list0;
                                        this.p = list1;
                                        this.q = w0;
                                        this.s = x0;
                                        this.t = null;
                                        return;
                                    }
                                    u.b(7);
                                    throw null;
                                }
                                u.b(6);
                                throw null;
                            }
                            u.b(5);
                            throw null;
                        }
                        u.b(4);
                        throw null;
                    }
                    u.b(3);
                    throw null;
                }
                u.b(2);
                throw null;
            }
            u.b(1);
            throw null;
        }
        u.b(0);
        throw null;
    }

    @Override  // N1.s
    public final s E(int v) {
        if(v != 0) {
            this.k = v;
            return this;
        }
        u.b(10);
        throw null;
    }

    @Override  // N1.s
    public final s I(x x0) {
        if(x0 != null) {
            this.s = x0;
            return this;
        }
        u.b(23);
        throw null;
    }

    @Override  // N1.s
    public final s J() {
        this.C.put(Y1.f.O, Boolean.TRUE);
        return this;
    }

    @Override  // N1.s
    public final s L() {
        this.B = true;
        return this;
    }

    @Override  // N1.s
    public final s M() {
        this.z = n1.u.i;
        return this;
    }

    @Override  // N1.s
    public final s R(e e0) {
        if(e0 != null) {
            this.j = e0;
            return this;
        }
        u.b(8);
        throw null;
    }

    @Override  // N1.s
    public final s S() {
        this.y = true;
        return this;
    }

    @Override  // N1.s
    public final s T() {
        this.v = true;
        return this;
    }

    @Override  // N1.s
    public final s a(i i0) {
        if(i0 != null) {
            this.A = i0;
            return this;
        }
        u.b(35);
        throw null;
    }

    public static void b(int v) {
        IllegalArgumentException illegalArgumentException0;
        int v1;
        String s;
        switch(v) {
            case 9: 
            case 11: 
            case 13: 
            case 15: 
            case 16: 
            case 18: 
            case 20: 
            case 22: 
            case 24: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 30: 
            case 0x1F: 
            case 0x20: 
            case 33: 
            case 34: 
            case 36: 
            case 38: 
            case 40: 
            case 41: 
            case 42: {
                s = "@NotNull method %s.%s must not return null";
                break;
            }
            default: {
                s = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
            }
        }
        switch(v) {
            case 9: 
            case 11: 
            case 13: 
            case 15: 
            case 16: 
            case 18: 
            case 20: 
            case 22: 
            case 24: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 30: 
            case 0x1F: 
            case 0x20: 
            case 33: 
            case 34: 
            case 36: 
            case 38: 
            case 40: 
            case 41: 
            case 42: {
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
                arr_object[0] = "newOwner";
                break;
            }
            case 2: {
                arr_object[0] = "newModality";
                break;
            }
            case 3: {
                arr_object[0] = "newVisibility";
                break;
            }
            case 5: {
                arr_object[0] = "newValueParameterDescriptors";
                break;
            }
            case 6: {
                arr_object[0] = "newContextReceiverParameters";
                break;
            }
            case 7: {
                arr_object[0] = "newReturnType";
                break;
            }
            case 8: {
                arr_object[0] = "owner";
                break;
            }
            case 10: {
                arr_object[0] = "modality";
                break;
            }
            case 12: {
                arr_object[0] = "visibility";
                break;
            }
            case 4: 
            case 14: {
                arr_object[0] = "kind";
                break;
            }
            case 17: {
                arr_object[0] = "name";
                break;
            }
            case 19: 
            case 21: {
                arr_object[0] = "parameters";
                break;
            }
            case 23: {
                arr_object[0] = "type";
                break;
            }
            case 25: {
                arr_object[0] = "contextReceiverParameters";
                break;
            }
            case 35: {
                arr_object[0] = "additionalAnnotations";
                break;
            }
            case 39: {
                arr_object[0] = "userDataKey";
                break;
            }
            case 9: 
            case 11: 
            case 13: 
            case 15: 
            case 16: 
            case 18: 
            case 20: 
            case 22: 
            case 24: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 30: 
            case 0x1F: 
            case 0x20: 
            case 33: 
            case 34: 
            case 36: 
            case 38: 
            case 40: 
            case 41: 
            case 42: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            }
            default: {
                arr_object[0] = "substitution";
            }
        }
        switch(v) {
            case 9: {
                arr_object[1] = "setOwner";
                break;
            }
            case 11: {
                arr_object[1] = "setModality";
                break;
            }
            case 13: {
                arr_object[1] = "setVisibility";
                break;
            }
            case 15: {
                arr_object[1] = "setKind";
                break;
            }
            case 16: {
                arr_object[1] = "setCopyOverrides";
                break;
            }
            case 18: {
                arr_object[1] = "setName";
                break;
            }
            case 20: {
                arr_object[1] = "setValueParameters";
                break;
            }
            case 22: {
                arr_object[1] = "setTypeParameters";
                break;
            }
            case 24: {
                arr_object[1] = "setReturnType";
                break;
            }
            case 26: {
                arr_object[1] = "setContextReceiverParameters";
                break;
            }
            case 27: {
                arr_object[1] = "setExtensionReceiverParameter";
                break;
            }
            case 28: {
                arr_object[1] = "setDispatchReceiverParameter";
                break;
            }
            case 29: {
                arr_object[1] = "setOriginal";
                break;
            }
            case 30: {
                arr_object[1] = "setSignatureChange";
                break;
            }
            case 0x1F: {
                arr_object[1] = "setPreserveSourceElement";
                break;
            }
            case 0x20: {
                arr_object[1] = "setDropOriginalInContainingParts";
                break;
            }
            case 33: {
                arr_object[1] = "setHiddenToOvercomeSignatureClash";
                break;
            }
            case 34: {
                arr_object[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                break;
            }
            case 36: {
                arr_object[1] = "setAdditionalAnnotations";
                break;
            }
            case 38: {
                arr_object[1] = "setSubstitution";
                break;
            }
            case 40: {
                arr_object[1] = "putUserData";
                break;
            }
            case 41: {
                arr_object[1] = "getSubstitution";
                break;
            }
            case 42: {
                arr_object[1] = "setJustForTypeSubstitution";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
            }
        }
        switch(v) {
            case 8: {
                arr_object[2] = "setOwner";
                break;
            }
            case 10: {
                arr_object[2] = "setModality";
                break;
            }
            case 12: {
                arr_object[2] = "setVisibility";
                break;
            }
            case 14: {
                arr_object[2] = "setKind";
                break;
            }
            case 17: {
                arr_object[2] = "setName";
                break;
            }
            case 19: {
                arr_object[2] = "setValueParameters";
                break;
            }
            case 21: {
                arr_object[2] = "setTypeParameters";
                break;
            }
            case 23: {
                arr_object[2] = "setReturnType";
                break;
            }
            case 25: {
                arr_object[2] = "setContextReceiverParameters";
                break;
            }
            case 35: {
                arr_object[2] = "setAdditionalAnnotations";
                break;
            }
            case 37: {
                arr_object[2] = "setSubstitution";
                break;
            }
            case 39: {
                arr_object[2] = "putUserData";
                break;
            }
            case 9: 
            case 11: 
            case 13: 
            case 15: 
            case 16: 
            case 18: 
            case 20: 
            case 22: 
            case 24: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 30: 
            case 0x1F: 
            case 0x20: 
            case 33: 
            case 34: 
            case 36: 
            case 38: 
            case 40: 
            case 41: 
            case 42: {
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s1 = String.format(s, arr_object);
        switch(v) {
            case 9: 
            case 11: 
            case 13: 
            case 15: 
            case 16: 
            case 18: 
            case 20: 
            case 22: 
            case 24: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 30: 
            case 0x1F: 
            case 0x20: 
            case 33: 
            case 34: 
            case 36: 
            case 38: 
            case 40: 
            case 41: 
            case 42: {
                illegalArgumentException0 = new IllegalStateException(s1);
                break;
            }
            default: {
                illegalArgumentException0 = new IllegalArgumentException(s1);
            }
        }
        throw illegalArgumentException0;
    }

    @Override  // N1.s
    public final t build() {
        return this.F.V0(this);
    }

    @Override  // N1.s
    public final s e(int v) {
        if(v != 0) {
            this.n = v;
            return this;
        }
        u.b(14);
        throw null;
    }

    @Override  // N1.s
    public final s f(w w0) {
        this.r = w0;
        return this;
    }

    @Override  // N1.s
    public final s g() {
        this.u = false;
        return this;
    }

    @Override  // N1.s
    public final s j(n n0) {
        if(n0 != null) {
            this.l = n0;
            return this;
        }
        u.b(12);
        throw null;
    }

    @Override  // N1.s
    public final s n() {
        this.w = true;
        return this;
    }

    @Override  // N1.s
    public final s q(f f0) {
        if(f0 != null) {
            this.t = f0;
            return this;
        }
        u.b(17);
        throw null;
    }

    @Override  // N1.s
    public final s u(List list0) {
        this.o = list0;
        return this;
    }
}

