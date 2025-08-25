package Q1;

import B2.n;
import C2.B;
import C2.L;
import C2.j;
import N1.N;
import N1.S;
import N1.e;
import N1.o;
import O1.i;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import l2.f;
import v2.m;

public final class s extends l {
    public final j o;
    public final r p;
    public final B2.j q;
    public final i r;

    public s(n n0, e e0, B b0, f f0, B2.j j0, i i0, N n1) {
        if(n0 != null) {
            if(e0 != null) {
                if(b0 != null) {
                    if(f0 != null) {
                        if(j0 != null) {
                            super(n0, e0, f0, n1);
                            this.r = i0;
                            this.o = new j(this, Collections.EMPTY_LIST, Collections.singleton(b0), n0);
                            this.p = new r(this, n0);
                            this.q = j0;
                            return;
                        }
                        s.S(10);
                        throw null;
                    }
                    s.S(9);
                    throw null;
                }
                s.S(8);
                throw null;
            }
            s.S(7);
            throw null;
        }
        s.S(6);
        throw null;
    }

    @Override  // N1.h
    public final boolean A() {
        return false;
    }

    @Override  // N1.e
    public final Collection B0() {
        Collection collection0 = Collections.EMPTY_LIST;
        if(collection0 != null) {
            return collection0;
        }
        s.S(23);
        throw null;
    }

    @Override  // N1.e
    public final boolean E0() {
        return false;
    }

    @Override  // N1.g
    public final L H() {
        L l0 = this.o;
        if(l0 != null) {
            return l0;
        }
        s.S(17);
        throw null;
    }

    @Override  // Q1.A
    public final v2.n J(D2.f f0) {
        v2.n n0 = this.p;
        if(n0 != null) {
            return n0;
        }
        s.S(14);
        throw null;
    }

    @Override  // N1.e
    public final int L() {
        return 4;
    }

    @Override  // N1.e
    public final boolean N() {
        return false;
    }

    @Override  // Q1.l
    public static void S(int v) {
        IllegalArgumentException illegalArgumentException0;
        int v1;
        String s;
        switch(v) {
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: 
            case 20: 
            case 21: 
            case 22: 
            case 23: {
                s = "@NotNull method %s.%s must not return null";
                break;
            }
            default: {
                s = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
            }
        }
        switch(v) {
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: 
            case 20: 
            case 21: 
            case 22: 
            case 23: {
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
                arr_object[0] = "enumClass";
                break;
            }
            case 7: {
                arr_object[0] = "containingClass";
                break;
            }
            case 8: {
                arr_object[0] = "supertype";
                break;
            }
            case 2: 
            case 9: {
                arr_object[0] = "name";
                break;
            }
            case 3: 
            case 10: {
                arr_object[0] = "enumMemberNames";
                break;
            }
            case 4: 
            case 11: {
                arr_object[0] = "annotations";
                break;
            }
            case 5: 
            case 12: {
                arr_object[0] = "source";
                break;
            }
            case 13: {
                arr_object[0] = "kotlinTypeRefiner";
                break;
            }
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: 
            case 20: 
            case 21: 
            case 22: 
            case 23: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
            }
            default: {
                arr_object[0] = "storageManager";
            }
        }
        switch(v) {
            case 14: {
                arr_object[1] = "getUnsubstitutedMemberScope";
                break;
            }
            case 15: {
                arr_object[1] = "getStaticScope";
                break;
            }
            case 16: {
                arr_object[1] = "getConstructors";
                break;
            }
            case 17: {
                arr_object[1] = "getTypeConstructor";
                break;
            }
            case 18: {
                arr_object[1] = "getKind";
                break;
            }
            case 19: {
                arr_object[1] = "getModality";
                break;
            }
            case 20: {
                arr_object[1] = "getVisibility";
                break;
            }
            case 21: {
                arr_object[1] = "getAnnotations";
                break;
            }
            case 22: {
                arr_object[1] = "getDeclaredTypeParameters";
                break;
            }
            case 23: {
                arr_object[1] = "getSealedSubclasses";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
            }
        }
        switch(v) {
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 12: {
                arr_object[2] = "<init>";
                break;
            }
            case 13: {
                arr_object[2] = "getUnsubstitutedMemberScope";
                break;
            }
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: 
            case 20: 
            case 21: 
            case 22: 
            case 23: {
                break;
            }
            default: {
                arr_object[2] = "create";
            }
        }
        String s1 = String.format(s, arr_object);
        switch(v) {
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: 
            case 20: 
            case 21: 
            case 22: 
            case 23: {
                illegalArgumentException0 = new IllegalStateException(s1);
                break;
            }
            default: {
                illegalArgumentException0 = new IllegalArgumentException(s1);
            }
        }
        throw illegalArgumentException0;
    }

    @Override  // N1.e
    public final Collection T() {
        Collection collection0 = Collections.EMPTY_LIST;
        if(collection0 != null) {
            return collection0;
        }
        s.S(16);
        throw null;
    }

    @Override  // N1.e
    public final S V() {
        return null;
    }

    @Override  // N1.e
    public final k a0() {
        return null;
    }

    @Override  // N1.e
    public final v2.n b0() {
        return m.b;
    }

    @Override  // N1.e
    public final N1.n c() {
        N1.n n0 = o.e;
        if(n0 != null) {
            return n0;
        }
        s.S(20);
        throw null;
    }

    @Override  // N1.e
    public final int j() {
        return 1;
    }

    @Override  // N1.e
    public final boolean k() {
        return false;
    }

    @Override  // N1.e
    public final boolean k0() {
        return false;
    }

    @Override  // N1.x
    public final boolean m0() {
        return false;
    }

    @Override  // N1.e
    public final List r() {
        List list0 = Collections.EMPTY_LIST;
        if(list0 != null) {
            return list0;
        }
        s.S(22);
        throw null;
    }

    @Override  // O1.a
    public final i s() {
        i i0 = this.r;
        if(i0 != null) {
            return i0;
        }
        s.S(21);
        throw null;
    }

    @Override
    public final String toString() {
        return "enum entry " + this.getName();
    }

    @Override  // N1.e
    public final boolean u() {
        return false;
    }

    public static s v0(n n0, e e0, f f0, B2.j j0, i i0, N n1) {
        if(n0 != null) {
            if(e0 != null) {
                if(f0 != null) {
                    if(j0 != null) {
                        return new s(n0, e0, e0.q(), f0, j0, i0, n1);
                    }
                    s.S(3);
                    throw null;
                }
                s.S(2);
                throw null;
            }
            s.S(1);
            throw null;
        }
        s.S(0);
        throw null;
    }

    @Override  // N1.x
    public final boolean z() {
        return false;
    }
}

