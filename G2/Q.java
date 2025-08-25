package g2;

import m2.p;

public enum q implements p {
    AT_MOST_ONCE(0),
    EXACTLY_ONCE(1),
    AT_LEAST_ONCE(2);

    public final int i;

    public q(int v1) {
        this.i = v1;
    }

    @Override  // m2.p
    public final int a() {
        return this.i;
    }
}

