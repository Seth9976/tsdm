package m2;

import androidx.datastore.preferences.protobuf.b0;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

public final class A extends AbstractMap {
    public final int i;
    public List j;
    public Map k;
    public boolean l;
    public volatile b0 m;
    public static final int n;

    public A(int v) {
        this.i = v;
        this.j = Collections.EMPTY_LIST;
        this.k = Collections.EMPTY_MAP;
    }

    public final int a(Comparable comparable0) {
        int v = this.j.size();
        int v1 = v - 1;
        if(v1 >= 0) {
            int v2 = comparable0.compareTo(((E)this.j.get(v1)).i);
            if(v2 > 0) {
                return -(v + 1);
            }
            if(v2 == 0) {
                return v1;
            }
        }
        int v3 = 0;
        while(v3 <= v1) {
            int v4 = (v3 + v1) / 2;
            int v5 = comparable0.compareTo(((E)this.j.get(v4)).i);
            if(v5 < 0) {
                v1 = v4 - 1;
                continue;
            }
            if(v5 > 0) {
                v3 = v4 + 1;
                continue;
            }
            return v4;
        }
        return -(v3 + 1);
    }

    public final void b() {
        if(this.l) {
            throw new UnsupportedOperationException();
        }
    }

    public final Iterable c() {
        return this.k.isEmpty() ? D.b : this.k.entrySet();
    }

    @Override
    public final void clear() {
        this.b();
        if(!this.j.isEmpty()) {
            this.j.clear();
        }
        if(!this.k.isEmpty()) {
            this.k.clear();
        }
    }

    @Override
    public final boolean containsKey(Object object0) {
        return this.a(((Comparable)object0)) >= 0 || this.k.containsKey(((Comparable)object0));
    }

    public final SortedMap d() {
        this.b();
        if(this.k.isEmpty() && !(this.k instanceof TreeMap)) {
            this.k = new TreeMap();
        }
        return (SortedMap)this.k;
    }

    public final Object e(Comparable comparable0, Object object0) {
        this.b();
        int v = this.a(comparable0);
        if(v >= 0) {
            return ((E)this.j.get(v)).setValue(object0);
        }
        this.b();
        int v1 = this.i;
        if(this.j.isEmpty() && !(this.j instanceof ArrayList)) {
            this.j = new ArrayList(v1);
        }
        if(-(v + 1) >= v1) {
            return this.d().put(comparable0, object0);
        }
        if(this.j.size() == v1) {
            E e0 = (E)this.j.remove(v1 - 1);
            this.d().put(e0.i, e0.j);
        }
        this.j.add(-(v + 1), new E(this, comparable0, object0));
        return null;
    }

    @Override
    public final Set entrySet() {
        if(this.m == null) {
            this.m = new b0(this, 1);
        }
        return this.m;
    }

    public final Object f(int v) {
        this.b();
        Object object0 = ((E)this.j.remove(v)).j;
        if(!this.k.isEmpty()) {
            Iterator iterator0 = this.d().entrySet().iterator();
            List list0 = this.j;
            Object object1 = iterator0.next();
            list0.add(new E(this, ((Comparable)((Map.Entry)object1).getKey()), ((Map.Entry)object1).getValue()));
            iterator0.remove();
        }
        return object0;
    }

    @Override
    public final Object get(Object object0) {
        int v = this.a(((Comparable)object0));
        return v < 0 ? this.k.get(((Comparable)object0)) : ((E)this.j.get(v)).j;
    }

    @Override
    public final Object put(Object object0, Object object1) {
        return this.e(((m)object0), object1);
    }

    @Override
    public final Object remove(Object object0) {
        this.b();
        int v = this.a(((Comparable)object0));
        if(v >= 0) {
            return this.f(v);
        }
        return this.k.isEmpty() ? null : this.k.remove(((Comparable)object0));
    }

    @Override
    public final int size() {
        return this.k.size() + this.j.size();
    }
}

