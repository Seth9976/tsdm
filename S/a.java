package s;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class a implements A1.a, Iterator {
    public int i;
    public int j;
    public boolean k;
    public final int l;
    public final Object m;

    public a(int v) {
        this.i = v;
    }

    public a(e e0, int v) {
        this.l = v;
        if(v != 1) {
            this.m = e0;
            this(e0.k);
            return;
        }
        this.m = e0;
        this(e0.k);
    }

    public a(f f0) {
        this.l = 2;
        this.m = f0;
        this(f0.k);
    }

    @Override
    public final boolean hasNext() {
        return this.j < this.i;
    }

    @Override
    public final Object next() {
        Object object0;
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        int v = this.j;
        switch(this.l) {
            case 0: {
                object0 = ((e)this.m).e(v);
                break;
            }
            case 1: {
                object0 = ((e)this.m).h(v);
                break;
            }
            default: {
                object0 = ((f)this.m).j[v];
            }
        }
        ++this.j;
        this.k = true;
        return object0;
    }

    @Override
    public final void remove() {
        if(!this.k) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int v = this.j - 1;
        this.j = v;
        switch(this.l) {
            case 0: {
                ((e)this.m).f(v);
                break;
            }
            case 1: {
                ((e)this.m).f(v);
                break;
            }
            default: {
                ((f)this.m).d(v);
            }
        }
        --this.i;
        this.k = false;
    }
}

