package q2;

import C2.x;
import K1.n;
import N1.z;
import java.util.List;
import z1.i;
import z1.k;

public class b extends g {
    public final k b;

    public b(List list0, y1.b b0) {
        super(list0);
        this.b = (k)b0;
    }

    @Override  // q2.g
    public final x a(z z0) {
        i.e(z0, "module");
        x x0 = (x)((y1.b)this.b).l(z0);
        if(!K1.i.y(x0)) {
            N1.g g0 = x0.I0().i();
            if(g0 != null && K1.i.r(g0) != null) {
                return x0;
            }
            if(!K1.i.B(x0, n.V.i()) && !K1.i.B(x0, n.W.i()) && !K1.i.B(x0, n.X.i())) {
                K1.i.B(x0, n.Y.i());
            }
        }
        return x0;
    }
}

