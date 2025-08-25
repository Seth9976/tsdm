package I1;

import E1.C;
import java.lang.reflect.Method;
import z1.i;

public final class s extends o {
    public final int g;

    public s(int v, Method method0) {
        this.g = v;
        switch(v) {
            case 1: {
                i.e(method0, "method");
                super(method0, true, 4);
                return;
            }
            case 2: {
                i.e(method0, "method");
                super(method0, false, 6);
                return;
            }
            default: {
                i.e(method0, "method");
                super(method0, false, 6);
            }
        }
    }

    @Override  // I1.o
    public final Object r(Object[] arr_object) {
        switch(this.g) {
            case 0: {
                C.l(this, arr_object);
                Object object0 = arr_object[0];
                return arr_object.length > 1 ? this.c(object0, n1.i.E(arr_object, 1, arr_object.length)) : this.c(object0, new Object[0]);
            }
            case 1: {
                C.l(this, arr_object);
                this.b((arr_object.length == 0 ? null : arr_object[0]));
                return arr_object.length > 1 ? this.c(null, n1.i.E(arr_object, 1, arr_object.length)) : this.c(null, new Object[0]);
            }
            default: {
                C.l(this, arr_object);
                return this.c(null, arr_object);
            }
        }
    }
}

