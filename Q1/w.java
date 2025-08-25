package Q1;

import C2.W;
import C2.x;
import N1.J;
import N1.N;
import N1.e;
import N1.j;
import N1.k;
import N1.l;
import N1.n;
import O1.b;
import O1.h;
import O1.i;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import l2.f;
import w2.c;
import w2.d;

public final class w extends o implements J {
    public final int k;
    public final j l;
    public final d m;

    public w(e e0) {
        this.k = 0;
        if(e0 != null) {
            super(h.a, l2.h.d);
            this.l = e0;
            this.m = new c(e0);
            return;
        }
        w.H0(0);
        throw null;
    }

    public w(j j0, b b0, i i0) {
        this.k = 1;
        if(j0 != null) {
            if(i0 != null) {
                this(j0, b0, i0, l2.h.d);
                return;
            }
            w.I0(2);
            throw null;
        }
        w.I0(0);
        throw null;
    }

    public w(j j0, b b0, i i0, f f0) {
        this.k = 1;
        if(j0 != null) {
            if(i0 != null) {
                if(f0 != null) {
                    super(i0, f0);
                    this.l = j0;
                    this.m = b0;
                    return;
                }
                w.I0(6);
                throw null;
            }
            w.I0(5);
            throw null;
        }
        w.I0(3);
        throw null;
    }

    @Override  // N1.b
    public final w F() {
        return null;
    }

    @Override  // Q1.o
    public static void H0(int v) {
        Object[] arr_object = new Object[(v == 1 || v == 2 ? 2 : 3)];
        switch(v) {
            case 1: 
            case 2: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
                break;
            }
            case 3: {
                arr_object[0] = "newOwner";
                break;
            }
            default: {
                arr_object[0] = "descriptor";
            }
        }
        switch(v) {
            case 1: {
                arr_object[1] = "getValue";
                break;
            }
            case 2: {
                arr_object[1] = "getContainingDeclaration";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
            }
        }
        switch(v) {
            case 1: 
            case 2: {
                break;
            }
            case 3: {
                arr_object[2] = "copy";
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s = String.format((v == 1 || v == 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 1 || v == 2 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    @Override  // O1.b
    public static void I0(int v) {
        Object[] arr_object = new Object[(v == 7 || v == 8 ? 2 : 3)];
        switch(v) {
            case 1: 
            case 4: {
                arr_object[0] = "value";
                break;
            }
            case 2: 
            case 5: {
                arr_object[0] = "annotations";
                break;
            }
            case 6: {
                arr_object[0] = "name";
                break;
            }
            case 7: 
            case 8: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            }
            case 9: {
                arr_object[0] = "newOwner";
                break;
            }
            case 10: {
                arr_object[0] = "outType";
                break;
            }
            default: {
                arr_object[0] = "containingDeclaration";
            }
        }
        switch(v) {
            case 7: {
                arr_object[1] = "getValue";
                break;
            }
            case 8: {
                arr_object[1] = "getContainingDeclaration";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
            }
        }
        switch(v) {
            case 7: 
            case 8: {
                break;
            }
            case 9: {
                arr_object[2] = "copy";
                break;
            }
            case 10: {
                arr_object[2] = "setOutType";
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s = String.format((v == 7 || v == 8 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 7 || v == 8 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public static void R0(int v) {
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
            case 10: 
            case 11: {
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
            case 10: 
            case 11: {
                v1 = 2;
                break;
            }
            default: {
                v1 = 3;
            }
        }
        Object[] arr_object = new Object[v1];
        switch(v) {
            case 2: {
                arr_object[0] = "name";
                break;
            }
            case 3: {
                arr_object[0] = "substitutor";
                break;
            }
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            }
            default: {
                arr_object[0] = "annotations";
            }
        }
        switch(v) {
            case 4: {
                arr_object[1] = "getContextReceiverParameters";
                break;
            }
            case 5: {
                arr_object[1] = "getTypeParameters";
                break;
            }
            case 6: {
                arr_object[1] = "getType";
                break;
            }
            case 7: {
                arr_object[1] = "getValueParameters";
                break;
            }
            case 8: {
                arr_object[1] = "getOverriddenDescriptors";
                break;
            }
            case 9: {
                arr_object[1] = "getVisibility";
                break;
            }
            case 10: {
                arr_object[1] = "getOriginal";
                break;
            }
            case 11: {
                arr_object[1] = "getSource";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
            }
        }
        switch(v) {
            case 3: {
                arr_object[2] = "substitute";
                break;
            }
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: {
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
            case 10: 
            case 11: {
                illegalArgumentException0 = new IllegalStateException(s1);
                break;
            }
            default: {
                illegalArgumentException0 = new IllegalArgumentException(s1);
            }
        }
        throw illegalArgumentException0;
    }

    public final d S0() {
        if(this.k != 0) {
            d d0 = (b)this.m;
            if(d0 != null) {
                return d0;
            }
            w.I0(7);
            throw null;
        }
        d d1 = (c)this.m;
        if(d1 != null) {
            return d1;
        }
        w.H0(1);
        throw null;
    }

    public final w T0(W w0) {
        if(w0 != null) {
            if(!w0.a.e()) {
                x x0 = this.l() instanceof e ? w0.i(3, this.d()) : w0.i(1, this.d());
                if(x0 == null) {
                    return null;
                }
                return x0 == this.d() ? this : new w(this.l(), new w2.e(x0), this.s());  // 初始化器: LO1/b;-><init>(LC2/x;)V
            }
            return this;
        }
        w.R0(3);
        throw null;
    }

    @Override  // N1.b
    public final N1.b a() {
        return this;
    }

    @Override  // Q1.o, N1.j
    public final j a() {
        return this;
    }

    @Override  // N1.m
    public final n c() {
        n n0 = N1.o.f;
        if(n0 != null) {
            return n0;
        }
        w.R0(9);
        throw null;
    }

    @Override  // O1.b, N1.T
    public final x d() {
        x x0 = this.S0().d();
        if(x0 != null) {
            return x0;
        }
        w.R0(6);
        throw null;
    }

    @Override  // N1.P
    public final k f(W w0) {
        return this.T0(w0);
    }

    @Override  // N1.b
    public final w g0() {
        return null;
    }

    @Override  // N1.j
    public final j l() {
        if(this.k != 0) {
            j j0 = this.l;
            if(j0 != null) {
                return j0;
            }
            w.I0(8);
            throw null;
        }
        j j1 = (e)this.l;
        if(j1 != null) {
            return j1;
        }
        w.H0(2);
        throw null;
    }

    @Override  // N1.k
    public final N n() {
        return N.c;
    }

    @Override  // N1.b
    public final x o() {
        return this.d();
    }

    @Override  // N1.b
    public final Collection p() {
        Collection collection0 = Collections.EMPTY_SET;
        if(collection0 != null) {
            return collection0;
        }
        w.R0(8);
        throw null;
    }

    @Override  // N1.b
    public final boolean r0() {
        return false;
    }

    @Override  // N1.b
    public final List t() {
        List list0 = Collections.EMPTY_LIST;
        if(list0 != null) {
            return list0;
        }
        w.R0(5);
        throw null;
    }

    @Override  // Q1.o
    public String toString() {
        return this.k == 0 ? "class " + ((e)this.l).getName() + "::this" : super.toString();
    }

    @Override  // N1.j
    public final Object x0(l l0, Object object0) {
        return l0.z(this, object0);
    }

    @Override  // N1.b
    public final List y0() {
        List list0 = Collections.EMPTY_LIST;
        if(list0 != null) {
            return list0;
        }
        w.R0(7);
        throw null;
    }
}

