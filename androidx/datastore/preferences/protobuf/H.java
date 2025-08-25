package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

public final class h extends j {
    public final byte[] c;
    public int d;
    public int e;
    public int f;
    public final int g;
    public int h;
    public int i;

    public h(byte[] arr_b, int v, int v1, boolean z) {
        this.i = 0x7FFFFFFF;
        this.c = arr_b;
        this.d = v1 + v;
        this.f = v;
        this.g = v;
    }

    public final long A() {
        int v = this.f;
        if(this.d - v < 8) {
            throw A.e();
        }
        this.f = v + 8;
        return (((long)this.c[v + 7]) & 0xFFL) << 56 | (((long)this.c[v]) & 0xFFL | (((long)this.c[v + 1]) & 0xFFL) << 8 | (((long)this.c[v + 2]) & 0xFFL) << 16 | (((long)this.c[v + 3]) & 0xFFL) << 24 | (((long)this.c[v + 4]) & 0xFFL) << 0x20 | (((long)this.c[v + 5]) & 0xFFL) << 40 | (((long)this.c[v + 6]) & 0xFFL) << 0x30);
    }

    public final int B() {
        int v5;
        int v = this.f;
        int v1 = this.d;
        if(v1 != v) {
            byte[] arr_b = this.c;
            int v2 = arr_b[v];
            if(v2 >= 0) {
                this.f = v + 1;
                return v2;
            }
            if(v1 - (v + 1) >= 9) {
                int v3 = v + 2;
                int v4 = arr_b[v + 1] << 7 ^ v2;
                if(v4 < 0) {
                    v5 = v4 ^ 0xFFFFFF80;
                    this.f = v3;
                    return v5;
                }
                int v6 = v + 3;
                int v7 = arr_b[v3] << 14 ^ v4;
                if(v7 >= 0) {
                    v5 = v7 ^ 0x3F80;
                    v3 = v6;
                    this.f = v3;
                    return v5;
                }
                int v8 = v + 4;
                int v9 = v7 ^ arr_b[v6] << 21;
                if(v9 < 0) {
                    v5 = 0xFFE03F80 ^ v9;
                    v3 = v8;
                    this.f = v3;
                    return v5;
                }
                v6 = v + 5;
                int v10 = arr_b[v8];
                int v11 = v9 ^ v10 << 28 ^ 0xFE03F80;
                if(v10 >= 0) {
                    v3 = v6;
                    this.f = v3;
                    return v11;
                }
                v8 = v + 6;
                if(arr_b[v6] >= 0) {
                    v3 = v8;
                    this.f = v3;
                    return v11;
                }
                v6 = v + 7;
                if(arr_b[v8] >= 0) {
                    v3 = v6;
                    this.f = v3;
                    return v11;
                }
                v8 = v + 8;
                if(arr_b[v6] >= 0) {
                    v3 = v8;
                    this.f = v3;
                    return v11;
                }
                v6 = v + 9;
                if(arr_b[v8] >= 0) {
                    v3 = v6;
                    this.f = v3;
                    return v11;
                }
                else if(arr_b[v6] >= 0) {
                    v3 = v + 10;
                    this.f = v3;
                    return v11;
                }
            }
        }
        return (int)this.D();
    }

    public final long C() {
        long v13;
        long v11;
        long v9;
        long v5;
        int v = this.f;
        int v1 = this.d;
        if(v1 != v) {
            byte[] arr_b = this.c;
            int v2 = arr_b[v];
            if(v2 >= 0) {
                this.f = v + 1;
                return (long)v2;
            }
            if(v1 - (v + 1) >= 9) {
                int v3 = v + 2;
                int v4 = arr_b[v + 1] << 7 ^ v2;
                if(v4 < 0) {
                    v5 = (long)(v4 ^ 0xFFFFFF80);
                    this.f = v3;
                    return v5;
                }
                int v6 = arr_b[v3] << 14 ^ v4;
                if(v6 >= 0) {
                    v5 = (long)(v6 ^ 0x3F80);
                    v3 = v + 3;
                    this.f = v3;
                    return v5;
                }
                int v7 = v + 4;
                int v8 = v6 ^ arr_b[v + 3] << 21;
                if(v8 < 0) {
                    v9 = (long)(0xFFE03F80 ^ v8);
                    v3 = v7;
                    this.f = v3;
                    return v9;
                }
                v3 = v + 5;
                long v10 = ((long)v8) ^ ((long)arr_b[v7]) << 28;
                if(v10 >= 0L) {
                    v11 = 0xFE03F80L;
                    v5 = v11 ^ v10;
                    this.f = v3;
                    return v5;
                }
                v7 = v + 6;
                long v12 = v10 ^ ((long)arr_b[v3]) << 35;
                if(v12 < 0L) {
                    v13 = 0xFFFFFFF80FE03F80L;
                    v9 = v13 ^ v12;
                    v3 = v7;
                    this.f = v3;
                    return v9;
                }
                v3 = v + 7;
                v10 = v12 ^ ((long)arr_b[v7]) << 42;
                if(v10 >= 0L) {
                    v11 = 0x3F80FE03F80L;
                    v5 = v11 ^ v10;
                    this.f = v3;
                    return v5;
                }
                v7 = v + 8;
                v12 = v10 ^ ((long)arr_b[v3]) << 49;
                if(v12 < 0L) {
                    v13 = 0xFFFE03F80FE03F80L;
                    v9 = v13 ^ v12;
                    v3 = v7;
                    this.f = v3;
                    return v9;
                }
                v3 = v + 9;
                long v14 = v12 ^ ((long)arr_b[v7]) << 56 ^ 0xFE03F80FE03F80L;
                boolean z = false;
                if(v14 >= 0L) {
                    z = true;
                }
                else if(((long)arr_b[v3]) >= 0L) {
                    z = true;
                    v3 = v + 10;
                }
                if(z) {
                    this.f = v3;
                    return v14;
                }
            }
        }
        return this.D();
    }

