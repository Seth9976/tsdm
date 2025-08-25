package T2;

import M2.l;
import M2.p;
import P2.a;
import P2.c;
import P2.d;
import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import z1.i;

public abstract class o {
    public static final c a;

    static {
        Iterator iterator0;
        Object object0 = null;
        try {
            System.getProperty("kotlinx.coroutines.fast.service.loader");
        }
        catch(SecurityException unused_ex) {
        }
        try {
            iterator0 = Arrays.asList(new a[]{new a()}).iterator();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        catch(Throwable throwable0) {
            throw new ServiceConfigurationError(throwable0.getMessage(), throwable0);
        }
        i.e(iterator0, "<this>");
        Iterator iterator1 = l.t0(new M2.a(new p(iterator0, 0))).iterator();
        if(iterator1.hasNext()) {
            object0 = iterator1.next();
            if(iterator1.hasNext()) {
                ((a)object0).getClass();
                while(true) {
                    Object object1 = iterator1.next();
                    ((a)object1).getClass();
                    if(!iterator1.hasNext()) {
                        break;
                    }
                }
            }
        }
        if(((a)object0) == null) {
            throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. \'kotlinx-coroutines-android\' and ensure it has the same version as \'kotlinx-coroutines-core\'");
        }
        Looper looper0 = Looper.getMainLooper();
        if(looper0 == null) {
            throw new IllegalStateException("The main looper is not available");
        }
        o.a = new c(d.a(looper0), false);
    }
}

