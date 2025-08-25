package z1;

import A1.a;
import A1.b;
import H1.e;
import java.util.Set;
import y1.c;
import y1.d;

public abstract class w {
    public static Set a(Object object0) {
        if(object0 instanceof a && !(object0 instanceof b)) {
            w.d(object0, "kotlin.collections.MutableSet");
            throw null;
        }
        try {
            return (Set)object0;
        }
        catch(ClassCastException classCastException0) {
            i.g(classCastException0, "z1.w");
            throw classCastException0;
        }
    }

    public static void b(int v, Object object0) {
        if(object0 != null && !w.c(v, object0)) {
            w.d(object0, "kotlin.jvm.functions.Function" + v);
            throw null;
        }
    }

    public static boolean c(int v, Object object0) {
        if(object0 instanceof m1.a) {
            if(object0 instanceof f) {
                return ((f)object0).g() == v;
            }
            if(object0 instanceof y1.a) {
                return 0 == v;
            }
            if(object0 instanceof y1.b) {
                return 1 == v;
            }
            if(object0 instanceof c) {
                return 2 == v;
            }
            if(object0 instanceof d) {
                return 3 == v;
            }
            if(object0 instanceof e) {
                return 4 == v;
            }
            if(object0 instanceof e) {
                return 5 == v;
            }
            if(object0 instanceof e) {
                return 6 == v;
            }
            if(object0 instanceof e) {
                return 7 == v;
            }
            if(object0 instanceof e) {
                return 8 == v;
            }
            if(object0 instanceof e) {
                return 9 == v;
            }
            if(object0 instanceof e) {
                return 10 == v;
            }
            if(object0 instanceof e) {
                return 11 == v;
            }
            if(object0 instanceof e) {
                return 12 == v;
            }
            if(object0 instanceof e) {
                return 13 == v;
            }
            if(object0 instanceof e) {
                return 14 == v;
            }
            if(object0 instanceof e) {
                return 15 == v;
            }
            if(object0 instanceof e) {
                return 16 == v;
            }
            if(object0 instanceof e) {
                return 17 == v;
            }
            if(object0 instanceof e) {
                return 18 == v;
            }
            if(object0 instanceof e) {
                return 19 == v;
            }
            if(object0 instanceof e) {
                return 20 == v;
            }
            return object0 instanceof e ? 21 == v : (object0 instanceof e ? 22 : -1) == v;
        }
        return false;
    }

    public static void d(Object object0, String s) {
        ClassCastException classCastException0 = new ClassCastException((object0 == null ? "null" : object0.getClass().getName()) + " cannot be cast to " + s);
        i.g(classCastException0, "z1.w");
        throw classCastException0;
    }
}

