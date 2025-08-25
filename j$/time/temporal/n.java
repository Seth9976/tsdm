package j$.time.temporal;

public final class n implements m {
    public final int a;
    public final int b;

    public n(int v, int v1) {
        this.a = v1;
        this.b = v;
        super();
    }

    @Override  // j$.time.temporal.m
    public final Temporal D(Temporal temporal0) {
        if(this.a != 0) {
            int v = temporal0.q(a.DAY_OF_WEEK);
            int v1 = this.b;
            if(v != v1) {
                int v2 = v1 - v;
                return v2 < 0 ? temporal0.o(((long)(-v2)), ChronoUnit.DAYS) : temporal0.o(((long)(7 - v2)), ChronoUnit.DAYS);
            }
            return temporal0;
        }
        int v3 = temporal0.q(a.DAY_OF_WEEK);
        int v4 = this.b;
        if(v3 != v4) {
            int v5 = v3 - v4;
            return v5 < 0 ? temporal0.e(((long)(-v5)), ChronoUnit.DAYS) : temporal0.e(((long)(7 - v5)), ChronoUnit.DAYS);
        }
        return temporal0;
    }
}

