package f0;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import k0.b;
import m1.m;
import z1.i;

public final class c implements InvocationHandler {
    public final E1.c a;
    public final b b;

    public c(E1.c c0, b b0) {
        i.e(c0, "clazz");
        super();
        this.a = c0;
        this.b = b0;
    }

    @Override
    public final Object invoke(Object object0, Method method0, Object[] arr_object) {
        i.e(object0, "obj");
        i.e(method0, "method");
        boolean z = i.a(method0.getName(), "accept");
        b b0 = this.b;
        boolean z1 = false;
        if(z && arr_object != null && arr_object.length == 1) {
            Object object1 = arr_object[0];
            E1.c c0 = this.a;
            i.e(c0, "<this>");
            if(!c0.d(object1)) {
                throw new ClassCastException("Value cannot be cast to " + c0.a());
            }
            i.c(object1, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
            b0.l(object1);
            return m.a;
        }
        if(i.a(method0.getName(), "equals") && method0.getReturnType().equals(Boolean.TYPE) && arr_object != null && arr_object.length == 1) {
            if(object0 == arr_object[0]) {
                z1 = true;
            }
            return Boolean.valueOf(z1);
        }
        if(i.a(method0.getName(), "hashCode") && method0.getReturnType().equals(Integer.TYPE) && arr_object == null) {
            return b0.hashCode();
        }
        if(!i.a(method0.getName(), "toString") || !method0.getReturnType().equals(String.class) || arr_object != null) {
            throw new UnsupportedOperationException("Unexpected method call object:" + object0 + ", method: " + method0 + ", args: " + arr_object);
        }
        return b0.toString();
    }
}

