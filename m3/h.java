package m3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class h implements Iterator {
    public final int i;
    public int j;
    public boolean k;
    public final i l;

    public h(i i0) {
        this.l = i0;
        ++i0.k;
        this.i = i0.i.size();
    }

    public final void a() {
        if(!this.k) {
            this.k = true;
            i i0 = this.l;
            int v = i0.k - 1;
            i0.k = v;
            if(v <= 0 && i0.m) {
                i0.m = false;
                ArrayList arrayList0 = i0.i;
                for(int v1 = arrayList0.size() - 1; v1 >= 0; --v1) {
                    if(arrayList0.get(v1) == null) {
                        arrayList0.remove(v1);
                    }
                }
            }
        }
    }

    @Override
    public final boolean hasNext() {
        i i0 = this.l;
        if(i0.n) {
            i0.j.getClass();
        }
        int v;
        for(v = this.j; true; ++v) {
            int v1 = this.i;
            if(v >= v1 || i0.i.get(v) != null) {
                break;
            }
        }
        if(v < v1) {
            return true;
        }
        this.a();
        return false;
    }

    @Override
    public final Object next() {
        ArrayList arrayList0;
        i i0 = this.l;
        if(i0.n) {
            i0.j.getClass();
        }
        while(true) {
            int v = this.i;
            arrayList0 = i0.i;
            if(this.j >= v || arrayList0.get(this.j) != null) {
                break;
            }
            ++this.j;
        }
        int v1 = this.j;
        if(v1 < v) {
            this.j = v1 + 1;
            return arrayList0.get(v1);
        }
        this.a();
        throw new NoSuchElementException();
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}

