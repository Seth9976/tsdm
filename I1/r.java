package I1;

import E1.C;
import Z.L;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import z1.i;

public final class r extends o implements d {
    public final Object g;

    public r(Method method0, Object object0) {
        i.e(method0, "method");
        Type[] arr_type = method0.getGenericParameterTypes();
        i.d(arr_type, "method.genericParameterTypes");
        Type[] arr_type1 = arr_type.length <= 1 ? new Type[0] : n1.i.E(arr_type, 1, arr_type.length);
        super(method0, false, arr_type1);
        this.g = object0;
    }

    @Override  // I1.o
    public final Object r(Object[] arr_object) {
        C.l(this, arr_object);
        L l0 = new L(2);
        l0.a(this.g);
        l0.b(arr_object);
        return this.c(null, l0.a.toArray(new Object[l0.a.size()]));
    }
}

