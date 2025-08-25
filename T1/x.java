package T1;

import c2.e;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import z1.i;

public final class x extends w implements e {
    public final Method a;

    public x(Method method0) {
        i.e(method0, "member");
        super();
        this.a = method0;
    }

    @Override  // T1.w
    public final Member b() {
        return this.a;
    }

    public final B f() {
        Type type0 = this.a.getGenericReturnType();
        i.d(type0, "member.genericReturnType");
        if(type0 instanceof Class && ((Class)type0).isPrimitive()) {
            return new z(((Class)type0));
        }
        if(!(type0 instanceof GenericArrayType) && (!(type0 instanceof Class) || !((Class)type0).isArray())) {
            return type0 instanceof WildcardType ? new E(((WildcardType)type0)) : new q(type0);
        }
        return new T1.i(type0);
    }

    public final List g() {
        Type[] arr_type = this.a.getGenericParameterTypes();
        i.d(arr_type, "member.genericParameterTypes");
        Annotation[][] arr2_annotation = this.a.getParameterAnnotations();
        i.d(arr2_annotation, "member.parameterAnnotations");
        return this.d(arr_type, arr2_annotation, this.a.isVarArgs());
    }

    @Override  // c2.e
    public final ArrayList t() {
        TypeVariable[] arr_typeVariable = this.a.getTypeParameters();
        i.d(arr_typeVariable, "member.typeParameters");
        ArrayList arrayList0 = new ArrayList(arr_typeVariable.length);
        for(int v = 0; v < arr_typeVariable.length; ++v) {
            arrayList0.add(new C(arr_typeVariable[v]));
        }
        return arrayList0;
    }
}

