package x0;

import C0.a;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import v0.e;
import v0.s;
import v0.t;

public final class h implements Cloneable, t {
    public final List i;
    public final List j;
    public static final h k;

    static {
        h.k = new h();
    }

    public h() {
        this.i = Collections.EMPTY_LIST;
        this.j = Collections.EMPTY_LIST;
    }

    public final boolean a(Class class0, boolean z) {
        if(!z && !Enum.class.isAssignableFrom(class0) && !Modifier.isStatic(class0.getModifiers()) && (class0.isAnonymousClass() || class0.isLocalClass())) {
            return true;
        }
        Iterator iterator0 = (z ? this.i : this.j).iterator();
        if(!iterator0.hasNext()) {
            return false;
        }
        Object object0 = iterator0.next();
        object0.getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object clone() {
        try {
            return (h)super.clone();
        }
        catch(CloneNotSupportedException cloneNotSupportedException0) {
            throw new AssertionError(cloneNotSupportedException0);
        }
    }

    @Override  // v0.t
    public final s create(e e0, a a0) {
        boolean z = this.a(a0.a, true);
        boolean z1 = this.a(a0.a, false);
        return !z && !z1 ? null : new g(this, z1, z, e0, a0);
    }
}

