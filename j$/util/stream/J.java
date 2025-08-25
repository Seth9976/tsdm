package j$.util.stream;

import java.util.stream.Collector;

public final class j {
    public final Collector a;

    private j(Collector collector0) {
        this.a = collector0;
    }

    public static j a(Collector collector0) {
        return collector0 == null ? null : new j(collector0);
    }

    @Override
    public final boolean equals(Object object0) {
        Collector collector0 = this.a;
        if(object0 instanceof j) {
            object0 = ((j)object0).a;
        }
        return collector0.equals(object0);
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }
}

