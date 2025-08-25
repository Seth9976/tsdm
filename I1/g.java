package I1;

import E1.C;
import Z.L;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.Arrays;

public final class g extends t {
    public final int e;

    public g(Member member0, Type type0, Class class0, Type[] arr_type, int v) {
        this.e = v;
        super(member0, type0, class0, arr_type);
    }

    @Override  // I1.e
    public final Object r(Object[] arr_object) {
        if(this.e != 0) {
            C.l(this, arr_object);
            Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length);
            return ((Constructor)this.a).newInstance(arr_object1);
        }
        C.l(this, arr_object);
        L l0 = new L(2);
        l0.b(arr_object);
        l0.a(null);
        Object[] arr_object2 = l0.a.toArray(new Object[l0.a.size()]);
        return ((Constructor)this.a).newInstance(arr_object2);
    }
}

