package o1;

import A1.a;
import G.o;
import java.util.Iterator;
import java.util.NoSuchElementException;
import z1.i;

public final class d extends o implements a, Iterator {
    public final int m;

    public d(f f0, int v) {
        this.m = v;
        i.e(f0, "map");
        super();
        this.l = f0;
        this.j = -1;
        this.k = f0.p;
        this.f();
    }

    @Override
    public final Object next() {
        switch(this.m) {
            case 0: {
                this.b();
                int v1 = this.i;
                f f1 = (f)this.l;
                if(v1 >= f1.n) {
                    throw new NoSuchElementException();
                }
                this.i = v1 + 1;
                this.j = v1;
                e e0 = new e(f1, v1);
                this.f();
                return e0;
            }
            case 1: {
                this.b();
                int v2 = this.i;
                f f2 = (f)this.l;
                if(v2 >= f2.n) {
                    throw new NoSuchElementException();
                }
                this.i = v2 + 1;
                this.j = v2;
                Object object1 = f2.i[v2];
                this.f();
                return object1;
            }
            default: {
                this.b();
                int v = this.i;
                f f0 = (f)this.l;
                if(v >= f0.n) {
                    throw new NoSuchElementException();
                }
                this.i = v + 1;
                this.j = v;
                Object[] arr_object = f0.j;
                i.b(arr_object);
                Object object0 = arr_object[this.j];
                this.f();
                return object0;
            }
        }
    }
}

