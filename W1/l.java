package W1;

import N1.L;
import N1.b;
import N1.e;
import o2.f;
import s3.h;
import z1.i;

public final class l implements f {
    @Override  // o2.f
    public final int a(b b0, b b1, e e0) {
        i.e(b0, "superDescriptor");
        i.e(b1, "subDescriptor");
        if(b1 instanceof L && b0 instanceof L && i.a(((L)b1).getName(), ((L)b0).getName())) {
            if(h.v(((L)b1)) && h.v(((L)b0))) {
                return 1;
            }
            return !h.v(((L)b1)) && !h.v(((L)b0)) ? 4 : 3;
        }
        return 4;
    }

    @Override  // o2.f
    public final int b() {
        return 3;
    }
}

