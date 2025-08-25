package m1;

import java.io.Serializable;
import z1.i;

public final class g implements Serializable {
    public final Throwable i;

    public g(Throwable throwable0) {
        i.e(throwable0, "exception");
        super();
        this.i = throwable0;
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof g && i.a(this.i, ((g)object0).i);
    }

    @Override
    public final int hashCode() {
        return this.i.hashCode();
    }

    @Override
    public final String toString() {
        return "Failure(" + this.i + ')';
    }
}