    public final long D() {
        long v = 0L;
        for(int v1 = 0; v1 < 0x40; v1 += 7) {
            int v2 = this.f;
            if(v2 == this.d) {
                throw A.e();
            }
            this.f = v2 + 1;
            int v3 = this.c[v2];
            v |= ((long)(v3 & 0x7F)) << v1;
            if((v3 & 0x80) == 0) {
                return v;
            }
        }
        throw A.c();
    }

    public final void E() {
        int v = this.d + this.e;
        this.d = v;
        int v1 = v - this.g;
        int v2 = this.i;
        if(v1 > v2) {
            int v3 = v1 - v2;
            this.e = v3;
            this.d = v - v3;
            return;
        }
        this.e = 0;
    }

    public final void F(int v) {
        if(v >= 0) {
            int v1 = this.f;
            if(v <= this.d - v1) {
                this.f = v1 + v;
                return;
            }
        }
        throw v >= 0 ? A.e() : A.d();
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final void a(int v) {
        if(this.h != v) {
            throw new A("Protocol message end-group tag did not match expected tag.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final int b() {
        return this.f - this.g;
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final boolean c() {
        return this.f == this.d;
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final void d(int v) {
        this.i = v;
        this.E();
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final int e(int v) {
        if(v < 0) {
            throw A.d();
        }
        int v1 = this.b() + v;
        if(v1 < 0) {
            throw new A("Failed to parse the message.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
        }
        int v2 = this.i;
        if(v1 > v2) {
            throw A.e();
        }
        this.i = v1;
        this.E();
        return v2;
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final boolean f() {
        return this.C() != 0L;
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final g g() {
        int v = this.B();
        byte[] arr_b = this.c;
        if(v > 0) {
            int v1 = this.f;
            if(v <= this.d - v1) {
                g g0 = g.l(arr_b, v1, v);
                this.f += v;
                return g0;
            }
        }
        if(v == 0) {
            return g.k;
        }
        if(v > 0) {
            int v2 = this.f;
            if(v <= this.d - v2) {
                int v3 = v + v2;
                this.f = v3;
                return new g(Arrays.copyOfRange(arr_b, v2, v3));
            }
        }
        throw v > 0 ? A.e() : A.d();
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final double h() {
        return Double.longBitsToDouble(this.A());
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final int i() {
        return this.B();
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final int j() {
        return this.z();
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final long k() {
        return this.A();
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final float l() {
        return Float.intBitsToFloat(this.z());
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final int m() {
        return this.B();
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final long n() {
        return this.C();
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final int o() {
        return this.z();
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final long p() {
        return this.A();
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final int q() {
        int v = this.B();
        return -(v & 1) ^ v >>> 1;
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final long r() {
        long v = this.C();
        return -(v & 1L) ^ v >>> 1;
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final String s() {
        int v = this.B();
        if(v > 0) {
            int v1 = this.f;
            if(v <= this.d - v1) {
                String s = new String(this.c, v1, v, y.a);
                this.f += v;
                return s;
            }
        }
        if(v != 0) {
            throw v >= 0 ? A.e() : A.d();
        }
        return "";
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final String t() {
        int v = this.B();
        if(v > 0) {
            int v1 = this.f;
            if(v <= this.d - v1) {
                String s = m0.a.r(this.c, v1, v);
                this.f += v;
                return s;
            }
        }
        if(v != 0) {
            throw v > 0 ? A.e() : A.d();
        }
        return "";
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final int u() {
        if(this.c()) {
            this.h = 0;
            return 0;
        }
        int v = this.B();
        this.h = v;
        if(v >>> 3 == 0) {
            throw new A("Protocol message contained an invalid tag (zero).");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
        }
        return v;
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final int v() {
        return this.B();
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final long w() {
        return this.C();
    }

    @Override  // androidx.datastore.preferences.protobuf.j
    public final boolean x(int v) {
        int v1 = 0;
        switch(v & 7) {
            case 0: {
                byte[] arr_b = this.c;
                if(this.d - this.f >= 10) {
                    while(v1 < 10) {
                        int v2 = this.f;
                        this.f = v2 + 1;
                        if(arr_b[v2] >= 0) {
                            return true;
                        }
                        ++v1;
                    }
                    throw A.c();
                }
                while(v1 < 10) {
                    int v3 = this.f;
                    if(v3 == this.d) {
                        throw A.e();
                    }
                    this.f = v3 + 1;
                    if(arr_b[v3] >= 0) {
                        return true;
                    }
                    ++v1;
                }
                throw A.c();
            }
            case 1: {
                this.F(8);
                return true;
            }
            default: {
                if((v & 7) != 2) {
                    switch(v & 7) {
                        case 3: {
                            this.y();
                            this.a(v >>> 3 << 3 | 4);
                            return true;
                        }
                        case 4: {
                            return false;
                        }
                        default: {
                            if((v & 7) != 5) {
                                throw A.b();
                            }
                            this.F(4);
                            return true;
                        }
                    }
                }
                this.F(this.B());
                return true;
            }
        }
    }

    public final int z() {
        int v = this.f;
        if(this.d - v < 4) {
            throw A.e();
        }
        this.f = v + 4;
        return (this.c[v + 3] & 0xFF) << 24 | (this.c[v] & 0xFF | (this.c[v + 1] & 0xFF) << 8 | (this.c[v + 2] & 0xFF) << 16);
    }
}

