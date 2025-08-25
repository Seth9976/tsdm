package m2;

import j..util.DesugarCollections;
import java.io.UnsupportedEncodingException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

public final class s extends AbstractList implements RandomAccess, t {
    public final ArrayList i;
    public static final H j;

    static {
        s.j = new H(new s());
    }

    public s() {
        this.i = new ArrayList();
    }

    public s(t t0) {
        this.i = new ArrayList(t0.size());
        this.addAll(t0);
    }

    @Override  // m2.t
    public final H a() {
        return new H(this);
    }

    @Override
    public final void add(int v, Object object0) {
        this.i.add(v, ((String)object0));
        ++this.modCount;
    }

    @Override
    public final boolean addAll(int v, Collection collection0) {
        if(collection0 instanceof t) {
            collection0 = ((t)collection0).b();
        }
        boolean z = this.i.addAll(v, collection0);
        ++this.modCount;
        return z;
    }

    @Override
    public final boolean addAll(Collection collection0) {
        return this.addAll(this.i.size(), collection0);
    }

    @Override  // m2.t
    public final List b() {
        return DesugarCollections.unmodifiableList(this.i);
    }

    @Override
    public final void clear() {
        this.i.clear();
        ++this.modCount;
    }

    @Override
    public final Object get(int v) {
        String s1;
        ArrayList arrayList0 = this.i;
        Object object0 = arrayList0.get(v);
        if(object0 instanceof String) {
            return (String)object0;
        }
        if(object0 instanceof d) {
            String s = ((d)object0).v();
            if(((d)object0).p()) {
                arrayList0.set(v, s);
            }
            return s;
        }
        byte[] arr_b = (byte[])object0;
        try {
            s1 = new String(arr_b, "UTF-8");
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            throw new RuntimeException("UTF-8 not supported?", unsupportedEncodingException0);
        }
        if(D.c(arr_b, 0, arr_b.length) == 0) {
            arrayList0.set(v, s1);
        }
        return s1;
    }

    @Override  // m2.t
    public final d i(int v) {
        d d0;
        ArrayList arrayList0 = this.i;
        Object object0 = arrayList0.get(v);
        if(object0 instanceof d) {
            d0 = (d)object0;
        }
        else if(object0 instanceof String) {
            String s = (String)object0;
            try {
                d0 = new u(s.getBytes("UTF-8"));
            }
            catch(UnsupportedEncodingException unsupportedEncodingException0) {
                throw new RuntimeException("UTF-8 not supported?", unsupportedEncodingException0);
            }
        }
        else {
            byte[] arr_b = new byte[((byte[])object0).length];
            System.arraycopy(((byte[])object0), 0, arr_b, 0, ((byte[])object0).length);
            d0 = new u(arr_b);
        }
        if(d0 != object0) {
            arrayList0.set(v, d0);
        }
        return d0;
    }

    @Override  // m2.t
    public final void j(u u0) {
        this.i.add(u0);
        ++this.modCount;
    }

    @Override
    public final Object remove(int v) {
        Object object0 = this.i.remove(v);
        ++this.modCount;
        if(object0 instanceof String) {
            return (String)object0;
        }
        if(object0 instanceof d) {
            return ((d)object0).v();
        }
        byte[] arr_b = (byte[])object0;
        try {
            return new String(arr_b, "UTF-8");
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            throw new RuntimeException("UTF-8 not supported?", unsupportedEncodingException0);
        }
    }

    @Override
    public final Object set(int v, Object object0) {
        Object object1 = this.i.set(v, ((String)object0));
        if(object1 instanceof String) {
            return (String)object1;
        }
        if(object1 instanceof d) {
            return ((d)object1).v();
        }
        byte[] arr_b = (byte[])object1;
        try {
            return new String(arr_b, "UTF-8");
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            throw new RuntimeException("UTF-8 not supported?", unsupportedEncodingException0);
        }
    }

    @Override
    public final int size() {
        return this.i.size();
    }
}

