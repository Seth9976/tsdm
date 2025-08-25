package I1;

import java.lang.reflect.Field;
import m1.m;
import z1.i;

public final class l extends o implements d {
    public final Object g;

    public l(Field field0, boolean z, Object object0) {
        i.e(field0, "field");
        super(field0, z, false);
        this.g = object0;
    }

    @Override  // I1.o
    public final Object r(Object[] arr_object) {
        this.a(arr_object);
        Object object0 = n1.i.F(arr_object);
        ((Field)this.a).set(this.g, object0);
        return m.a;
    }
}

