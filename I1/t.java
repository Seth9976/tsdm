package I1;

import E1.C;
import Z.L;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import n1.i;
import n1.n;

public abstract class t implements e {
    public final Member a;
    public final Type b;
    public final Class c;
    public final List d;

    public t(Member member0, Type type0, Class class0, Type[] arr_type) {
        List list0;
        this.a = member0;
        this.b = type0;
        this.c = class0;
        if(class0 == null) {
            list0 = i.N(arr_type);
        }
        else {
            L l0 = new L(2);
            l0.a(class0);
            l0.b(arr_type);
            list0 = n.q(l0.a.toArray(new Type[l0.a.size()]));
        }
        this.d = list0;
    }

    public void a(Object[] arr_object) {
        C.l(this, arr_object);
    }

    public final void b(Object object0) {
        if(object0 == null || !this.a.getDeclaringClass().isInstance(object0)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override  // I1.e
    public final Type o() {
        return this.b;
    }

    @Override  // I1.e
    public final List p() {
        return this.d;
    }

    @Override  // I1.e
    public final Member q() {
        return this.a;
    }
}

