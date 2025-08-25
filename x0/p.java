package x0;

import e2.c;
import java.lang.reflect.Method;

public final class p extends t {
    public final Method b;
    public final Object c;

    public p(Method method0, Object object0) {
        this.b = method0;
        this.c = object0;
    }

    @Override  // x0.t
    public final Object a(Class class0) {
        String s = c.A0(class0);
        if(s != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + s);
        }
        return this.b.invoke(this.c, class0);
    }
}

