package x0;

import H1.f;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;

public final class n extends AbstractMap implements Serializable {
    public final Comparator i;
    public final boolean j;
    public m k;
    public int l;
    public int m;
    public final m n;
    public l o;
    public l p;
    public static final f q;

    static {
        n.q = new f(5);
    }

    public n(boolean z) {
        this.l = 0;
        this.m = 0;
        this.i = n.q;
        this.j = z;
        this.n = new m(z);
    }

    public final m a(Object object0, boolean z) {
        m m3;
        int v;
        m m0 = this.k;
        f f0 = n.q;
        Comparator comparator0 = this.i;
        if(m0 == null) {
            v = 0;
        }
        else {
            Comparable comparable0 = comparator0 == f0 ? ((Comparable)object0) : null;
            while(true) {
                v = comparable0 == null ? comparator0.compare(object0, m0.n) : comparable0.compareTo(m0.n);
                if(v == 0) {
                    return m0;
                }
                m m1 = v >= 0 ? m0.k : m0.j;
                if(m1 == null) {
                    break;
                }
                m0 = m1;
            }
        }
        if(!z) {
            return null;
        }
        m m2 = this.n;
        if(m0 == null) {
            if(comparator0 == f0 && !(object0 instanceof Comparable)) {
                throw new ClassCastException(object0.getClass().getName() + " is not Comparable");
            }
            m3 = new m(this.j, null, object0, m2, m2.m);
            this.k = m3;
        }
        else {
            m3 = new m(this.j, m0, object0, m2, m2.m);
            if(v < 0) {
                m0.j = m3;
            }
            else {
                m0.k = m3;
            }
            this.b(m0, true);
        }
        ++this.l;
        ++this.m;
        return m3;
    }

    public final void b(m m0, boolean z) {
    alab1:
        while(m0 != null) {
            m m1 = m0.j;
            m m2 = m0.k;
            int v = 0;
            int v1 = m1 == null ? 0 : m1.q;
            int v2 = m2 == null ? 0 : m2.q;
            int v3 = v1 - v2;
            if(v3 == -2) {
                m m3 = m2.j;
                int v4 = m2.k == null ? 0 : m2.k.q;
                if(m3 != null) {
                    v = m3.q;
                }
                if(v - v4 != -1 && (v - v4 != 0 || z)) {
                    this.f(m2);
                }
                this.e(m0);
                if(z) {
                    return;
                }
            }
            else {
                switch(v3) {
                    case 0: {
                        m0.q = v1 + 1;
                        if(z) {
                            return;
                        }
                        break;
                    }
                    case 2: {
                        m m4 = m1.j;
                        int v5 = m1.k == null ? 0 : m1.k.q;
                        if(m4 != null) {
                            v = m4.q;
                        }
                        if(v - v5 != 1 && (v - v5 != 0 || z)) {
                            this.e(m1);
                        }
                        this.f(m0);
                        if(z) {
                            return;
                        }
                        break;
                    }
                    default: {
                        m0.q = Math.max(v1, v2) + 1;
                        if(!z) {
                            break alab1;
                        }
                    }
                }
            }
            m0 = m0.i;
        }
    }

    public final void c(m m0, boolean z) {
        int v1;
        m m8;
        m m5;
        if(z) {
            m0.m.l = m0.l;
            m0.l.m = m0.m;
        }
        m m1 = m0.j;
        m m2 = m0.k;
        m m3 = m0.i;
        int v = 0;
        if(m1 != null && m2 != null) {
            if(m1.q > m2.q) {
                for(m m4 = m1.k; true; m4 = m1.k) {
                    m5 = m1;
                    m1 = m4;
                    if(m1 == null) {
                        break;
                    }
                }
            }
            else {
                for(m m6 = m2.j; true; m6 = m2.j) {
                    m m7 = m2;
                    m2 = m6;
                    m8 = m7;
                    if(m2 == null) {
                        break;
                    }
                }
                m5 = m8;
            }
            this.c(m5, false);
            m m9 = m0.j;
            if(m9 == null) {
                v1 = 0;
            }
            else {
                v1 = m9.q;
                m5.j = m9;
                m9.i = m5;
                m0.j = null;
            }
            m m10 = m0.k;
            if(m10 != null) {
                v = m10.q;
                m5.k = m10;
                m10.i = m5;
                m0.k = null;
            }
            m5.q = Math.max(v1, v) + 1;
            this.d(m0, m5);
            return;
        }
        if(m1 != null) {
            this.d(m0, m1);
            m0.j = null;
        }
        else if(m2 == null) {
            this.d(m0, null);
        }
        else {
            this.d(m0, m2);
            m0.k = null;
        }
        this.b(m3, false);
        --this.l;
        ++this.m;
    }

