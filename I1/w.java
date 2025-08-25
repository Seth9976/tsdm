package I1;

import E1.C;
import java.lang.reflect.Method;
import java.util.Arrays;
import n1.u;

public final class w extends y implements d {
    public final Object d;

    public w(Method method0, Object object0) {
        super(method0, u.i);
        this.d = object0;
    }

    @Override  // I1.e
    public final Object r(Object[] arr_object) {
        C.l(this, arr_object);
        Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length);
        return this.a.invoke(this.d, arr_object1);
    }
}

