package T2;

import M2.a;
import M2.l;
import M2.p;
import P2.b;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import z1.i;

public abstract class f {
    public static final List a;

    static {
        Iterator iterator0;
        try {
            iterator0 = Arrays.asList(new b[]{new b()}).iterator();
        }
        catch(Throwable throwable0) {
            throw new ServiceConfigurationError(throwable0.getMessage(), throwable0);
        }
        i.e(iterator0, "<this>");
        f.a = l.t0(new a(new p(iterator0, 0)));
    }
}