    @Override
    public final void clear() {
        this.k = null;
        this.l = 0;
        ++this.m;
        this.n.m = this.n;
        this.n.l = this.n;
    }

    @Override
    public final boolean containsKey(Object object0) {
        m m0 = null;
        if(object0 != null) {
            try {
                m0 = this.a(object0, false);
            }
            catch(ClassCastException unused_ex) {
            }
        }
        return m0 != null;
    }

    public final void d(m m0, m m1) {
        m m2 = m0.i;
        m0.i = null;
        if(m1 != null) {
            m1.i = m2;
        }
        if(m2 != null) {
            if(m2.j == m0) {
                m2.j = m1;
                return;
            }
            m2.k = m1;
            return;
        }
        this.k = m1;
    }

    public final void e(m m0) {
        m m1 = m0.j;
        m m2 = m0.k;
        m m3 = m2.j;
        m m4 = m2.k;
        m0.k = m3;
        if(m3 != null) {
            m3.i = m0;
        }
        this.d(m0, m2);
        m2.j = m0;
        m0.i = m2;
        int v = 0;
        int v1 = Math.max((m1 == null ? 0 : m1.q), (m3 == null ? 0 : m3.q));
        m0.q = v1 + 1;
        if(m4 != null) {
            v = m4.q;
        }
        m2.q = Math.max(v1 + 1, v) + 1;
    }

    @Override
    public final Set entrySet() {
        Set set0 = this.o;
        if(set0 != null) {
            return set0;
        }
        l l0 = new l(this, 0);
        this.o = l0;
        return l0;
    }

    public final void f(m m0) {
        m m1 = m0.j;
        m m2 = m0.k;
        m m3 = m1.j;
        m m4 = m1.k;
        m0.j = m4;
        if(m4 != null) {
            m4.i = m0;
        }
        this.d(m0, m1);
        m1.k = m0;
        m0.i = m1;
        int v = 0;
        int v1 = Math.max((m2 == null ? 0 : m2.q), (m4 == null ? 0 : m4.q));
        m0.q = v1 + 1;
        if(m3 != null) {
            v = m3.q;
        }
        m1.q = Math.max(v1 + 1, v) + 1;
    }

    @Override
    public final Object get(Object object0) {
        m m0 = null;
        if(object0 != null) {
            try {
                m0 = this.a(object0, false);
            }
            catch(ClassCastException unused_ex) {
            }
        }
        return m0 == null ? null : m0.p;
    }

    @Override
    public final Set keySet() {
        Set set0 = this.p;
        if(set0 != null) {
            return set0;
        }
        l l0 = new l(this, 1);
        this.p = l0;
        return l0;
    }

    @Override
    public final Object put(Object object0, Object object1) {
        if(object0 == null) {
            throw new NullPointerException("key == null");
        }
        if(object1 == null && !this.j) {
            throw new NullPointerException("value == null");
        }
        m m0 = this.a(object0, true);
        Object object2 = m0.p;
        m0.p = object1;
        return object2;
    }

    @Override
    public final Object remove(Object object0) {
        m m0 = null;
        if(object0 != null) {
            try {
                m0 = this.a(object0, false);
            }
            catch(ClassCastException unused_ex) {
            }
        }
        if(m0 != null) {
            this.c(m0, true);
        }
        return m0 == null ? null : m0.p;
    }

    @Override
    public final int size() {
        return this.l;
    }
}

