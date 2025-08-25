package I1;

import E1.C;
import Z.L;
import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import z1.i;

public final class f extends t implements d {
    public final int e;
    public final Object f;

    public f(Constructor constructor0, Object object0, int v) {
        this.e = v;
        if(v != 1) {
            i.e(constructor0, "constructor");
            Class class0 = constructor0.getDeclaringClass();
            i.d(class0, "constructor.declaringClass");
            Type[] arr_type = constructor0.getGenericParameterTypes();
            i.d(arr_type, "constructor.genericParameterTypes");
            Type[] arr_type1 = arr_type.length <= 2 ? new Type[0] : n1.i.E(arr_type, 1, arr_type.length - 1);
            super(constructor0, class0, null, arr_type1);
            this.f = object0;
            return;
        }
        i.e(constructor0, "constructor");
        Class class1 = constructor0.getDeclaringClass();
        i.d(class1, "constructor.declaringClass");
        Type[] arr_type2 = constructor0.getGenericParameterTypes();
        i.d(arr_type2, "constructor.genericParameterTypes");
        super(constructor0, class1, null, arr_type2);
        this.f = object0;
    }

    @Override  // I1.e
    public final Object r(Object[] arr_object) {
        if(this.e != 0) {
            C.l(this, arr_object);
            L l0 = new L(2);
            l0.a(this.f);
            l0.b(arr_object);
            Object[] arr_object1 = l0.a.toArray(new Object[l0.a.size()]);
            return ((Constructor)this.a).newInstance(arr_object1);
        }
        C.l(this, arr_object);
        L l1 = new L(3);
        l1.a(this.f);
        l1.b(arr_object);
        l1.a(null);
        Object[] arr_object2 = l1.a.toArray(new Object[l1.a.size()]);
        return ((Constructor)this.a).newInstance(arr_object2);
    }
}

