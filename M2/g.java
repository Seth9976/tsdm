package m2;

public final class g {
    public final a a;
    public final int b;

    public g(int v, a a0) {
        this.a = a0;
        this.b = v;
    }

    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof g && this.a == ((g)object0).a && this.b == ((g)object0).b;
    }

    @Override
    public final int hashCode() {
        return System.identityHashCode(this.a) * 0xFFFF + this.b;
    }
}

