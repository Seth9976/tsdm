package n1;

import java.util.List;
import z1.i;

public abstract class n extends m {
    public static int p(List list0) {
        i.e(list0, "<this>");
        return list0.size() - 1;
    }

    public static List q(Object[] arr_object) [...] // Inlined contents

    public static List r(Object object0) {
        return object0 != null ? m.j(object0) : u.i;
    }

    public static final List s(List list0) {
        switch(list0.size()) {
            case 0: {
                return u.i;
            }
            case 1: {
                return m.j(list0.get(0));
            }
            default: {
                return list0;
            }
        }
    }

    public static void t() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}

