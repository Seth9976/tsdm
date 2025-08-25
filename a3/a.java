package a3;

import j..util.Objects;

public final class a extends android.support.v4.media.session.a {
    public final Object b;

    public a(byte[] arr_b) {
        Objects.requireNonNull(arr_b, "origin");
        this.b = arr_b;
    }

    @Override
    public final String toString() {
        return a.class.getSimpleName() + "[" + this.b.toString() + "]";
    }
}

