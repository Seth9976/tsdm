package d3;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class f extends InputStream {
    public volatile ByteArrayInputStream i;
    public volatile byte[] j;
    public int k;
    public int l;
    public int m;
    public int n;

    public final int a(ByteArrayInputStream byteArrayInputStream0, byte[] arr_b) {
        int v = this.m;
        if(v != -1) {
            int v1 = this.l;
            if(this.n - v < v1) {
                if(v == 0 && v1 > arr_b.length) {
                    int v2 = arr_b.length * 2;
                    if(v2 <= v1) {
                        v1 = v2;
                    }
                    byte[] arr_b1 = new byte[v1];
                    System.arraycopy(arr_b, 0, arr_b1, 0, arr_b.length);
                    this.j = arr_b1;
                    arr_b = arr_b1;
                }
                else if(v > 0) {
                    System.arraycopy(arr_b, v, arr_b, 0, arr_b.length - v);
                }
                int v3 = this.n - this.m;
                this.n = v3;
                this.m = 0;
                this.k = 0;
                int v4 = byteArrayInputStream0.read(arr_b, v3, arr_b.length - v3);
                this.k = v4 <= 0 ? this.n : this.n + v4;
                return v4;
            }
        }
        int v5 = byteArrayInputStream0.read(arr_b);
        if(v5 > 0) {
            this.m = -1;
            this.n = 0;
            this.k = v5;
        }
        return v5;
    }

    @Override
    public final int available() {
        ByteArrayInputStream byteArrayInputStream0 = this.i;
        if(this.j == null || byteArrayInputStream0 == null) {
            throw new IOException("Stream is closed");
        }
        int v = this.k - this.n;
        return byteArrayInputStream0.available() + v;
    }

    @Override
    public final void close() {
        this.j = null;
        ByteArrayInputStream byteArrayInputStream0 = this.i;
        this.i = null;
        if(byteArrayInputStream0 != null) {
            byteArrayInputStream0.close();
        }
    }

    @Override
    public final void mark(int v) {
        this.l = v;
        this.m = this.n;
    }

    @Override
    public final boolean markSupported() {
        return true;
    }

    @Override
    public final int read() {
        byte[] arr_b = this.j;
        ByteArrayInputStream byteArrayInputStream0 = this.i;
        if(arr_b == null || byteArrayInputStream0 == null) {
            throw new IOException("Stream is closed");
        }
        if(this.n < this.k || this.a(byteArrayInputStream0, arr_b) != -1) {
            if(arr_b != this.j) {
                arr_b = this.j;
                if(arr_b == null) {
                    throw new IOException("Stream is closed");
                }
            }
            int v = this.n;
            if(this.k - v > 0) {
                this.n = v + 1;
                return arr_b[v] & 0xFF;
            }
        }
        return -1;
    }

    @Override
    public final int read(byte[] arr_b) {
        return this.read(arr_b, 0, arr_b.length);
    }

    @Override
    public final int read(byte[] arr_b, int v, int v1) {
        int v6;
        int v5;
        byte[] arr_b1 = this.j;
        if(arr_b1 == null) {
            throw new IOException("Stream is closed");
        }
        if(v > arr_b.length - v1 || v < 0 || v1 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if(v1 == 0) {
            return 0;
        }
        ByteArrayInputStream byteArrayInputStream0 = this.i;
        if(byteArrayInputStream0 != null) {
            int v2 = this.n;
            int v3 = this.k;
            if(v2 < v3) {
                int v4 = v3 - v2 < v1 ? v3 - v2 : v1;
                System.arraycopy(arr_b1, v2, arr_b, v, v4);
                this.n += v4;
                if(v4 != v1 && byteArrayInputStream0.available() != 0) {
                    v += v4;
                    v5 = v1 - v4;
                    goto label_19;
                }
                return v4;
            }
            else {
                v5 = v1;
            }
            while(true) {
            label_19:
                if(this.m != -1 || v5 < arr_b1.length) {
                    if(this.a(byteArrayInputStream0, arr_b1) == -1) {
                        return v5 == v1 ? -1 : v1 - v5;
                    }
                    if(arr_b1 != this.j) {
                        arr_b1 = this.j;
                        if(arr_b1 == null) {
                            throw new IOException("Stream is closed");
                        }
                    }
                    v6 = this.k - this.n < v5 ? this.k - this.n : v5;
                    System.arraycopy(arr_b1, this.n, arr_b, v, v6);
                    this.n += v6;
                }
                else {
                    v6 = byteArrayInputStream0.read(arr_b, v, v5);
                    if(v6 == -1) {
                        return v5 == v1 ? -1 : v1 - v5;
                    }
                }
                v5 -= v6;
                if(v5 == 0) {
                    return v1;
                }
                if(byteArrayInputStream0.available() == 0) {
                    return v1 - v5;
                }
                v += v6;
            }
        }
        throw new IOException("Stream is closed");
    }

    @Override
    public final void reset() {
        if(this.j == null) {
            throw new IOException("Stream is closed");
        }
        int v = this.m;
        if(-1 == v) {
            throw new IOException("Mark has been invalidated");
        }
        this.n = v;
    }

    @Override
    public final long skip(long v) {
        byte[] arr_b = this.j;
        ByteArrayInputStream byteArrayInputStream0 = this.i;
        if(arr_b == null) {
            throw new IOException("Stream is closed");
        }
        if(v < 1L) {
            return 0L;
        }
        if(byteArrayInputStream0 == null) {
            throw new IOException("Stream is closed");
        }
        int v1 = this.k;
        int v2 = this.n;
        int v3 = v1 - v2;
        if(((long)v3) >= v) {
            this.n = v2 + ((int)v);
            return v;
        }
        this.n = v1;
        if(this.m != -1 && v <= ((long)this.l)) {
            if(this.a(byteArrayInputStream0, arr_b) == -1) {
                return (long)v3;
            }
            int v4 = this.k;
            int v5 = this.n;
            int v6 = v4 - v5;
            if(((long)v6) >= v - ((long)v3)) {
                this.n = ((int)v) - v3 + v5;
                return v;
            }
            this.n = v4;
            return (long)(v6 + v3);
        }
        return byteArrayInputStream0.skip(v - ((long)v3)) + ((long)v3);
    }
}

