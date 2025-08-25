package androidx.datastore.preferences.protobuf;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import m2.A;
import s.c;
import s.e;

public class b0 extends AbstractSet {
    public final int i;
    public final Map j;

    public b0(Map map0, int v) {
        this.i = v;
        this.j = map0;
        super();
    }

    @Override
    public boolean add(Object object0) {
        switch(this.i) {
            case 0: {
                if(!this.contains(((Map.Entry)object0))) {
                    Comparable comparable0 = (Comparable)((Map.Entry)object0).getKey();
                    Object object1 = ((Map.Entry)object0).getValue();
                    ((Y)this.j).g(comparable0, object1);
                    return true;
                }
                return false;
            }
            case 1: {
                if(!this.contains(((Map.Entry)object0))) {
                    Comparable comparable1 = (Comparable)((Map.Entry)object0).getKey();
                    Object object2 = ((Map.Entry)object0).getValue();
                    ((A)this.j).e(comparable1, object2);
                    return true;
                }
                return false;
            }
            default: {
                return super.add(object0);
            }
        }
    }

    @Override
    public void clear() {
        switch(this.i) {
            case 0: {
                ((Y)this.j).clear();
                return;
            }
            case 1: {
                ((A)this.j).clear();
                return;
            }
            default: {
                super.clear();
            }
        }
    }

    @Override
    public boolean contains(Object object0) {
        switch(this.i) {
            case 0: {
                Object object1 = ((Map.Entry)object0).getKey();
                Object object2 = ((Y)this.j).get(object1);
                Object object3 = ((Map.Entry)object0).getValue();
                return object2 == object3 || object2 != null && object2.equals(object3);
            }
            case 1: {
                Object object4 = ((Map.Entry)object0).getKey();
                Object object5 = ((A)this.j).get(object4);
                Object object6 = ((Map.Entry)object0).getValue();
                return object5 == object6 || object5 != null && object5.equals(object6);
            }
            default: {
                return super.contains(object0);
            }
        }
    }

    @Override
    public Iterator iterator() {
        switch(this.i) {
            case 0: {
                return new a0(((Y)this.j), 0);
            }
            case 1: {
                return new a0(((A)this.j), 1);
            }
            default: {
                return new c(((e)this.j));
            }
        }
    }

    @Override
    public boolean remove(Object object0) {
        switch(this.i) {
            case 0: {
                if(this.contains(((Map.Entry)object0))) {
                    Object object1 = ((Map.Entry)object0).getKey();
                    ((Y)this.j).remove(object1);
                    return true;
                }
                return false;
            }
            case 1: {
                if(this.contains(((Map.Entry)object0))) {
                    Object object2 = ((Map.Entry)object0).getKey();
                    ((A)this.j).remove(object2);
                    return true;
                }
                return false;
            }
            default: {
                return super.remove(object0);
            }
        }
    }

    @Override
    public final int size() {
        switch(this.i) {
            case 0: {
                return ((Y)this.j).size();
            }
            case 1: {
                return ((A)this.j).size();
            }
            default: {
                return ((e)this.j).k;
            }
        }
    }
}

