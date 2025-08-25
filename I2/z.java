package I2;

import Y1.f;

public final class z extends n {
    public final int c;
    public static final z d;
    public static final z e;

    static {
        z.d = new z("must have no value parameters", 0);
        z.e = new z("must have a single value parameter", 1);
    }

    public z(String s, int v) {
        this.c = v;
        super(s, 1);
    }

    @Override  // I2.e
    public final boolean b(f f0) {
        return this.c == 0 ? f0.y0().isEmpty() : f0.y0().size() == 1;
    }
}

