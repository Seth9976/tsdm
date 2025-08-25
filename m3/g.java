package m3;

import android.util.Log;
import java.util.Locale;
import org.chromium.build.annotations.DoNotInline;

public abstract class g {
    @DoNotInline
    public static void a(String s, String s1, Object object0) {
        Object[] arr_object = {object0};
        Throwable throwable0 = g.d(arr_object);
        String s2 = g.c(s1, throwable0, arr_object);
        if(throwable0 != null) {
            Log.e(("cr_" + s), s2, throwable0);
            return;
        }
        Log.e(("cr_" + s), s2);
    }

    @DoNotInline
    public static void b(String s, String s1, Object object0, Object object1) {
        Object[] arr_object = {object0, object1};
        Throwable throwable0 = g.d(arr_object);
        String s2 = g.c(s1, throwable0, arr_object);
        if(throwable0 != null) {
            Log.e(("cr_" + s), s2, throwable0);
            return;
        }
        Log.e(("cr_" + s), s2);
    }

    // 去混淆评级： 低(20)
    public static String c(String s, Throwable throwable0, Object[] arr_object) {
        return (throwable0 != null || arr_object.length <= 0) && arr_object.length <= 1 ? s : String.format(Locale.US, s, arr_object);
    }

    public static Throwable d(Object[] arr_object) {
        if(arr_object.length != 0) {
            Object object0 = arr_object[arr_object.length - 1];
            return object0 instanceof Throwable ? ((Throwable)object0) : null;
        }
        return null;
    }

    @DoNotInline
    public static void e(String s, String s1, Object object0) {
        Object[] arr_object = {object0};
        Throwable throwable0 = g.d(arr_object);
        String s2 = g.c(s1, throwable0, arr_object);
        if(throwable0 != null) {
            Log.i(("cr_" + s), s2, throwable0);
            return;
        }
        Log.i(("cr_" + s), s2);
    }

    @DoNotInline
    public static void f(String s, String s1, Object object0, Object object1) {
        Object[] arr_object = {object0, object1};
        Throwable throwable0 = g.d(arr_object);
        String s2 = g.c(s1, throwable0, arr_object);
        if(throwable0 != null) {
            Log.i(("cr_" + s), s2, throwable0);
            return;
        }
        Log.i(("cr_" + s), s2);
    }

    @DoNotInline
    public static void g(String s, String s1, Object object0) {
        g.i(s, s1, new Object[]{object0});
    }

    @DoNotInline
    public static void h(String s, String s1, Object object0, Object object1) {
        g.i(s, s1, new Object[]{object0, object1});
    }

    public static void i(String s, String s1, Object[] arr_object) {
        Throwable throwable0 = g.d(arr_object);
        String s2 = g.c(s1, throwable0, arr_object);
        if(throwable0 != null) {
            Log.w(("cr_" + s), s2, throwable0);
            return;
        }
        Log.w(("cr_" + s), s2);
    }
}

