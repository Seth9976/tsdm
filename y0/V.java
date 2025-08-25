package y0;

import A0.c;
import D0.b;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import v0.i;
import v0.s;

public final class v {
    public final String a;
    public final Field b;
    public final String c;
    public final Method d;
    public final s e;
    public final s f;
    public final boolean g;
    public final boolean h;

    public v(String s, Field field0, Method method0, s s1, s s2, boolean z, boolean z1) {
        this.d = method0;
        this.e = s1;
        this.f = s2;
        this.g = z;
        this.h = z1;
        this.a = s;
        this.b = field0;
        this.c = field0.getName();
    }

    public final void a(b b0, Object object0) {
        Object object1;
        Field field0 = this.b;
        Method method0 = this.d;
        if(method0 == null) {
            object1 = field0.get(object0);
        }
        else {
            try {
                object1 = method0.invoke(object0);
            }
            catch(InvocationTargetException invocationTargetException0) {
                throw new i(d2.b.e("Accessor ", c.d(method0, false), " threw exception"), invocationTargetException0.getCause());  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
            }
        }
        if(object1 == object0) {
            return;
        }
        b0.h(this.a);
        this.e.c(b0, object1);
    }
}

