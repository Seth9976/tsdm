package W1;

import N2.m;
import android.support.v4.media.session.a;
import l2.b;
import l2.c;
import z1.i;

public abstract class w {
    public static final c a;
    public static final b b;

    static {
        c c0 = new c("kotlin.jvm.JvmField");
        w.a = c0;
        b.j(c0);
        b.j(new c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        w.b = b.e("kotlin/jvm/internal/RepeatableContainer", false);
    }

    public static final String a(String s) {
        i.e(s, "propertyName");
        return w.c(s) ? s : "get" + a.e(s);
    }

    public static final String b(String s) {
        String s1;
        StringBuilder stringBuilder0 = new StringBuilder("set");
        if(w.c(s)) {
            s1 = s.substring(2);
            i.d(s1, "this as java.lang.String).substring(startIndex)");
        }
        else {
            s1 = a.e(s);
        }
        stringBuilder0.append(s1);
        return stringBuilder0.toString();
    }

    public static final boolean c(String s) {
        i.e(s, "name");
        if(!m.d0(s, "is") || s.length() == 2) {
            return false;
        }
        int v = s.charAt(2);
        if(97 < v || 97 == v) {
            return v >= 0x7A ? v != 0x7A : false;
        }
        return true;
    }
}

