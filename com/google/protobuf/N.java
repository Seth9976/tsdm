package com.google.protobuf;

import java.nio.ByteBuffer;

public final class n extends o {
    public final ByteBuffer c;
    public final long d;
    public long e;
    public long f;
    public final long g;
    public int h;
    public int i;
    public int j;

    public n(ByteBuffer byteBuffer0, boolean z) {
        this.j = 0x7FFFFFFF;
        this.c = byteBuffer0;
        long v = E0.c.i(E0.g, byteBuffer0);
        this.d = v;
        this.e = ((long)byteBuffer0.limit()) + v;
        long v1 = v + ((long)byteBuffer0.position());
        this.f = v1;
        this.g = v1;
    }

    @Override  // com.google.protobuf.o
    public final int A() {
        return this.E();
    }

    @Override  // com.google.protobuf.o
    public final long B() {
        return this.F();
    }

    public final int C() {
        long v = this.f;
        if(this.e - v < 4L) {
            throw S.g();
        }
        this.f = v + 4L;
        int v1 = E0.c.e(v);
        int v2 = E0.c.e(v + 1L);
        int v3 = E0.c.e(v + 2L);
        return (E0.c.e(v + 3L) & 0xFF) << 24 | (v1 & 0xFF | (v2 & 0xFF) << 8 | (v3 & 0xFF) << 16);
    }

    public final long D() {
        long v = this.f;
        if(this.e - v < 8L) {
            throw S.g();
        }
        this.f = v + 8L;
        long v1 = ((long)E0.c.e(v)) & 0xFFL | (((long)E0.c.e(v + 1L)) & 0xFFL) << 8 | (((long)E0.c.e(v + 2L)) & 0xFFL) << 16 | (((long)E0.c.e(v + 3L)) & 0xFFL) << 24 | (((long)E0.c.e(v + 4L)) & 0xFFL) << 0x20 | (((long)E0.c.e(v + 5L)) & 0xFFL) << 40 | (((long)E0.c.e(v + 6L)) & 0xFFL) << 0x30;
        return (((long)E0.c.e(v + 7L)) & 0xFFL) << 56 | v1;
    }

    public final int E() {
        int v4;
        long v = this.f;
        if(this.e != v) {
            D0 d00 = E0.c;
            int v1 = d00.e(v);
            if(v1 >= 0) {
                this.f = v + 1L;
                return v1;
            }
            if(this.e - (v + 1L) >= 9L) {
                long v2 = v + 2L;
                int v3 = d00.e(v + 1L) << 7 ^ v1;
                if(v3 < 0) {
                    v4 = v3 ^ 0xFFFFFF80;
                    this.f = v2;
                    return v4;
                }
                long v5 = v + 3L;
                int v6 = v3 ^ d00.e(v2) << 14;
                if(v6 >= 0) {
                    v4 = v6 ^ 0x3F80;
                    v2 = v5;
                    this.f = v2;
                    return v4;
                }
                long v7 = v + 4L;
                int v8 = v6 ^ d00.e(v5) << 21;
                if(v8 < 0) {
                    v4 = 0xFFE03F80 ^ v8;
                    v2 = v7;
                    this.f = v2;
                    return v4;
                }
                v5 = v + 5L;
                int v9 = d00.e(v7);
                int v10 = v8 ^ v9 << 28 ^ 0xFE03F80;
                if(v9 >= 0) {
                    v2 = v5;
                    this.f = v2;
                    return v10;
                }
                v7 = v + 6L;
                if(d00.e(v5) >= 0) {
                    v2 = v7;
                    this.f = v2;
                    return v10;
                }
                v5 = v + 7L;
                if(d00.e(v7) >= 0) {
                    v2 = v5;
                    this.f = v2;
                    return v10;
                }
                v7 = v + 8L;
                if(d00.e(v5) >= 0) {
                    v2 = v7;
                    this.f = v2;
                    return v10;
                }
                if(d00.e(v7) >= 0) {
                    v2 = v + 9L;
                    this.f = v2;
                    return v10;
                }
                else if(d00.e(v + 9L) >= 0) {
                    v2 = v + 10L;
                    this.f = v2;
                    return v10;
                }
            }
        }
        return (int)this.G();
    }

