package m2;

import java.io.InputStream;
import java.util.ArrayList;

public final class e {
    public final byte[] a;
    public int b;
    public int c;
    public int d;
    public final InputStream e;
    public int f;
    public int g;
    public int h;
    public int i;

    public e(InputStream inputStream0) {
        this.h = 0x7FFFFFFF;
        this.a = new byte[0x1000];
        this.b = 0;
        this.d = 0;
        this.g = 0;
        this.e = inputStream0;
    }

    public final void a(int v) {
        if(this.f != v) {
            throw new r("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final int b() {
        return this.h == 0x7FFFFFFF ? -1 : this.h - (this.g + this.d);
    }

    public final void c(int v) {
        this.h = v;
        this.o();
    }

    public final int d(int v) {
        if(v < 0) {
            throw new r("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int v1 = this.g + this.d + v;
        int v2 = this.h;
        if(v1 > v2) {
            throw r.a();
        }
        this.h = v1;
        this.o();
        return v2;
    }

    public final u e() {
        int v = this.k();
        int v1 = this.d;
        if(v <= this.b - v1 && v > 0) {
            byte[] arr_b = new byte[v];
            System.arraycopy(this.a, v1, arr_b, 0, v);
            u u0 = new u(arr_b);
            this.d += v;
            return u0;
        }
        return v == 0 ? d.i : new u(this.h(v));
    }

    public final int f() {
        return this.k();
    }

    public final a g(w w0, h h0) {
        int v = this.k();
        if(this.i >= 0x40) {
            throw new r("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int v1 = this.d(v);
        ++this.i;
        a a0 = (a)w0.a(this, h0);
        this.a(0);
        --this.i;
        this.c(v1);
        return a0;
    }

    public final byte[] h(int v) {
        if(v <= 0) {
            if(v != 0) {
                throw new r("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            return q.a;
        }
        int v1 = this.g;
        int v2 = this.d;
        int v3 = this.h;
        if(v1 + v2 + v <= v3) {
            byte[] arr_b = this.a;
            if(v < 0x1000) {
                byte[] arr_b1 = new byte[v];
                int v4 = this.b - v2;
                System.arraycopy(arr_b, v2, arr_b1, 0, v4);
                this.d = this.b;
                int v5 = v - v4;
                if(v5 > 0) {
                    this.p(v5);
                }
                System.arraycopy(arr_b, 0, arr_b1, v4, v5);
                this.d = v5;
                return arr_b1;
            }
            int v6 = this.b;
            this.g = v1 + v6;
            this.d = 0;
            this.b = 0;
            int v7 = v6 - v2;
            int v8 = v - v7;
            ArrayList arrayList0 = new ArrayList();
            while(v8 > 0) {
                int v9 = Math.min(v8, 0x1000);
                byte[] arr_b2 = new byte[v9];
                for(int v10 = 0; v10 < v9; v10 += v11) {
                    int v11 = this.e.read(arr_b2, v10, v9 - v10);
                    if(v11 == -1) {
                        throw r.a();
                    }
                    this.g += v11;
                }
                v8 -= v9;
                arrayList0.add(arr_b2);
            }
            byte[] arr_b3 = new byte[v];
            System.arraycopy(arr_b, v2, arr_b3, 0, v7);
            for(Object object0: arrayList0) {
                System.arraycopy(((byte[])object0), 0, arr_b3, v7, ((byte[])object0).length);
                v7 += ((byte[])object0).length;
            }
            return arr_b3;
        }
        this.r(v3 - v1 - v2);
        throw r.a();
    }

    public final int i() {
        int v = this.d;
        if(this.b - v < 4) {
            this.p(4);
            v = this.d;
        }
        this.d = v + 4;
        return (this.a[v + 3] & 0xFF) << 24 | (this.a[v] & 0xFF | (this.a[v + 1] & 0xFF) << 8 | (this.a[v + 2] & 0xFF) << 16);
    }

    public final long j() {
        int v = this.d;
        if(this.b - v < 8) {
            this.p(8);
            v = this.d;
        }
        this.d = v + 8;
        return (((long)this.a[v + 7]) & 0xFFL) << 56 | (((long)this.a[v]) & 0xFFL | (((long)this.a[v + 1]) & 0xFFL) << 8 | (((long)this.a[v + 2]) & 0xFFL) << 16 | (((long)this.a[v + 3]) & 0xFFL) << 24 | (((long)this.a[v + 4]) & 0xFFL) << 0x20 | (((long)this.a[v + 5]) & 0xFFL) << 40 | (((long)this.a[v + 6]) & 0xFFL) << 0x30);
    }

    public final int k() {
        int v5;
        int v = this.d;
        int v1 = this.b;
        if(v1 != v) {
            byte[] arr_b = this.a;
            int v2 = arr_b[v];
            if(v2 >= 0) {
                this.d = v + 1;
                return v2;
            }
            if(v1 - (v + 1) >= 9) {
                int v3 = v + 2;
                int v4 = arr_b[v + 1] << 7 ^ v2;
                if(((long)v4) < 0L) {
                    v5 = (int)(0xFFFFFFFFFFFFFF80L ^ ((long)v4));
                    this.d = v3;
                    return v5;
                }
                int v6 = v + 3;
                int v7 = arr_b[v3] << 14 ^ v4;
                if(((long)v7) >= 0L) {
                    v5 = (int)(0x3F80L ^ ((long)v7));
                    v3 = v6;
                    this.d = v3;
                    return v5;
                }
                int v8 = v + 4;
                int v9 = v7 ^ arr_b[v6] << 21;
                if(((long)v9) < 0L) {
                    v5 = (int)(0xFFFFFFFFFFE03F80L ^ ((long)v9));
                    v3 = v8;
                    this.d = v3;
                    return v5;
                }
                v6 = v + 5;
                int v10 = arr_b[v8];
                int v11 = (int)(((long)(v9 ^ v10 << 28)) ^ 0xFE03F80L);
                if(v10 >= 0) {
                    v3 = v6;
                    this.d = v3;
                    return v11;
                }
                v8 = v + 6;
                if(arr_b[v6] >= 0) {
                    v3 = v8;
                    this.d = v3;
                    return v11;
                }
                v6 = v + 7;
                if(arr_b[v8] >= 0) {
                    v3 = v6;
                    this.d = v3;
                    return v11;
                }
                v8 = v + 8;
                if(arr_b[v6] >= 0) {
                    v3 = v8;
                    this.d = v3;
                    return v11;
                }
                v6 = v + 9;
                if(arr_b[v8] >= 0) {
                    v3 = v6;
                    this.d = v3;
                    return v11;
                }
                else if(arr_b[v6] >= 0) {
                    v3 = v + 10;
                    this.d = v3;
                    return v11;
                }
            }
        }
        return (int)this.m();
    }

    public final long l() {
        long v5;
        int v = this.d;
        int v1 = this.b;
        if(v1 != v) {
            byte[] arr_b = this.a;
            int v2 = arr_b[v];
            if(v2 >= 0) {
                this.d = v + 1;
                return (long)v2;
            }
            if(v1 - (v + 1) >= 9) {
                int v3 = v + 2;
                long v4 = (long)(arr_b[v + 1] << 7 ^ v2);
                if(v4 < 0L) {
                    v5 = 0xFFFFFFFFFFFFFF80L ^ v4;
                }
                else {
                    long v6 = v4 ^ ((long)(arr_b[v3] << 14));
                    if(v6 >= 0L) {
                        v3 = v + 3;
                        v5 = 0x3F80L ^ v6;
                    }
                    else {
                        v3 = v + 4;
                        v4 = v6 ^ ((long)(arr_b[v + 3] << 21));
                        if(v4 < 0L) {
                            v5 = 0xFFFFFFFFFFE03F80L ^ v4;
                        }
                        else {
                            v6 = v4 ^ ((long)arr_b[v3]) << 28;
                            if(v6 >= 0L) {
                                v3 = v + 5;
                                v5 = 0xFE03F80L ^ v6;
                            }
                            else {
                                v3 = v + 6;
                                v4 = v6 ^ ((long)arr_b[v + 5]) << 35;
                                if(v4 < 0L) {
                                    v5 = 0xFFFFFFF80FE03F80L ^ v4;
                                }
                                else {
                                    v6 = v4 ^ ((long)arr_b[v3]) << 42;
                                    if(v6 >= 0L) {
                                        v3 = v + 7;
                                        v5 = 0x3F80FE03F80L ^ v6;
                                    }
                                    else {
                                        v3 = v + 8;
                                        v4 = v6 ^ ((long)arr_b[v + 7]) << 49;
                                        if(v4 < 0L) {
                                            v5 = 0xFFFE03F80FE03F80L ^ v4;
                                        }
                                        else {
                                            long v7 = v4 ^ ((long)arr_b[v3]) << 56 ^ 0xFE03F80FE03F80L;
                                            if(v7 < 0L) {
                                                v3 = v + 10;
                                                if(((long)arr_b[v + 9]) < 0L) {
                                                    return this.m();
                                                }
                                            }
                                            else {
                                                v3 = v + 9;
                                            }
                                            v5 = v7;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                this.d = v3;
                return v5;
            }
        }
        return this.m();
    }

    public final long m() {
        long v = 0L;
        for(int v1 = 0; v1 < 0x40; v1 += 7) {
            if(this.d == this.b) {
                this.p(1);
            }
            int v2 = this.d;
            this.d = v2 + 1;
            int v3 = this.a[v2];
            v |= ((long)(v3 & 0x7F)) << v1;
            if((v3 & 0x80) == 0) {
                return v;
            }
        }
        throw new r("CodedInputStream encountered a malformed varint.");
    }

    public final int n() {
        if(this.d == this.b && !this.s(1)) {
            this.f = 0;
            return 0;
        }
        int v = this.k();
        this.f = v;
        if(v >>> 3 == 0) {
            throw new r("Protocol message contained an invalid tag (zero).");
        }
        return v;
    }

    public final void o() {
        int v = this.b + this.c;
        this.b = v;
        int v1 = this.g + v;
        int v2 = this.h;
        if(v1 > v2) {
            int v3 = v1 - v2;
            this.c = v3;
            this.b = v - v3;
            return;
        }
        this.c = 0;
    }

    public final void p(int v) {
        if(!this.s(v)) {
            throw r.a();
        }
    }

    public final boolean q(int v, f f0) {
        switch(v & 7) {
            case 0: {
                long v4 = this.l();
                f0.x(v);
                f0.y(v4);
                return true;
            }
            case 1: {
                long v5 = this.j();
                f0.x(v);
                f0.w(v5);
                return true;
            }
            default: {
                if((v & 7) != 2) {
                    switch(v & 7) {
                        case 3: {
                            f0.x(v);
                            do {
                                int v2 = this.n();
                            }
                            while(v2 != 0 && this.q(v2, f0));
                            int v3 = v >>> 3 << 3 | 4;
                            this.a(v3);
                            f0.x(v3);
                            return true;
                        }
                        case 4: {
                            return false;
                        }
                        default: {
                            if((v & 7) != 5) {
                                throw new r("Protocol message tag had invalid wire type.");
                            }
                            int v1 = this.i();
                            f0.x(v);
                            f0.v(v1);
                            return true;
                        }
                    }
                }
                u u0 = this.e();
                f0.x(v);
                f0.x(u0.size());
                f0.t(u0);
                return true;
            }
        }
    }

    public final void r(int v) {
        int v6;
        int v1 = this.b;
        int v2 = this.d;
        int v3 = v1 - v2;
        if(v <= v3 && v >= 0) {
            this.d = v2 + v;
            return;
        }
        if(v < 0) {
            throw new r("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int v4 = this.g;
        int v5 = this.h;
        if(v4 + v2 + v <= v5) {
            this.d = v1;
            this.p(1);
            while(true) {
                v6 = v - v3;
                int v7 = this.b;
                if(v6 <= v7) {
                    break;
                }
                v3 += v7;
                this.d = v7;
                this.p(1);
            }
            this.d = v6;
            return;
        }
        this.r(v5 - v4 - v2);
        throw r.a();
    }

    public final boolean s(int v) {
        int v1 = this.d;
        int v2 = this.b;
        if(v1 + v <= v2) {
            throw new IllegalStateException("refillBuffer() called when " + v + " bytes were already available in buffer");
        }
        if(this.g + v1 + v > this.h) {
            return false;
        }
        InputStream inputStream0 = this.e;
        if(inputStream0 != null) {
            byte[] arr_b = this.a;
            if(v1 > 0) {
                if(v2 > v1) {
                    System.arraycopy(arr_b, v1, arr_b, 0, v2 - v1);
                }
                this.g += v1;
                this.b -= v1;
                this.d = 0;
            }
            int v3 = inputStream0.read(arr_b, this.b, arr_b.length - this.b);
            if(v3 == 0 || v3 < -1 || v3 > arr_b.length) {
                throw new IllegalStateException("InputStream#read(byte[]) returned invalid result: " + v3 + "\nThe InputStream implementation is buggy.");
            }
            if(v3 > 0) {
                this.b += v3;
                if(this.g + v - 0x4000000 > 0) {
                    throw new r("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
                }
                this.o();
                return this.b < v ? this.s(v) : true;
            }
        }
        return false;
    }
}

