package I1;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import z1.i;

public abstract class k extends t {
    public k(Field field0, boolean z) {
        Type type0 = field0.getGenericType();
        i.d(type0, "field.genericType");
        super(field0, type0, (z ? field0.getDeclaringClass() : null), new Type[0]);
    }

    @Override  // I1.e
    public Object r(Object[] arr_object) {
        this.a(arr_object);
        Field field0 = (Field)this.a;
        return this.c == null ? field0.get(null) : field0.get(n1.i.F(arr_object));
    }
}

