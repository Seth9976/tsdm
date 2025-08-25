package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map.Entry;
import m2.A;

public final class a0 implements Iterator {
    public final int i;
    public int j;
    public boolean k;
    public Iterator l;
    public final AbstractMap m;

    public a0(AbstractMap abstractMap0, int v) {
        this.i = v;
        this.m = abstractMap0;
        this.j = -1;
        super();
    }

    public final Iterator a() {
        if(this.i != 0) {
            if(this.l == null) {
                this.l = ((A)this.m).k.entrySet().iterator();
            }
            return this.l;
        }
        if(this.l == null) {
            this.l = ((Y)this.m).j.entrySet().iterator();
        }
        return this.l;
    }

    @Override
    public final boolean hasNext() {
        if(this.i != 0) {
            return this.j + 1 < ((A)this.m).j.size() || this.a().hasNext();
        }
        int v = this.j + 1;
        Y y0 = (Y)this.m;
        return v < y0.i.size() || !y0.j.isEmpty() && this.a().hasNext();
    }

    @Override
    public final Object next() {
        if(this.i != 0) {
            this.k = true;
            int v = this.j + 1;
            this.j = v;
            A a0 = (A)this.m;
            return v < a0.j.size() ? ((Map.Entry)a0.j.get(this.j)) : this.a().next();
        }
        this.k = true;
        int v1 = this.j + 1;
        this.j = v1;
        Y y0 = (Y)this.m;
        return v1 < y0.i.size() ? ((Map.Entry)y0.i.get(this.j)) : this.a().next();
    }

    @Override
    public final void remove() {
        AbstractMap abstractMap0 = this.m;
        if(this.i != 0) {
            if(!this.k) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.k = false;
            ((A)abstractMap0).b();
            if(this.j < ((A)abstractMap0).j.size()) {
                int v = this.j;
                this.j = v - 1;
                ((A)abstractMap0).f(v);
                return;
            }
            this.a().remove();
            return;
        }
        if(!this.k) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.k = false;
        ((Y)abstractMap0).b();
        if(this.j < ((Y)abstractMap0).i.size()) {
            int v1 = this.j;
            this.j = v1 - 1;
            ((Y)abstractMap0).h(v1);
            return;
        }
        this.a().remove();
    }
}

