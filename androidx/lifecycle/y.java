package androidx.lifecycle;

import B2.a;
import F0.k;
import android.os.Handler;
import z1.i;

public final class y implements r {
    public int i;
    public int j;
    public boolean k;
    public boolean l;
    public Handler m;
    public final t n;
    public final k o;
    public final a p;
    public static final y q;

    static {
        y.q = new y();
    }

    public y() {
        this.k = true;
        this.l = true;
        this.n = new t(this);
        this.o = new k(this, 4);
        this.p = new a(this, 26);
    }

    // 检测为 Lambda 实现
    @Override  // androidx.lifecycle.r
    public final t a() [...]

    public final void b() {
        int v = this.j + 1;
        this.j = v;
        if(v == 1) {
            if(this.k) {
                this.n.e(androidx.lifecycle.k.ON_RESUME);
                this.k = false;
                return;
            }
            Handler handler0 = this.m;
            i.b(handler0);
            handler0.removeCallbacks(this.o);
        }
    }
}

