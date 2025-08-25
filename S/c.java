package s;

import java.util.Iterator;
import java.util.Map.Entry;
import java.util.NoSuchElementException;
import z1.i;

public final class c implements Iterator, Map.Entry {
    public int i;
    public int j;
    public boolean k;
    public final e l;

    public c(e e0) {
        this.l = e0;
        this.i = e0.k - 1;
        this.j = -1;
    }

    @Override
    public final boolean equals(Object object0) {
        if(!this.k) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return object0 instanceof Map.Entry && (i.a(((Map.Entry)object0).getKey(), this.l.e(this.j)) && i.a(((Map.Entry)object0).getValue(), this.l.h(this.j)));
    }

    @Override
    public final Object getKey() {
        if(!this.k) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.l.e(this.j);
    }

    @Override
    public final Object getValue() {
        if(!this.k) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.l.h(this.j);
    }

    @Override
    public final boolean hasNext() {
        return this.j < this.i;
    }

    @Override
    public final int hashCode() {
        if(!this.k) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        Object object0 = this.l.e(this.j);
        Object object1 = this.l.h(this.j);
        int v = 0;
        int v1 = object0 == null ? 0 : object0.hashCode();
        if(object1 != null) {
            v = object1.hashCode();
        }
        return v1 ^ v;
    }

    @Override
    public final Object next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        ++this.j;
        this.k = true;
        return this;
    }

    @Override
    public final void remove() {
        if(!this.k) {
            throw new IllegalStateException();
        }
        this.l.f(this.j);
        --this.j;
        --this.i;
        this.k = false;
    }

    @Override
    public final Object setValue(Object object0) {
        if(!this.k) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.l.g(this.j, object0);
    }

    @Override
    public final String toString() {
        return this.getKey() + "=" + this.getValue();
    }
}

