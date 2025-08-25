package i0;

import java.util.List;
import n1.l;

public final class j {
    public final Object a;

    public j(List list0) {
        this.a = list0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return j.class.equals(class0) ? this.a.equals(((j)object0).a) : false;
        }
        return false;
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public final String toString() {
        return l.K(((Iterable)this.a), ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}

