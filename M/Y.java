package M;

import R2.e;
import m1.m;
import q1.d;
import r1.a;
import z1.s;

public final class y implements e {
    public final int i;
    public final Object j;

    public y(Object object0, int v) {
        this.i = v;
        this.j = object0;
        super();
    }

    @Override  // R2.e
    public final Object a(Object object0, d d0) {
        switch(this.i) {
            case 0: {
                m m0 = (m)object0;
                N n0 = (N)this.j;
                Y y0 = n0.p.V();
                m m1 = m.a;
                if(!(y0 instanceof O)) {
                    Object object1 = N.d(n0, true, d0);
                    if(object1 == a.i) {
                        return object1;
                    }
                }
                return m1;
            }
            case 1: {
                ((s)this.j).i = object0;
                throw new S2.a(this);
            }
            default: {
                ((S0.m)this.j).accept(object0);
                return m.a;
            }
        }
    }
}

