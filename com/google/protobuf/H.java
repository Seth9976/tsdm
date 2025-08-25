package com.google.protobuf;

public final class h extends i {
    public final int m;
    public final int n;

    public h(byte[] arr_b, int v, int v1) {
        super(arr_b);
        k.k(v, v + v1, arr_b.length);
        this.m = v;
        this.n = v1;
    }

    @Override  // com.google.protobuf.i
    public final byte d(int v) {
        int v1 = this.n;
        if((v1 - (v + 1) | v) < 0) {
            throw v >= 0 ? new ArrayIndexOutOfBoundsException("Index > length: " + v + ", " + v1) : new ArrayIndexOutOfBoundsException("Index < 0: " + v);
        }
        return this.l[this.m + v];
    }

    @Override  // com.google.protobuf.i
    public final byte n(int v) {
        return this.l[this.m + v];
    }

    @Override  // com.google.protobuf.i
    public final int size() {
        return this.n;
    }

    @Override  // com.google.protobuf.i
    public final int v() {
        return this.m;
    }
}

