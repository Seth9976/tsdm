package D1;

import A1.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class b implements a, Iterator {
    public final int i;
    public final int j;
    public boolean k;
    public int l;

    public b(int v, int v1, int v2) {
        this.i = v2;
        this.j = v1;
        boolean z = false;
        if(v2 <= 0) {
            if(v >= v1) {
                z = true;
            }
        }
        else if(v <= v1) {
            z = true;
        }
        this.k = z;
        if(!z) {
            v = v1;
        }
        this.l = v;
    }

    public final int a() {
        int v = this.l;
        if(v == this.j) {
            if(!this.k) {
                throw new NoSuchElementException();
            }
            this.k = false;
            return v;
        }
        this.l = this.i + v;
        return v;
    }

    @Override
    public final boolean hasNext() {
        return this.k;
    }

    @Override
    public final Object next() {
        return this.a();
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

