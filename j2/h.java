package j2;

import m2.p;

public enum h implements p {
    NONE(0),
    INTERNAL_TO_CLASS_ID(1),
    DESC_TO_CLASS_ID(2);

    public final int i;

    public h(int v1) {
        this.i = v1;
    }

    @Override  // m2.p
    public final int a() {
        return this.i;
    }
}

