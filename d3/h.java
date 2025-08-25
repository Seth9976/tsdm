package d3;

import j..util.Objects;
import java.io.InputStream;

public final class h extends InputStream {
    public final byte[] i;
    public final int j;
    public int k;
    public int l;
    public static final int m;

    public h(byte[] arr_b) {
        this.i = arr_b;
        this.j = arr_b.length;
        this.k = 0;
        this.l = 0;
    }

    public h(byte[] arr_b, int v) {
        h.a(0, "offset");
        h.a(v, "length");
        Objects.requireNonNull(arr_b, "data");
        this.i = arr_b;
        h.a(0, "defaultValue");
        this.j = Math.min(Math.min(0, (arr_b.length <= 0 ? 0 : arr_b.length)) + v, arr_b.length);
        h.a(0, "defaultValue");
        this.k = Math.min(0, (arr_b.length <= 0 ? 0 : arr_b.length));
        h.a(0, "defaultValue");
        this.l = Math.min(0, (arr_b.length <= 0 ? 0 : arr_b.length));
    }

    public static void a(int v, String s) {
        if(v < 0) {
            throw new IllegalArgumentException(s + " cannot be negative");
        }
    }

    @Override
    public final int available() {
        return this.k >= this.j ? 0 : this.j - this.k;
    }

    @Override
    public final void mark(int v) {
        this.l = this.k;
    }

    @Override
    public final boolean markSupported() {
        return true;
    }

    @Override
    public final int read() {
        int v = this.k;
        if(v < this.j) {
            this.k = v + 1;
            return this.i[v] & 0xFF;
        }
        return -1;
    }

    @Override
    public final int read(byte[] arr_b) {
        Objects.requireNonNull(arr_b, "dest");
        return this.read(arr_b, 0, arr_b.length);
    }

    @Override
    public final int read(byte[] arr_b, int v, int v1) {
        Objects.requireNonNull(arr_b, "dest");
        if(v < 0 || v1 < 0 || v + v1 > arr_b.length) {
            throw new IndexOutOfBoundsException();
        }
        int v2 = this.k;
        int v3 = this.j;
        if(v2 >= v3) {
            return -1;
        }
        int v4 = v3 - v2;
        if(v1 >= v4) {
            v1 = v4;
        }
        if(v1 <= 0) {
            return 0;
        }
        System.arraycopy(this.i, v2, arr_b, v, v1);
        this.k += v1;
        return v1;
    }

    @Override
    public final void reset() {
        this.k = this.l;
    }

    @Override
    public final long skip(long v) {
        if(v < 0L) {
            throw new IllegalArgumentException("Skipping backward is not supported");
        }
        int v1 = this.k;
        long v2 = v >= ((long)(this.j - v1)) ? ((long)(this.j - v1)) : v;
        if(v != ((long)(((int)v)))) {
            throw new ArithmeticException();
        }
        long v3 = ((long)v1) + ((long)(((int)v)));
        if(v3 != ((long)(((int)v3)))) {
            throw new ArithmeticException();
        }
        this.k = (int)v3;
        return v2;
    }
}

