package D1;

public final class c extends a {
    public static final c l;

    static {
        c.l = new c(1, 0, 1);  // 初始化器: LD1/a;-><init>(III)V
    }

    // 去混淆评级： 低(30)
    @Override  // D1.a
    public final boolean equals(Object object0) {
        return object0 instanceof c && (this.isEmpty() && ((c)object0).isEmpty() || this.i == ((c)object0).i && this.j == ((c)object0).j);
    }

    // 去混淆评级： 低(20)
    @Override  // D1.a
    public final int hashCode() {
        return this.isEmpty() ? -1 : this.i * 0x1F + this.j;
    }

    @Override  // D1.a
    public final boolean isEmpty() {
        return this.i > this.j;
    }

    @Override  // D1.a
    public final String toString() {
        return this.i + ".." + this.j;
    }
}

