package T1;

import c2.d;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import l2.c;
import n1.u;
import z1.i;

public final class q extends B implements d {
    public final Type a;
    public final s b;

    public q(Type type0) {
        i.e(type0, "reflectType");
        o o0;
        super();
        this.a = type0;
        if(type0 instanceof Class) {
            o0 = new o(((Class)type0));
        }
        else if(type0 instanceof TypeVariable) {
            o0 = new C(((TypeVariable)type0));
        }
        else if(type0 instanceof ParameterizedType) {
            Type type1 = ((ParameterizedType)type0).getRawType();
            i.c(type1, "null cannot be cast to non-null type java.lang.Class<*>");
            o0 = new o(((Class)type1));
        }
        else {
            throw new IllegalStateException("Not a classifier type (" + type0.getClass() + "): " + type0);
        }
        this.b = o0;
    }

    @Override  // T1.B, c2.b
    public final e a(c c0) {
        i.e(c0, "fqName");
        return null;
    }

    @Override  // T1.B
    public final Type b() {
        return this.a;
    }

    public final ArrayList c() {
        z z1;
        T1.i i0;
        List list0 = T1.d.c(this.a);
        ArrayList arrayList0 = new ArrayList(n1.o.u(list0));
        for(Object object0: list0) {
            Type type0 = (Type)object0;
            i.e(type0, "type");
            boolean z = type0 instanceof Class;
            if(!z || !((Class)type0).isPrimitive()) {
                if(type0 instanceof GenericArrayType || z && ((Class)type0).isArray()) {
                    i0 = new T1.i(type0);
                }
                else if(type0 instanceof WildcardType) {
                    i0 = new E(((WildcardType)type0));
                }
                else {
                    i0 = new q(type0);
                }
                z1 = i0;
            }
            else {
                z1 = new z(((Class)type0));
            }
            arrayList0.add(z1);
        }
        return arrayList0;
    }

    public final boolean d() {
        Type type0 = this.a;
        if(type0 instanceof Class) {
            TypeVariable[] arr_typeVariable = ((Class)type0).getTypeParameters();
            i.d(arr_typeVariable, "getTypeParameters()");
            return arr_typeVariable.length != 0;
        }
        return false;
    }

    @Override  // c2.b
    public final Collection s() {
        return u.i;
    }
}

