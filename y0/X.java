package y0;

import A0.c;
import D0.a;
import d2.b;
import java.lang.reflect.Field;
import v0.i;
import x0.o;

public final class x extends w {
    public final o b;

    public x(o o0, y y0) {
        super(y0);
        this.b = o0;
    }

    @Override  // y0.w
    public final Object d() {
        return this.b.b();
    }

    @Override  // y0.w
    public final Object e(Object object0) {
        return object0;
    }

    @Override  // y0.w
    public final void f(Object object0, a a0, v v0) {
        Object object1 = v0.f.b(a0);
        if(object1 == null && v0.g) {
            return;
        }
        Field field0 = v0.b;
        if(v0.h) {
            throw new i(b.j("Cannot set value of \'static final\' ", c.d(field0, false)));  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        field0.set(object0, object1);
    }
}

