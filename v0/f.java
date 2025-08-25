package v0;

import java.util.ArrayList;
import java.util.Iterator;

public final class f extends h implements Iterable {
    public final ArrayList i;

    public f() {
        this.i = new ArrayList();
    }

    @Override  // v0.h
    public final boolean d() {
        return this.m().d();
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 == this || object0 instanceof f && ((f)object0).i.equals(this.i);
    }

    @Override
    public final int hashCode() {
        return this.i.hashCode();
    }

    @Override
    public final Iterator iterator() {
        return this.i.iterator();
    }

    @Override  // v0.h
    public final String l() {
        return this.m().l();
    }

    public final h m() {
        ArrayList arrayList0 = this.i;
        int v = arrayList0.size();
        if(v != 1) {
            throw new IllegalStateException("Array must have size 1, but has size " + v);
        }
        return (h)arrayList0.get(0);
    }
}

