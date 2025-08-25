package q;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.WeakHashMap;

public final class a implements Iterable {
    public c i;
    public c j;
    public final WeakHashMap k;
    public int l;
    public final HashMap m;

    public a() {
        this.k = new WeakHashMap();
        this.l = 0;
        this.m = new HashMap();
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof a)) {
            return false;
        }
        if(this.l != ((a)object0).l) {
            return false;
        }
        Iterator iterator0 = this.iterator();
        Iterator iterator1 = ((a)object0).iterator();
        while(((b)iterator0).hasNext() && ((b)iterator1).hasNext()) {
            Map.Entry map$Entry0 = (Map.Entry)((b)iterator0).next();
            Object object1 = ((b)iterator1).next();
            if(map$Entry0 == null && object1 != null || map$Entry0 != null && !map$Entry0.equals(object1)) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return !((b)iterator0).hasNext() && !((b)iterator1).hasNext();
    }

    @Override
    public final int hashCode() {
        Iterator iterator0 = this.iterator();
        int v;
        for(v = 0; ((b)iterator0).hasNext(); v += ((Map.Entry)((b)iterator0).next()).hashCode()) {
        }
        return v;
    }

    @Override
    public final Iterator iterator() {
        Iterator iterator0 = new b(this.i, this.j, 0);
        this.k.put(iterator0, Boolean.FALSE);
        return iterator0;
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("[");
        Iterator iterator0 = this.iterator();
        while(((b)iterator0).hasNext()) {
            stringBuilder0.append(((Map.Entry)((b)iterator0).next()).toString());
            if(((b)iterator0).hasNext()) {
                stringBuilder0.append(", ");
            }
        }
        stringBuilder0.append("]");
        return stringBuilder0.toString();
    }
}

