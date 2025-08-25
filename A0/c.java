package A0;

import android.support.v4.media.session.a;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import v0.i;

public abstract class c {
    public static final a a;

    static {
        b b0;
        try {
            b0 = new b();
        }
        catch(ReflectiveOperationException unused_ex) {
            b0 = new A0.a();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        c.a = b0;
    }

    public static void a(AccessibleObject accessibleObject0, StringBuilder stringBuilder0) {
        stringBuilder0.append('(');
        Class[] arr_class = accessibleObject0 instanceof Method ? ((Method)accessibleObject0).getParameterTypes() : ((Constructor)accessibleObject0).getParameterTypes();
        for(int v = 0; v < arr_class.length; ++v) {
            if(v > 0) {
                stringBuilder0.append(", ");
            }
            stringBuilder0.append(arr_class[v].getSimpleName());
        }
        stringBuilder0.append(')');
    }

    public static String b(Constructor constructor0) {
        StringBuilder stringBuilder0 = new StringBuilder(constructor0.getDeclaringClass().getName());
        c.a(constructor0, stringBuilder0);
        return stringBuilder0.toString();
    }

    public static String c(Field field0) {
        return field0.getDeclaringClass().getName() + "#" + field0.getName();
    }

    public static String d(AccessibleObject accessibleObject0, boolean z) {
        String s;
        if(accessibleObject0 instanceof Field) {
            s = "field \'" + c.c(((Field)accessibleObject0)) + "\'";
            return !z || !Character.isLowerCase(s.charAt(0)) ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);
        }
        if(accessibleObject0 instanceof Method) {
            StringBuilder stringBuilder0 = new StringBuilder(((Method)accessibleObject0).getName());
            c.a(((Method)accessibleObject0), stringBuilder0);
            s = "method \'" + ((Method)accessibleObject0).getDeclaringClass().getName() + "#" + stringBuilder0.toString() + "\'";
            return !z || !Character.isLowerCase(s.charAt(0)) ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);
        }
        s = accessibleObject0 instanceof Constructor ? "constructor \'" + c.b(((Constructor)accessibleObject0)) + "\'" : "<unknown AccessibleObject> " + accessibleObject0.toString();
        return !z || !Character.isLowerCase(s.charAt(0)) ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    // 去混淆评级： 低(20)
    public static String e(Exception exception0) {
        if(exception0.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException")) {
            String s = exception0.getMessage();
            return s == null || !s.contains("to module com.google.gson") ? "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#reflection-inaccessible" : "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#reflection-inaccessible-to-module-gson";
        }
        return "";
    }

    public static void f(AccessibleObject accessibleObject0) {
        try {
            accessibleObject0.setAccessible(true);
        }
        catch(Exception exception0) {
            StringBuilder stringBuilder0 = d2.b.h("Failed making ", c.d(accessibleObject0, false), " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type.");
            stringBuilder0.append(c.e(exception0));
            throw new i(stringBuilder0.toString(), exception0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
        }
    }
}

