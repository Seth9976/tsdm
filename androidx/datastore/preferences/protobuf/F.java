package androidx.datastore.preferences.protobuf;

public final class f extends g {
    public final int m;
    public final int n;

    public f(byte[] arr_b, int v, int v1) {
        super(arr_b);
        g.k(v, v + v1, arr_b.length);
        this.m = v;
        this.n = v1;
    }

    @Override  // androidx.datastore.preferences.protobuf.g
    public final byte d(int v) {
        int v1 = this.n;
        if((v1 - (v + 1) | v) < 0) {
            throw v >= 0 ? new ArrayIndexOutOfBoundsException("Index > length: " + v + ", " + v1) : new ArrayIndexOutOfBoundsException("Index < 0: " + v);
        }
        return this.j[this.m + v];
    }

    @Override  // androidx.datastore.preferences.protobuf.g
    public final void m(byte[] arr_b, int v) {
        System.arraycopy(this.j, this.m, arr_b, 0, v);
    }

    @Override  // androidx.datastore.preferences.protobuf.g
    public final int n() {
        return this.m;
    }

    @Override  // androidx.datastore.preferences.protobuf.g
    public final byte o(int v) {
        return this.j[this.m + v];
    }

    @Override  // androidx.datastore.preferences.protobuf.g
    public final int size() {
        return this.n;
    }
}

