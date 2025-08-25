package I1;

import E1.C;
import java.util.Arrays;
import n1.i;

public final class x extends y {
    @Override  // I1.e
    public final Object r(Object[] arr_object) {
        C.l(this, arr_object);
        Object object0 = arr_object[0];
        Object[] arr_object1 = arr_object.length > 1 ? i.E(arr_object, 1, arr_object.length) : new Object[0];
        Object[] arr_object2 = Arrays.copyOf(arr_object1, arr_object1.length);
        return this.a.invoke(object0, arr_object2);
    }
}

