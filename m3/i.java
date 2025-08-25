package m3;

import Z.n;
import android.os.Process;
import java.util.ArrayList;
import java.util.Iterator;

public final class i implements Iterable {
    public final ArrayList i;
    public final n j;
    public int k;
    public int l;
    public boolean m;
    public boolean n;

    public i() {
        this.i = new ArrayList();
        this.n = true;
        n n0 = new n(15);
        Process.myTid();
        this.j = n0;
    }

    public final void d(Object object0) {
        if(this.n) {
            this.j.getClass();
        }
        if(object0 != null) {
            ArrayList arrayList0 = this.i;
            if(!arrayList0.contains(object0)) {
                arrayList0.add(object0);
                ++this.l;
            }
        }
    }

    public final boolean isEmpty() {
        if(this.n) {
            this.j.getClass();
        }
        return this.l == 0;
    }

    @Override
    public final Iterator iterator() {
        if(this.n) {
            this.j.getClass();
        }
        return new h(this);
    }

    public final boolean k(Object object0) {
        if(this.n) {
            this.j.getClass();
        }
        if(object0 != null) {
            ArrayList arrayList0 = this.i;
            int v = arrayList0.indexOf(object0);
            if(v != -1) {
                if(this.k == 0) {
                    arrayList0.remove(v);
                }
                else {
                    this.m = true;
                    arrayList0.set(v, null);
                }
                --this.l;
                return true;
            }
        }
        return false;
    }
}

