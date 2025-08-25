package y0;

import C0.a;
import java.util.Calendar;
import java.util.GregorianCalendar;
import v0.e;
import v0.q;
import v0.t;

public final class s implements t {
    public final int i;
    public final Object j;

    public s(Object object0, int v) {
        this.i = v;
        this.j = object0;
        super();
    }

    @Override  // v0.t
    public final v0.s create(e e0, a a0) {
        switch(this.i) {
            case 0: {
                return a0.a == Number.class ? ((y0.t)this.j) : null;
            }
            case 1: {
                return a0.a == Object.class ? new u(e0, ((q)this.j)) : null;
            }
            default: {
                return a0.a != Calendar.class && a0.a != GregorianCalendar.class ? null : ((W)this.j);
            }
        }
    }

    @Override
    public String toString() {
        return this.i == 2 ? "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + ((W)this.j) + "]" : super.toString();
    }
}

