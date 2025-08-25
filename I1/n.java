package I1;

import java.lang.reflect.Field;

public final class n extends o {
    public final int g;

    public n(Field field0, boolean z, boolean z1, int v) {
        this.g = v;
        super(field0, z, z1);
    }

    @Override  // I1.o
    public void a(Object[] arr_object) {
        if(this.g != 1) {
            super.a(arr_object);
            return;
        }
        super.a(arr_object);
        this.b((arr_object.length == 0 ? null : arr_object[0]));
    }
}

