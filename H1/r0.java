package H1;

import N1.c;
import java.lang.ref.SoftReference;
import y1.a;
import z1.k;
import z2.d;

public final class r0 extends t0 implements a {
    public final k j;
    public volatile SoftReference k;

    public r0(c c0, a a0) {
        if(a0 == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter \'initializer\' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
        }
        super();
        this.k = null;
        this.j = (k)a0;
        if(c0 != null) {
            this.k = new SoftReference(c0);
        }
    }

    @Override  // y1.a
    public final Object d() {
        SoftReference softReference0 = this.k;
        d d0 = t0.i;
        if(softReference0 != null) {
            Object object0 = softReference0.get();
            if(object0 != null) {
                return object0 == d0 ? null : object0;
            }
        }
        Object object1 = ((a)this.j).d();
        if(object1 != null) {
            d0 = object1;
        }
        this.k = new SoftReference(d0);
        return object1;
    }
}