    public final long F() {
        long v12;
        long v9;
        long v4;
        long v = this.f;
        if(this.e != v) {
            D0 d00 = E0.c;
            int v1 = d00.e(v);
            if(v1 >= 0) {
                this.f = v + 1L;
                return (long)v1;
            }
            if(this.e - (v + 1L) >= 9L) {
                long v2 = v + 2L;
                int v3 = d00.e(v + 1L) << 7 ^ v1;
                if(v3 < 0) {
                    v4 = (long)(v3 ^ 0xFFFFFF80);
                    this.f = v2;
                    return v4;
                }
                long v5 = v + 3L;
                int v6 = v3 ^ d00.e(v2) << 14;
                if(v6 >= 0) {
                    v4 = (long)(v6 ^ 0x3F80);
                    v2 = v5;
                    this.f = v2;
                    return v4;
                }
                int v7 = v6 ^ d00.e(v5) << 21;
                if(v7 < 0) {
                    v4 = (long)(0xFFE03F80 ^ v7);
                    v2 = v + 4L;
                    this.f = v2;
                    return v4;
                }
                v5 = v + 5L;
                long v8 = ((long)v7) ^ ((long)d00.e(v + 4L)) << 28;
                if(v8 >= 0L) {
                    v9 = 0xFE03F80L;
                    v4 = v9 ^ v8;
                    v2 = v5;
                    this.f = v2;
                    return v4;
                }
                long v10 = v + 6L;
                long v11 = v8 ^ ((long)d00.e(v5)) << 35;
                if(v11 < 0L) {
                    v12 = 0xFFFFFFF80FE03F80L;
                    v4 = v12 ^ v11;
                    v2 = v10;
                    this.f = v2;
                    return v4;
                }
                v5 = v + 7L;
                v8 = v11 ^ ((long)d00.e(v10)) << 42;
                if(v8 >= 0L) {
                    v9 = 0x3F80FE03F80L;
                    v4 = v9 ^ v8;
                    v2 = v5;
                    this.f = v2;
                    return v4;
                }
                v10 = v + 8L;
                v11 = v8 ^ ((long)d00.e(v5)) << 49;
                if(v11 < 0L) {
                    v12 = 0xFFFE03F80FE03F80L;
                    v4 = v12 ^ v11;
                    v2 = v10;
                    this.f = v2;
                    return v4;
                }
                long v13 = v11 ^ ((long)d00.e(v10)) << 56 ^ 0xFE03F80FE03F80L;
                if(v13 >= 0L) {
                    v2 = v + 9L;
                    this.f = v2;
                    return v13;
                }
                else if(((long)d00.e(v + 9L)) >= 0L) {
                    v2 = v + 10L;
                    this.f = v2;
                    return v13;
                }
            }
        }
        return this.G();
    }

    public final long G() {
        long v = 0L;
        for(int v1 = 0; v1 < 0x40; v1 += 7) {
            long v2 = this.f;
            if(v2 == this.e) {
                throw S.g();
            }
            this.f = v2 + 1L;
            int v3 = E0.c.e(v2);
            v |= ((long)(v3 & 0x7F)) << v1;
            if((v3 & 0x80) == 0) {
                return v;
            }
        }
        throw S.d();
    }

    public final void H() {
        long v = this.e + ((long)this.h);
        this.e = v;
        int v1 = (int)(v - this.g);
        int v2 = this.j;
        if(v1 > v2) {
            int v3 = v1 - v2;
            this.h = v3;
            this.e = v - ((long)v3);
            return;
        }
        this.h = 0;
    }

