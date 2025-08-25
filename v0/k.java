package v0;

import x0.n;

public final class k extends h {
    public final n i;

    public k() {
        this.i = new n(false);
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 == this || object0 instanceof k && ((k)object0).i.equals(this.i);
    }

    @Override
    public final int hashCode() {
        return this.i.hashCode();
    }
}

