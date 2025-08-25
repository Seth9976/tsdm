package y0;

import C0.a;
import v0.e;
import v0.s;
import v0.t;

public class i implements t {
    @Override  // v0.t
    public final s create(e e0, a a0) {
        Class class0 = a0.a;
        if(Enum.class.isAssignableFrom(class0) && class0 != Enum.class) {
            if(!class0.isEnum()) {
                class0 = class0.getSuperclass();
            }
            return new j(class0);
        }
        return null;
    }
}

