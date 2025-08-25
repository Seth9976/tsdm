package y0;

import D0.a;
import D0.b;
import com.dexterous.flutterlocalnotifications.h;
import java.lang.reflect.Type;
import java.util.Collection;
import v0.e;
import v0.i;
import v0.s;
import x0.o;

public final class c extends s {
    public final int a;
    public final Object b;
    public final Object c;

    public c(e e0, Type type0, s s0, o o0) {
        this.a = 0;
        super();
        this.b = new h(e0, s0, type0);
        this.c = o0;
    }

    public c(Y y0, Class class0) {
        this.a = 1;
        super();
        this.c = y0;
        this.b = class0;
    }

    @Override  // v0.s
    public final Object b(a a0) {
        if(this.a != 0) {
            Object object0 = ((Y)this.c).k.b(a0);
            if(object0 != null) {
                Class class0 = (Class)this.b;
                if(!class0.isInstance(object0)) {
                    throw new i("Expected a " + class0.getName() + " but was " + object0.getClass().getName() + "; at path " + a0.k());  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
            return object0;
        }
        if(a0.y() == 9) {
            a0.u();
            return null;
        }
        Collection collection0 = (Collection)((o)this.c).b();
        a0.a();
        while(a0.l()) {
            collection0.add(((s)((h)this.b).c).b(a0));
        }
        a0.f();
        return collection0;
    }

    @Override  // v0.s
    public final void c(b b0, Object object0) {
        if(this.a != 0) {
            ((Y)this.c).k.c(b0, object0);
            return;
        }
        if(((Collection)object0) == null) {
            b0.j();
            return;
        }
        b0.b();
        for(Object object1: ((Collection)object0)) {
            ((h)this.b).c(b0, object1);
        }
        b0.f();
    }
}

