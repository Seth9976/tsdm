package I1;

import E1.C;
import java.lang.reflect.Field;

public final class j extends k {
    public final int e;

    public j(Field field0, boolean z, int v) {
        this.e = v;
        super(field0, z);
    }

    @Override  // I1.t
    public void a(Object[] arr_object) {
        if(this.e != 1) {
            super.a(arr_object);
            return;
        }
        C.l(this, arr_object);
        this.b((arr_object.length == 0 ? null : arr_object[0]));
    }
}

