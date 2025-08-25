package n2;

import C2.O;
import C2.X;
import C2.x;
import y1.b;
import z1.i;
import z1.k;

public final class e extends k implements b {
    public final int j;
    public final g k;

    public e(g g0, int v) {
        this.j = v;
        this.k = g0;
        super(1);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        switch(this.j) {
            case 0: {
                i.e(((O)object0), "it");
                if(((O)object0).c()) {
                    return "*";
                }
                x x0 = ((O)object0).b();
                i.d(x0, "it.type");
                String s = this.k.Y(x0);
                return ((O)object0).a() == 1 ? s : X.m(((O)object0).a()) + ' ' + s;
            }
            case 1: {
                i.e(((q2.g)object0), "it");
                return this.k.B(((q2.g)object0));
            }
            default: {
                i.d(((x)object0), "it");
                return this.k.Y(((x)object0));
            }
        }
    }
}

