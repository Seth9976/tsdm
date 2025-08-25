package I1;

import E1.C;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import m1.m;
import z1.i;

public abstract class o extends t {
    public final int e;
    public final boolean f;

    public o(Field field0, boolean z, boolean z1) {
        this.e = 0;
        Class class0 = Void.TYPE;
        i.d(class0, "TYPE");
        Class class1 = z1 ? field0.getDeclaringClass() : null;
        Type type0 = field0.getGenericType();
        i.d(type0, "field.genericType");
        super(field0, class0, class1, new Type[]{type0});
        this.f = z;
    }

    public o(Method method0, boolean z, int v) {
        this.e = 1;
        if((v & 2) != 0) {
            z = !Modifier.isStatic(method0.getModifiers());
        }
        Type[] arr_type = method0.getGenericParameterTypes();
        i.d(arr_type, "method.genericParameterTypes");
        this(method0, z, arr_type);
    }

    public o(Method method0, boolean z, Type[] arr_type) {
        this.e = 1;
        Type type0 = method0.getGenericReturnType();
        i.d(type0, "method.genericReturnType");
        super(method0, type0, (z ? method0.getDeclaringClass() : null), arr_type);
        this.f = type0.equals(Void.TYPE);
    }

    @Override  // I1.t
    public void a(Object[] arr_object) {
        if(this.e != 0) {
            super.a(arr_object);
            return;
        }
        C.l(this, arr_object);
        if(this.f && n1.i.L(arr_object) == null) {
            throw new IllegalArgumentException("null is not allowed as a value for this property.");
        }
    }

    public Object c(Object object0, Object[] arr_object) {
        i.e(arr_object, "args");
        Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length);
        m m0 = ((Method)this.a).invoke(object0, arr_object1);
        return this.f ? m.a : m0;
    }

    @Override  // I1.e
    public Object r(Object[] arr_object) {
        this.a(arr_object);
        Object object0 = this.c == null ? null : n1.i.F(arr_object);
        ((Field)this.a).set(object0, n1.i.L(arr_object));
        return m.a;
    }
}

