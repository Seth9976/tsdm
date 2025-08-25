package I1;

import E1.C;
import java.lang.reflect.Field;
import z1.i;

public final class h extends k implements d {
    public final Object e;

    public h(Field field0, Object object0) {
        i.e(field0, "field");
        super(field0, false);
        this.e = object0;
    }

    @Override  // I1.k
    public final Object r(Object[] arr_object) {
        C.l(this, arr_object);
        return ((Field)this.a).get(this.e);
    }
}

