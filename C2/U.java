package C2;

import java.util.Comparator;
import n1.m;
import y1.b;
import z1.i;

public final class u implements Comparator {
    public final b i;

    public u(b b0) {
        this.i = b0;
    }

    @Override
    public final int compare(Object object0, Object object1) {
        i.d(((x)object0), "it");
        String s = this.i.l(((x)object0)).toString();
        i.d(((x)object1), "it");
        return m.c(s, this.i.l(((x)object1)).toString());
    }
}

