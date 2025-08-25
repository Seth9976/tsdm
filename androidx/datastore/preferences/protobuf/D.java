package androidx.datastore.preferences.protobuf;

import com.google.protobuf.k;
import java.util.Iterator;
import java.util.NoSuchElementException;
import m2.u;

public final class d implements Iterator {
    public final int i;
    public int j;
    public final int k;
    public final Iterable l;

    public d(g g0) {
        this.i = 0;
        super();
        this.l = g0;
        this.j = 0;
        this.k = g0.size();
    }

    public d(k k0) {
        this.i = 1;
        super();
        this.l = k0;
        this.j = 0;
        this.k = k0.size();
    }

    public d(u u0) {
        this.i = 2;
        super();
        this.l = u0;
        this.j = 0;
        this.k = u0.j.length;
    }

    public byte a() {
        try {
            int v = this.j;
            this.j = v + 1;
            return ((u)this.l).j[v];
        }
        catch(ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException0) {
            throw new NoSuchElementException(arrayIndexOutOfBoundsException0.getMessage());
        }
    }

    @Override
    public final boolean hasNext() {
        switch(this.i) {
            case 0: {
                return this.j < this.k;
            }
            case 1: {
                return this.j < this.k;
            }
            default: {
                return this.j < this.k;
            }
        }
    }

    @Override
    public final Object next() {
        switch(this.i) {
            case 0: {
                int v = this.j;
                if(v >= this.k) {
                    throw new NoSuchElementException();
                }
                this.j = v + 1;
                return ((g)this.l).o(v);
            }
            case 1: {
                int v1 = this.j;
                if(v1 >= this.k) {
                    throw new NoSuchElementException();
                }
                this.j = v1 + 1;
                return ((k)this.l).n(v1);
            }
            default: {
                return this.a();
            }
        }
    }

    @Override
    public final void remove() {
        switch(this.i) {
            case 0: {
                throw new UnsupportedOperationException();
            }
            case 1: {
                throw new UnsupportedOperationException();
            }
            default: {
                throw new UnsupportedOperationException();
            }
        }
    }
}

