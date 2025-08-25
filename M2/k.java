package m2;

import java.util.Map.Entry;

public abstract class k extends j implements v {
    public i j;
    public boolean k;

    public k() {
        this.j = i.c;
    }

    public final void d(l l0) {
        if(!this.k) {
            this.j = this.j.b();
            this.k = true;
        }
        i i0 = this.j;
        i i1 = l0.i;
        i0.getClass();
        for(int v = 0; true; ++v) {
            A a0 = i1.a;
            if(v >= i1.a.j.size()) {
                break;
            }
            i0.g(((Map.Entry)a0.j.get(v)));
        }
        for(Object object0: a0.c()) {
            i0.g(((Map.Entry)object0));
        }
    }
}

