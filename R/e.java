package R;

import A2.m;
import I1.u;
import android.os.Build.VERSION;
import b.a;
import java.util.ArrayList;
import java.util.Set;
import s3.h;

public final class e extends a {
    public final f f;

    public e(f f0) {
        this.f = f0;
    }

    @Override  // b.a
    public final void U(Throwable throwable0) {
        this.f.a.d(throwable0);
    }

    @Override  // b.a
    public final void V(m m0) {
        this.f.c = m0;
        m m1 = this.f.c;
        Set set0 = Build.VERSION.SDK_INT < 34 ? h.t() : p.a();
        this.f.b = new u(m1, this.f.a.g, this.f.a.i, set0);
        this.f.a.getClass();
        ArrayList arrayList0 = new ArrayList();
        this.f.a.a.writeLock().lock();
        try {
            this.f.a.c = 1;
            arrayList0.addAll(this.f.a.b);
            this.f.a.b.clear();
        }
        finally {
            this.f.a.a.writeLock().unlock();
        }
        R.h h0 = new R.h(arrayList0, this.f.a.c, null);
        this.f.a.d.post(h0);
    }
}

