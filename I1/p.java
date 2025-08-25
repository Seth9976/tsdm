package I1;

import E1.C;
import java.lang.reflect.Method;
import z1.i;

public final class p extends o implements d {
    public final Object g;

    public p(Method method0, Object object0) {
        i.e(method0, "method");
        super(method0, false, 4);
        this.g = object0;
    }

    @Override  // I1.o
    public final Object r(Object[] arr_object) {
        C.l(this, arr_object);
        return this.c(this.g, arr_object);
    }
}

