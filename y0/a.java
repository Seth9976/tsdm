package y0;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import v0.e;
import v0.s;
import v0.t;
import x0.d;

public class a implements t {
    @Override  // v0.t
    public final s create(e e0, C0.a a0) {
        Type type1;
        Type type0 = a0.b;
        if(!(type0 instanceof GenericArrayType) && (!(type0 instanceof Class) || !((Class)type0).isArray())) {
            return null;
        }
        if(type0 instanceof GenericArrayType) {
            type1 = ((GenericArrayType)type0).getGenericComponentType();
            return new b(e0, e0.c(new C0.a(type1)), d.h(type1));
        }
        type1 = ((Class)type0).getComponentType();
        return new b(e0, e0.c(new C0.a(type1)), d.h(type1));
    }
}

