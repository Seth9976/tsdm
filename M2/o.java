package m2;

import java.io.Serializable;
import java.util.Collections;

public abstract class o extends a implements Serializable {
    public static n e(l l0, o o0, int v, K k0, Class class0) {
        return new n(l0, Collections.EMPTY_LIST, o0, new m(v, k0, true), class0);
    }

    public static n f(l l0, Serializable serializable0, o o0, int v, M m0, Class class0) {
        return new n(l0, serializable0, o0, new m(v, m0, false), class0);
    }
}

