package T1;

import c2.e;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import z1.i;

public final class r extends w implements e {
    public final Constructor a;

    public r(Constructor constructor0) {
        i.e(constructor0, "member");
        super();
        this.a = constructor0;
    }

    @Override  // T1.w
    public final Member b() {
        return this.a;
    }

    @Override  // c2.e
    public final ArrayList t() {
        TypeVariable[] arr_typeVariable = this.a.getTypeParameters();
        i.d(arr_typeVariable, "member.typeParameters");
        ArrayList arrayList0 = new ArrayList(arr_typeVariable.length);
        for(int v = 0; v < arr_typeVariable.length; ++v) {
            arrayList0.add(new C(arr_typeVariable[v]));
        }
        return arrayList0;
    }
}

