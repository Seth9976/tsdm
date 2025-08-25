package E1;

import H1.n0;
import H1.p0;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import n1.o;
import z1.i;
import z1.j;

public final class z implements Type, TypeVariable {
    public final t i;

    public z(t t0) {
        i.e(t0, "typeParameter");
        super();
        this.i = t0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 instanceof TypeVariable && this.getName().equals(((TypeVariable)object0).getName())) {
            this.getGenericDeclaration();
            throw null;
        }
        return false;
    }

    @Override
    public final Type[] getBounds() {
        ((n0)this.i).getClass();
        s s0 = n0.l[0];
        Object object0 = ((n0)this.i).j.d();
        i.d(object0, "<get-upperBounds>(...)");
        ArrayList arrayList0 = new ArrayList(o.u(((List)object0)));
        for(Object object1: ((List)object0)) {
            arrayList0.add(C.p(((j)object1), true));
        }
        return (Type[])arrayList0.toArray(new Type[0]);
    }

    @Override
    public final GenericDeclaration getGenericDeclaration() {
        throw new p0("An operation is not implemented: " + ("getGenericDeclaration() is not yet supported for type variables created from KType: " + this.i), 2);
    }

    @Override
    public final String getName() {
        return ((n0)this.i).c();
    }

    @Override
    public final String getTypeName() {
        return this.getName();
    }

    @Override
    public final int hashCode() {
        this.getName();
        this.getGenericDeclaration();
        throw null;
    }

    @Override
    public final String toString() {
        return this.getName();
    }
}

