package C2;

import O1.i;

public final class h {
    public final i a;

    public h(i i0) {
        z1.i.e(i0, "annotations");
        super();
        this.a = i0;
    }

    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof h ? z1.i.a(((h)object0).a, this.a) : false;
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }
}

