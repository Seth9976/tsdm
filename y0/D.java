package y0;

import C0.a;
import e2.c;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import v0.e;
import v0.s;
import v0.t;
import x0.o;

public final class d implements t {
    public final int i;
    public final c j;

    public d(c c0, int v) {
        this.i = v;
        this.j = c0;
        super();
    }

    @Override  // v0.t
    public final s create(e e0, a a0) {
        Type[] arr_type;
        c c0 = this.j;
        Type type0 = Object.class;
        if(this.i != 0) {
            Type type1 = a0.b;
            Class class0 = Map.class;
            Class class1 = a0.a;
            if(class0.isAssignableFrom(class1)) {
                if(Properties.class.isAssignableFrom(class1)) {
                    arr_type = new Type[]{String.class, String.class};
                }
                else {
                    if(type1 instanceof WildcardType) {
                        type1 = ((WildcardType)type1).getUpperBounds()[0];
                    }
                    x0.d.b(class0.isAssignableFrom(class1));
                    Type type2 = x0.d.k(type1, class1, x0.d.g(type1, class1, class0), new HashMap());
                    arr_type = type2 instanceof ParameterizedType ? ((ParameterizedType)type2).getActualTypeArguments() : new Type[]{type0, type0};
                }
                Type type3 = arr_type[0];
                s s0 = type3 == Boolean.TYPE || type3 == Boolean.class ? i0.c : e0.c(new a(type3));
                s s1 = e0.c(new a(arr_type[1]));
                o o0 = c0.D0(a0);
                return new r(this, e0, arr_type[0], s0, arr_type[1], s1, o0);
            }
            return null;
        }
        Type type4 = a0.b;
        Class class2 = Collection.class;
        Class class3 = a0.a;
        if(class2.isAssignableFrom(class3)) {
            if(type4 instanceof WildcardType) {
                type4 = ((WildcardType)type4).getUpperBounds()[0];
            }
            x0.d.b(class2.isAssignableFrom(class3));
            Type type5 = x0.d.k(type4, class3, x0.d.g(type4, class3, class2), new HashMap());
            if(type5 instanceof ParameterizedType) {
                type0 = ((ParameterizedType)type5).getActualTypeArguments()[0];
            }
            return new y0.c(e0, type0, e0.c(new a(type0)), c0.D0(a0));
        }
        return null;
    }
}

