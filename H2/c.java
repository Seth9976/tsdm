package H2;

import C2.L;
import C2.M;
import C2.O;
import C2.P;
import p2.b;
import z1.i;

public final class c extends M {
    @Override  // C2.M
    public final O g(L l0) {
        i.e(l0, "key");
        b b0 = l0 instanceof b ? ((b)l0) : null;
        if(b0 == null) {
            return null;
        }
        return b0.a().c() ? new P(3, b0.a().b()) : b0.a();
    }
}

