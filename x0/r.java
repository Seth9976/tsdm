package x0;

import e2.c;
import java.lang.reflect.Method;

public final class r extends t {
    public final Method b;

    public r(Method method0) {
        this.b = method0;
    }

    @Override  // x0.t
    public final Object a(Class class0) {
        String s = c.A0(class0);
        if(s != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + s);
        }
        return this.b.invoke(null, class0, Object.class);
    }
}

