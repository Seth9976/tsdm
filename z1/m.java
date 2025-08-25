package z1;

public final class m implements c {
    public final Class i;

    public m(Class class0, String s) {
        i.e(class0, "jClass");
        super();
        this.i = class0;
    }

    @Override  // z1.c
    public final Class c() {
        return this.i;
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof m && i.a(this.i, ((m)object0).i);
    }

    @Override
    public final int hashCode() {
        return this.i.hashCode();
    }

    @Override
    public final String toString() {
        return this.i + " (Kotlin reflection is not available)";
    }
}

