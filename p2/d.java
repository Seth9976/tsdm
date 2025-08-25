package P2;

import android.os.Build.VERSION;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import b.a;
import z1.i;

public abstract class d {
    private static volatile Choreographer choreographer;

    static {
        try {
            new c(d.a(Looper.getMainLooper()), false);
        }
        catch(Throwable throwable0) {
            a.k(throwable0);
        }
    }

    public static final Handler a(Looper looper0) {
        Class class0 = Looper.class;
        Class class1 = Handler.class;
        if(Build.VERSION.SDK_INT >= 28) {
            Handler handler0 = Handler.createAsync(looper0);
            i.c(handler0, "null cannot be cast to non-null type android.os.Handler");
            return handler0;
        }
        try {
            return (Handler)class1.getDeclaredConstructor(class0, Handler.Callback.class, Boolean.TYPE).newInstance(looper0, null, Boolean.TRUE);
        }
        catch(NoSuchMethodException unused_ex) {
            return new Handler(looper0);
        }
    }
}

