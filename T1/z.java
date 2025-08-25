package T1;

import c2.d;
import java.lang.reflect.Type;
import java.util.Collection;
import n1.u;

public final class z extends B implements d {
    public final Class a;

    public z(Class class0) {
        this.a = class0;
    }

    @Override  // T1.B
    public final Type b() {
        return this.a;
    }

    @Override  // c2.b
    public final Collection s() {
        return u.i;
    }
}

