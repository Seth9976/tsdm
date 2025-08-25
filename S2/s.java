package S2;

import q1.d;
import q1.i;
import s1.c;

public final class s implements d, c {
    public final d i;
    public final i j;

    public s(d d0, i i0) {
        this.i = d0;
        this.j = i0;
    }

    @Override  // q1.d
    public final i getContext() {
        return this.j;
    }

    // 去混淆评级： 低(20)
    @Override  // s1.c
    public final c h() {
        return this.i instanceof c ? ((c)this.i) : null;
    }

    @Override  // q1.d
    public final void resumeWith(Object object0) {
        this.i.resumeWith(object0);
    }
}

