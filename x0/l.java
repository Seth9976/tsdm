package x0;

import j..util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map.Entry;

public final class l extends AbstractSet {
    public final int i;
    public final n j;

    public l(n n0, int v) {
        this.i = v;
        this.j = n0;
        super();
    }

    @Override
    public final void clear() {
        if(this.i != 0) {
            this.j.clear();
            return;
        }
        this.j.clear();
    }

    @Override
    public final boolean contains(Object object0) {
        if(this.i != 0) {
            return this.j.containsKey(object0);
        }
        if(object0 instanceof Map.Entry) {
            n n0 = this.j;
            Object object1 = ((Map.Entry)object0).getKey();
            m m0 = null;
            m m1 = null;
            if(object1 != null) {
                try {
                    m1 = n0.a(object1, false);
                }
                catch(ClassCastException unused_ex) {
                }
            }
            if(m1 != null && Objects.equals(m1.p, ((Map.Entry)object0).getValue())) {
                m0 = m1;
            }
            return m0 != null;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.i == 0 ? new k(this.j, 0) : new k(this.j, 1);
    }

    @Override
    public final boolean remove(Object object0) {
        boolean z = false;
        if(this.i != 0) {
            n n0 = this.j;
            m m0 = null;
            if(object0 != null) {
                try {
                    m0 = n0.a(object0, false);
                }
                catch(ClassCastException unused_ex) {
                }
            }
            if(m0 != null) {
                n0.c(m0, true);
            }
            return m0 != null;
        }
        if(object0 instanceof Map.Entry) {
            n n1 = this.j;
            Object object1 = ((Map.Entry)object0).getKey();
            m m1 = null;
            m m2 = null;
            if(object1 != null) {
                try {
                    m2 = n1.a(object1, false);
                }
                catch(ClassCastException unused_ex) {
                }
            }
            if(m2 != null && Objects.equals(m2.p, ((Map.Entry)object0).getValue())) {
                m1 = m2;
            }
            if(m1 != null) {
                z = true;
                n1.c(m1, true);
            }
        }
        return z;
    }

    @Override
    public final int size() {
        return this.j.l;
    }
}

