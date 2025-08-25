package i0;

import android.content.Context;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;
import l0.i;
import l0.k;
import m1.j;
import z1.t;

public final class g {
    public static final g a;
    public static final j b;
    public static final a c;

    static {
        g.a = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        t.a.b(h.class).b();
        g.b = new j(f.j);
        g.c = a.a;
    }

    public static b a(Context context0) {
        i i0;
        z1.i.e(context0, "context");
        j0.a a0 = (j0.a)g.b.getValue();
        if(a0 == null) {
            if(k.c == null) {
                ReentrantLock reentrantLock0 = k.d;
                reentrantLock0.lock();
                if(k.c == null) {
                    try {
                        i0 = null;
                        f0.h h0 = l0.g.b();
                        if(h0 != null) {
                            z1.i.e(f0.h.n, "other");
                            Object object0 = h0.m.getValue();
                            z1.i.d(object0, "<get-bigInteger>(...)");
                            Object object1 = f0.h.n.m.getValue();
                            z1.i.d(object1, "<get-bigInteger>(...)");
                            if(((BigInteger)object0).compareTo(((BigInteger)object1)) >= 0) {
                                i i1 = new i(context0);
                                if(i1.e()) {
                                    i0 = i1;
                                }
                            }
                        }
                    }
                    catch(Throwable unused_ex) {
                    }
                    try {
                        k.c = new k(i0);
                    }
                    catch(Throwable throwable0) {
                        reentrantLock0.unlock();
                        throw throwable0;
                    }
                }
                reentrantLock0.unlock();
            }
            a0 = k.c;
            z1.i.b(a0);
        }
        b b0 = new b(a0);
        g.c.getClass();
        return b0;
    }
}

