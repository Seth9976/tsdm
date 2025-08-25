package C2;

import A2.l;
import D2.f;
import N1.Q;
import android.support.v4.media.session.a;
import m1.d;
import m1.e;
import z1.i;

public final class G extends O {
    public final Q a;
    public final Object b;

    public G(Q q0) {
        i.e(q0, "typeParameter");
        super();
        this.a = q0;
        l l0 = new l(this, 5);
        this.b = a.K(e.i, l0);
    }

    @Override  // C2.O
    public final int a() {
        return 3;
    }

    @Override  // C2.O
    public final x b() {
        return (x)((d)this.b).getValue();
    }

    @Override  // C2.O
    public final boolean c() {
        return true;
    }

    @Override  // C2.O
    public final O d(f f0) {
        i.e(f0, "kotlinTypeRefiner");
        return this;
    }
}

