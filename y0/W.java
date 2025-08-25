package y0;

import D0.a;
import D0.b;
import java.util.Map;
import v0.i;
import v0.s;

public abstract class w extends s {
    public final y a;

    public w(y y0) {
        this.a = y0;
    }

    @Override  // v0.s
    public final Object b(a a0) {
        if(a0.y() == 9) {
            a0.u();
            return null;
        }
        Object object0 = this.d();
        Map map0 = this.a.a;
        try {
            a0.b();
            while(true) {
                if(!a0.l()) {
                    goto label_18;
                }
                v v0 = (v)map0.get(a0.s());
                if(v0 == null) {
                    a0.E();
                }
                else {
                    this.f(object0, a0, v0);
                }
            }
        }
        catch(IllegalStateException illegalStateException0) {
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.12.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException0);
        }
        throw new i(illegalStateException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V
    label_18:
        a0.g();
        return this.e(object0);
    }

    @Override  // v0.s
    public final void c(b b0, Object object0) {
        if(object0 == null) {
            b0.j();
            return;
        }
        b0.c();
        try {
            for(Object object1: this.a.b) {
                ((v)object1).a(b0, object0);
            }
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.12.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException0);
        }
        b0.g();
    }

    public abstract Object d();

    public abstract Object e(Object arg1);

    public abstract void f(Object arg1, a arg2, v arg3);
}

