package com.google.protobuf;

import java.util.Arrays;

public final class l extends o {
    public final byte[] c;
    public int d;
    public int e;
    public int f;
    public final int g;
    public int h;
    public int i;

    public l(byte[] arr_b, int v, int v1, boolean z) {
        this.i = 0x7FFFFFFF;
        this.c = arr_b;
        this.d = v1 + v;
        this.f = v;
        this.g = v;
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
        int v = this.f;
        if(this.d - v < 4) {
            throw S.g();
        }
        this.f = v + 4;
        return (this.c[v + 3] & 0xFF) << 24 | (this.c[v] & 0xFF | (this.c[v + 1] & 0xFF) << 8 | (this.c[v + 2] & 0xFF) << 16);
    }

    public final long D() {
        int v = this.f;
        if(this.d - v < 8) {
            throw S.g();
        }
        this.f = v + 8;
        return (((long)this.c[v + 7]) & 0xFFL) << 56 | (((long)this.c[v]) & 0xFFL | (((long)this.c[v + 1]) & 0xFFL) << 8 | (((long)this.c[v + 2]) & 0xFFL) << 16 | (((long)this.c[v + 3]) & 0xFFL) << 24 | (((long)this.c[v + 4]) & 0xFFL) << 0x20 | (((long)this.c[v + 5]) & 0xFFL) << 40 | (((long)this.c[v + 6]) & 0xFFL) << 0x30);
    }

    public final int E() {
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
        return (int)this.G();
    }

    public final long F() {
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
        return this.G();
    }

    public final long G() {
        long v = 0L;
        for(int v1 = 0; v1 < 0x40; v1 += 7) {
            int v2 = this.f;
            if(v2 == this.d) {
                throw S.g();
            }
            this.f = v2 + 1;
            int v3 = this.c[v2];
            v |= ((long)(v3 & 0x7F)) << v1;
            if((v3 & 0x80) == 0) {
                return v;
            }
        }
        throw S.d();
    }

    public final void H() {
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

    @Override  // com.google.protobuf.o
    public final void a(int v) {
        if(this.h != v) {
            throw new S("Protocol message end-group tag did not match expected tag.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
        }
    }

    @Override  // com.google.protobuf.o
    public final int d() {
        return this.f - this.g;
    }

    @Override  // com.google.protobuf.o
    public final boolean e() {
        return this.f == this.d;
    }

    @Override  // com.google.protobuf.o
    public final void h(int v) {
        this.i = v;
        this.H();
    }

    @Override  // com.google.protobuf.o
    public final int i(int v) {
        if(v < 0) {
            throw S.e();
        }
        int v1 = this.d() + v;
        if(v1 < 0) {
            throw S.f();
        }
        int v2 = this.i;
        if(v1 > v2) {
            throw S.g();
        }
        this.i = v1;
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
        byte[] arr_b = this.c;
        if(v > 0) {
            int v1 = this.f;
            if(v <= this.d - v1) {
                i i0 = k.l(arr_b, v1, v);
                this.f += v;
                return i0;
            }
        }
        if(v == 0) {
            return k.j;
        }
        if(v > 0) {
            int v2 = this.f;
            if(v <= this.d - v2) {
                int v3 = v + v2;
                this.f = v3;
                return new i(Arrays.copyOfRange(arr_b, v2, v3));
            }
        }
        throw v > 0 ? S.g() : S.e();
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
            int v1 = this.f;
            if(v <= this.d - v1) {
                String s = new String(this.c, v1, v, P.a);
                this.f += v;
                return s;
            }
        }
        if(v != 0) {
            throw v >= 0 ? S.g() : S.e();
        }
        return "";
    }

    @Override  // com.google.protobuf.o
    public final String y() {
        int v = this.E();
        if(v > 0) {
            int v1 = this.f;
            if(v <= this.d - v1) {
                String s = G0.a.a(this.c, v1, v);
                this.f += v;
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
            this.h = 0;
            return 0;
        }
        int v = this.E();
        this.h = v;
        if(v >>> 3 == 0) {
            throw S.a();
        }
        return v;
    }
}

