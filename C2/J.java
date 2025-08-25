package C2;

import B2.n;
import N1.O;
import N1.e;
import Q1.A;
import j..util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class j extends b {
    public final A c;
    public final List d;
    public final Collection e;

    public j(A a0, List list0, Collection collection0, n n0) {
        if(list0 != null) {
            if(collection0 != null) {
                if(n0 != null) {
                    super(n0);
                    this.c = a0;
                    this.d = DesugarCollections.unmodifiableList(new ArrayList(list0));
                    this.e = DesugarCollections.unmodifiableCollection(collection0);
                    return;
                }
                j.m(3);
                throw null;
            }
            j.m(2);
            throw null;
        }
        j.m(1);
        throw null;
    }

    @Override  // C2.g
    public final Collection b() {
        Collection collection0 = this.e;
        if(collection0 != null) {
            return collection0;
        }
        j.m(6);
        throw null;
    }

    @Override  // C2.g
    public final O d() {
        return () -> switch(this.i) {
            case 2: {
                throw new IllegalStateException("This method should not be called");
            }
            case 3: {
                throw new IllegalStateException("This method should not be called");
            }
            default: {
                throw new IllegalStateException("This method should not be called");
            }
        };
    }

    @Override  // C2.L
    public final boolean h() {
        return true;
    }

    @Override  // C2.L
    public final List k() {
        List list0 = this.d;
        if(list0 != null) {
            return list0;
        }
        j.m(4);
        throw null;
    }

    @Override  // C2.b
    public static void m(int v) {
        Object[] arr_object = new Object[(v == 4 || v == 5 || v == 6 || v == 7 ? 2 : 3)];
        switch(v) {
            case 1: {
                arr_object[0] = "parameters";
                break;
            }
            case 2: {
                arr_object[0] = "supertypes";
                break;
            }
            case 3: {
                arr_object[0] = "storageManager";
                break;
            }
            case 4: 
            case 5: 
            case 6: 
            case 7: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            }
            default: {
                arr_object[0] = "classDescriptor";
            }
        }
        switch(v) {
            case 4: {
                arr_object[1] = "getParameters";
                break;
            }
            case 5: {
                arr_object[1] = "getDeclarationDescriptor";
                break;
            }
            case 6: {
                arr_object[1] = "computeSupertypes";
                break;
            }
            case 7: {
                arr_object[1] = "getSupertypeLoopChecker";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
            }
        }
        if(v != 4 && v != 5 && v != 6 && v != 7) {
            arr_object[2] = "<init>";
        }
        String s = String.format((v == 4 || v == 5 || v == 6 || v == 7 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 4 || v == 5 || v == 6 || v == 7 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    @Override  // C2.b
    public final e n() {
        e e0 = this.c;
        if(e0 != null) {
            return e0;
        }
        j.m(5);
        throw null;
    }

    @Override
    public final String toString() {
        String s = o2.e.g(this.c).a;
        if(s != null) {
            return s;
        }
        l2.e.a(4);
        throw null;
    }
}

