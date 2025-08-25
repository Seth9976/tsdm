package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

public abstract class j0 {
    public static final Unsafe a;
    public static final Class b;
    public static final i0 c;
    public static final boolean d;
    public static final boolean e;
    public static final long f;
    public static final boolean g;

    static {
        Unsafe unsafe0 = j0.i();
        j0.a = unsafe0;
        j0.b = c.a;
        j0.h(Long.TYPE);
        j0.h(Integer.TYPE);
        i0 i00 = null;
        if(unsafe0 != null) {
            i00 = new h0(unsafe0);  // 初始化器: Landroidx/datastore/preferences/protobuf/i0;-><init>(Lsun/misc/Unsafe;)V
        }
        j0.c = i00;
        boolean z = false;
        j0.d = i00 == null ? false : i00.r();
        j0.e = i00 == null ? false : i00.q();
        j0.f = (long)j0.e(byte[].class);
        j0.e(boolean[].class);
        j0.f(boolean[].class);
        j0.e(int[].class);
        j0.f(int[].class);
        j0.e(long[].class);
        j0.f(long[].class);
        j0.e(float[].class);
        j0.f(float[].class);
        j0.e(double[].class);
        j0.f(double[].class);
        j0.e(Object[].class);
        j0.f(Object[].class);
        Field field0 = j0.g();
        if(field0 != null && i00 != null) {
            i00.i(field0);
        }
        if(ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
            z = true;
        }
        j0.g = z;
    }

    public static void a(Throwable throwable0) {
        Logger.getLogger(j0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + throwable0);
    }

    public static boolean b(long v, Object object0) {
        return ((byte)(j0.c.f(-4L & v, object0) >>> ((int)((~v & 3L) << 3)) & 0xFF)) != 0;
    }

    public static boolean c(long v, Object object0) {
        return ((byte)(j0.c.f(-4L & v, object0) >>> ((int)((v & 3L) << 3)) & 0xFF)) != 0;
    }

    public static Object d(Class class0) {
        try {
            return j0.a.allocateInstance(class0);
        }
        catch(InstantiationException instantiationException0) {
            throw new IllegalStateException(instantiationException0);
        }
    }

    public static int e(Class class0) {
        return -1;
    }

    public static void f(Class class0) {
    }

    public static Field g() {
        Field field0 = null;
        try {
            field0 = Buffer.class.getDeclaredField("address");
        }
        catch(Throwable unused_ex) {
        }
        return field0 == null || field0.getType() != Long.TYPE ? null : field0;
    }

    // 去混淆评级： 低(30)
    public static boolean h(Class class0) {
        return false;
    }

    public static Unsafe i() {
        try {
            return (Unsafe)AccessController.doPrivileged(new f0());  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        catch(Throwable unused_ex) {
            return null;
        }
    }

    public static void j(byte[] arr_b, long v, byte b) {
        j0.c.k(arr_b, j0.f + v, b);
    }

    public static void k(Object object0, long v, byte b) {
        int v1 = (~((int)v) & 3) << 3;
        j0.m(-4L & v, object0, (0xFF & b) << v1 | j0.c.f(-4L & v, object0) & ~(0xFF << v1));
    }

    public static void l(Object object0, long v, byte b) {
        int v1 = (((int)v) & 3) << 3;
        j0.m(-4L & v, object0, (0xFF & b) << v1 | j0.c.f(-4L & v, object0) & ~(0xFF << v1));
    }

    public static void m(long v, Object object0, int v1) {
        j0.c.n(v, object0, v1);
    }

    public static void n(Object object0, long v, long v1) {
        j0.c.o(object0, v, v1);
    }

    public static void o(long v, Object object0, Object object1) {
        j0.c.p(v, object0, object1);
    }
}