    @Override  // com.google.protobuf.o
    public final void a(int v) {
        if(this.i != v) {
            throw new S("Protocol message end-group tag did not match expected tag.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
        }
    }

    @Override  // com.google.protobuf.o
    public final int d() {
        return (int)(this.f - this.g);
    }

    @Override  // com.google.protobuf.o
    public final boolean e() {
        return this.f == this.e;
    }

    @Override  // com.google.protobuf.o
    public final void h(int v) {
        this.j = v;
        this.H();
    }

    @Override  // com.google.protobuf.o
    public final int i(int v) {
        if(v < 0) {
            throw S.e();
        }
        int v1 = this.d() + v;
        int v2 = this.j;
        if(v1 > v2) {
            throw S.g();
        }
        this.j = v1;
        this.H();
        return v2;
    }

    @Override  // com.google.protobuf.o
    public final boolean j() {
        return this.F() != 0L;
    }

    @Override  // com.google.protobuf.o
    public final i k() {
        int v = this.E();
        if(v > 0) {
            long v1 = this.f;
            if(v <= ((int)(this.e - v1))) {
                byte[] arr_b = new byte[v];
                E0.c.c(v1, arr_b, ((long)v));
                this.f += (long)v;
                return new i(arr_b);
            }
        }
        if(v != 0) {
            throw v >= 0 ? S.g() : S.e();
        }
        return k.j;
    }

    @Override  // com.google.protobuf.o
    public final double l() {
        return Double.longBitsToDouble(this.D());
    }

    @Override  // com.google.protobuf.o
    public final int m() {
        return this.E();
    }

    @Override  // com.google.protobuf.o
    public final int n() {
        return this.C();
    }

    @Override  // com.google.protobuf.o
    public final long o() {
        return this.D();
    }

    @Override  // com.google.protobuf.o
    public final float p() {
        return Float.intBitsToFloat(this.C());
    }

    @Override  // com.google.protobuf.o
    public final int q() {
        return this.E();
    }

    @Override  // com.google.protobuf.o
    public final long r() {
        return this.F();
    }

    @Override  // com.google.protobuf.o
    public final int t() {
        return this.C();
    }

    @Override  // com.google.protobuf.o
    public final long u() {
        return this.D();
    }

    @Override  // com.google.protobuf.o
    public final int v() {
        return o.b(this.E());
    }

    @Override  // com.google.protobuf.o
    public final long w() {
        return o.c(this.F());
    }

    @Override  // com.google.protobuf.o
    public final String x() {
        int v = this.E();
        if(v > 0) {
            long v1 = this.f;
            if(v <= ((int)(this.e - v1))) {
                byte[] arr_b = new byte[v];
                E0.c.c(v1, arr_b, ((long)v));
                this.f += (long)v;
                return new String(arr_b, P.a);
            }
        }
        if(v != 0) {
            throw v >= 0 ? S.g() : S.e();
        }
        return "";
    }

    @Override  // com.google.protobuf.o
    public final String y() {
        String s;
        int v = this.E();
        if(v > 0) {
            long v1 = this.f;
            if(v <= ((int)(this.e - v1))) {
                int v2 = (int)(v1 - this.d);
                j j0 = G0.a;
                j0.getClass();
                ByteBuffer byteBuffer0 = this.c;
                if(byteBuffer0.hasArray()) {
                    int v3 = byteBuffer0.arrayOffset();
                    s = j0.a(byteBuffer0.array(), v3 + v2, v);
                }
                else {
                    s = byteBuffer0.isDirect() ? j.b(v2, byteBuffer0, v) : j.b(v2, byteBuffer0, v);
                }
                this.f += (long)v;
                return s;
            }
        }
        if(v != 0) {
            throw v > 0 ? S.g() : S.e();
        }
        return "";
    }

    @Override  // com.google.protobuf.o
    public final int z() {
        if(this.e()) {
            this.i = 0;
            return 0;
        }
        int v = this.E();
        this.i = v;
        if(v >>> 3 == 0) {
            throw S.a();
        }
        return v;
    }
}

