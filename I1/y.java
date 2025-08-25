package I1;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import z1.i;

public abstract class y implements e {
    public final Method a;
    public final List b;
    public final Class c;

    public y(Method method0, List list0) {
        this.a = method0;
        this.b = list0;
        Class class0 = method0.getReturnType();
        i.d(class0, "unboxMethod.returnType");
        this.c = class0;
    }

    @Override  // I1.e
    public final Type o() {
        return this.c;
    }

    @Override  // I1.e
    public final List p() {
        return this.b;
    }

    @Override  // I1.e
    public final Member q() {
        return null;
    }
}

