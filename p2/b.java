package P2;

import O2.u;
import android.os.Build.VERSION;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import q1.a;
import q1.g;

public final class b extends a implements g {
    private volatile Object _preHandler;

    public b() {
        super(u.i);
        this._preHandler = this;
    }

    public final void f(Throwable throwable0) {
        Method method0;
        if(26 <= Build.VERSION.SDK_INT && Build.VERSION.SDK_INT < 28) {
            Object object0 = this._preHandler;
            Thread.UncaughtExceptionHandler thread$UncaughtExceptionHandler0 = null;
            if(object0 == this) {
                try {
                    method0 = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler");
                    if(!Modifier.isPublic(method0.getModifiers()) || !Modifier.isStatic(method0.getModifiers())) {
                    label_9:
                        method0 = null;
                    }
                }
                catch(Throwable unused_ex) {
                    goto label_9;
                }
                this._preHandler = method0;
            }
            else {
                method0 = (Method)object0;
            }
            Object object1 = method0 == null ? null : method0.invoke(null);
            if(object1 instanceof Thread.UncaughtExceptionHandler) {
                thread$UncaughtExceptionHandler0 = (Thread.UncaughtExceptionHandler)object1;
            }
            if(thread$UncaughtExceptionHandler0 != null) {
                thread$UncaughtExceptionHandler0.uncaughtException(Thread.currentThread(), throwable0);
            }
        }
    }
}

