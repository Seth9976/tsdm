package z1;

import java.io.Serializable;

public abstract class k implements Serializable, f {
    public final int i;

    public k(int v) {
        this.i = v;
    }

    @Override  // z1.f
    public final int g() {
        return this.i;
    }

    @Override
    public final String toString() {
        String s = t.a.h(this);
        i.d(s, "renderLambdaToString(...)");
        return s;
    }
}

