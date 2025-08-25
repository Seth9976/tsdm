package T2;

import O2.a;
import O2.w;
import n1.j;
import q1.d;
import q1.i;
import s1.c;

public class s extends a implements c {
    public final d l;

    public s(d d0, i i0) {
        super(i0, true);
        this.l = d0;
    }

    @Override  // O2.a0
    public final boolean G() {
        return true;
    }

    // 去混淆评级： 低(20)
    @Override  // s1.c
    public final c h() {
        return this.l instanceof c ? ((c)this.l) : null;
    }

    @Override  // O2.a0
    public void n(Object object0) {
        d d0 = j.q(this.l);
        T2.a.g(w.h(object0), d0);
    }

    @Override  // O2.a0
    public void o(Object object0) {
        Object object1 = w.h(object0);
        this.l.resumeWith(object1);
    }
}

