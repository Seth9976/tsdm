package n1;

import java.util.Iterator;
import java.util.NoSuchElementException;
import z1.i;

public class a implements A1.a, Iterator {
    public final int i;
    public int j;
    public final Object k;

    public a(d d0) {
        this.i = 0;
        super();
        this.k = d0;
    }

    public a(Object[] arr_object) {
        this.i = 1;
        i.e(arr_object, "array");
        super();
        this.k = arr_object;
    }

    @Override
    public final boolean hasNext() {
        return this.i == 0 ? this.j < ((d)this.k).d() : this.j < ((Object[])this.k).length;
    }

    @Override
    public final Object next() {
        if(this.i != 0) {
            try {
                int v = this.j;
                this.j = v + 1;
                return ((Object[])this.k)[v];
            }
            catch(ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException0) {
                --this.j;
                throw new NoSuchElementException(arrayIndexOutOfBoundsException0.getMessage());
            }
        }
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        int v1 = this.j;
        this.j = v1 + 1;
        return ((d)this.k).get(v1);
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

