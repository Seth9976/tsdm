package I2;

import C2.X;
import Y1.f;

public final class y extends n {
    public final int c;
    public final int d;

    public y() {
        this.c = 1;
        super("must have exactly 2 value parameters", 1);
        this.d = 2;
    }

    public y(int v) {
        this.c = 0;
        StringBuilder stringBuilder0 = X.j("must have at least ", v, " value parameter");
        stringBuilder0.append((v <= 1 ? "" : "s"));
        super(stringBuilder0.toString(), 1);
        this.d = v;
    }

    @Override  // I2.e
    public final boolean b(f f0) {
        return this.c == 0 ? f0.y0().size() >= this.d : f0.y0().size() == this.d;
    }
}

