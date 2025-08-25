package y0;

import D0.a;
import D0.b;
import v0.s;

public class G extends s {
    @Override  // v0.s
    public final Object b(a a0) {
        if(a0.y() == 9) {
            a0.u();
            return null;
        }
        return (float)a0.p();
    }

    @Override  // v0.s
    public final void c(b b0, Object object0) {
        Number number0 = (Number)object0;
        if(number0 == null) {
            b0.j();
            return;
        }
        if(!(number0 instanceof Float)) {
            number0 = number0.floatValue();
        }
        b0.r(number0);
    }
}

