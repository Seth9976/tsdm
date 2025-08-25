package z1;

import O2.p;
import java.util.Arrays;
import n1.a;

public abstract class i {
    public static boolean a(Object object0, Object object1) {
        return object0 == null ? object1 == null : object0.equals(object1);
    }

    public static void b(Object object0) {
        if(object0 != null) {
            return;
        }
        NullPointerException nullPointerException0 = new NullPointerException();
        i.g(nullPointerException0, "z1.i");
        throw nullPointerException0;
    }

    public static void c(Object object0, String s) {
        if(object0 != null) {
            return;
        }
        NullPointerException nullPointerException0 = new NullPointerException(s);
        i.g(nullPointerException0, "z1.i");
        throw nullPointerException0;
    }

    public static void d(Object object0, String s) [...] // 潜在的解密器

    public static void e(Object object0, String s) [...] // Inlined contents

    public static final a f(Object[] arr_object) {
        i.e(arr_object, "array");
        return new a(arr_object);
    }

    public static void g(RuntimeException runtimeException0, String s) {
        StackTraceElement[] arr_stackTraceElement = runtimeException0.getStackTrace();
        int v = -1;
        for(int v1 = 0; v1 < arr_stackTraceElement.length; ++v1) {
            if(s.equals(arr_stackTraceElement[v1].getClassName())) {
                v = v1;
            }
        }
        runtimeException0.setStackTrace(((StackTraceElement[])Arrays.copyOfRange(arr_stackTraceElement, v + 1, arr_stackTraceElement.length)));
    }

    public static void h(String s) {
        p p0 = new p("lateinit property " + s + " has not been initialized");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        i.g(p0, "z1.i");
        throw p0;
    }
}

