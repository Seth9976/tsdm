package T1;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import l2.f;
import y1.b;
import z1.i;
import z1.k;

public final class c extends k implements b {
    public final int j;
    public static final c k;
    public static final c l;
    public static final c m;
    public static final c n;

    static {
        c.k = new c(1, 0);
        c.l = new c(1, 1);
        c.m = new c(1, 2);
        c.n = new c(1, 3);
    }

    public c(int v, int v1) {
        this.j = v1;
        super(v);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        switch(this.j) {
            case 0: {
                i.e(((ParameterizedType)object0), "it");
                Type type0 = ((ParameterizedType)object0).getOwnerType();
                return type0 instanceof ParameterizedType ? ((ParameterizedType)type0) : null;
            }
            case 1: {
                i.e(((ParameterizedType)object0), "it");
                Type[] arr_type = ((ParameterizedType)object0).getActualTypeArguments();
                i.d(arr_type, "it.actualTypeArguments");
                return n1.i.y(arr_type);
            }
            case 2: {
                return ((Class)object0).getSimpleName().length() == 0;
            }
            default: {
                String s = ((Class)object0).getSimpleName();
                if(!f.f(s)) {
                    s = null;
                }
                return s == null ? null : f.e(s);
            }
        }
    }
}

