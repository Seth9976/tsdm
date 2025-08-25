package X2;

import C2.X;
import Y2.a;
import s3.h;
import z1.i;

public final class s extends b {
    public final transient byte[][] m;
    public final transient int[] n;

    public s(byte[][] arr2_b, int[] arr_v) {
        super(b.l.i);
        this.m = arr2_b;
        this.n = arr_v;
    }

    @Override  // X2.b
    public final int b() {
        return this.n[this.m.length - 1];
    }

    @Override  // X2.b
    public final String c() {
        return new b(this.p()).c();
    }

    @Override  // X2.b
    public final int d(byte[] arr_b, int v) {
        i.e(arr_b, "other");
        return new b(this.p()).d(arr_b, v);
    }

    // 去混淆评级： 低(30)
    @Override  // X2.b
    public final boolean equals(Object object0) {
        return object0 == this || object0 instanceof b && ((b)object0).b() == this.b() && this.k(0, ((b)object0), this.b());
    }

    @Override  // X2.b
    public final byte[] f() {
        return this.p();
    }

    @Override  // X2.b
    public final byte g(int v) {
        h.c(this.n[this.m.length - 1], v, 1L);
        int v1 = a.e(this, v);
        return v1 == 0 ? this.m[0][v + this.n[this.m.length]] : this.m[v1][v - this.n[v1 - 1] + this.n[this.m.length + v1]];
    }

    @Override  // X2.b
    public final int h(byte[] arr_b) {
        i.e(arr_b, "other");
        return new b(this.p()).h(arr_b);
    }

    @Override  // X2.b
    public final int hashCode() {
        int v = this.j;
        if(v != 0) {
            return v;
        }
        byte[][] arr2_b = this.m;
        int v1 = 0;
        int v3 = 1;
        for(int v2 = 0; v1 < arr2_b.length; v2 = v5) {
            int v4 = this.n[arr2_b.length + v1];
            int v5 = this.n[v1];
            byte[] arr_b = arr2_b[v1];
            int v6 = v5 - v2 + v4;
            while(v4 < v6) {
                v3 = v3 * 0x1F + arr_b[v4];
                ++v4;
            }
            ++v1;
        }
        this.j = v3;
        return v3;
    }

    @Override  // X2.b
    public final boolean j(int v, int v1, int v2, byte[] arr_b) {
        i.e(arr_b, "other");
        if(v >= 0 && v <= this.b() - v2 && v1 >= 0 && v1 <= arr_b.length - v2) {
            int v3 = v2 + v;
            for(int v4 = a.e(this, v); v < v3; ++v4) {
                int v5 = v4 == 0 ? 0 : this.n[v4 - 1];
                int v6 = Math.min(v3, this.n[v4]) - v;
                if(!h.b(v - v5 + this.n[this.m.length + v4], v1, v6, this.m[v4], arr_b)) {
                    return false;
                }
                v1 += v6;
                v += v6;
            }
            return true;
        }
        return false;
    }

    @Override  // X2.b
    public final boolean k(int v, b b0, int v1) {
        i.e(b0, "other");
        if(v >= 0 && v <= this.b() - v1) {
            int v2 = v1 + v;
            int v3 = a.e(this, v);
            int v4 = 0;
            while(v < v2) {
                int v5 = v3 == 0 ? 0 : this.n[v3 - 1];
                int v6 = Math.min(v2, this.n[v3]) - v;
                if(!b0.j(v4, v - v5 + this.n[this.m.length + v3], v6, this.m[v3])) {
                    return false;
                }
                v4 += v6;
                v += v6;
                ++v3;
            }
            return true;
        }
        return false;
    }

    @Override  // X2.b
    public final b l(int v, int v1) {
        if(v1 == 0xB669FD2E) {
            v1 = this.b();
        }
        if(v < 0) {
            throw new IllegalArgumentException(("beginIndex=" + v + " < 0").toString());
        }
        if(v1 <= this.b()) {
            int v2 = v1 - v;
            if(v2 < 0) {
                throw new IllegalArgumentException(("endIndex=" + v1 + " < beginIndex=" + v).toString());
            }
            if(v == 0 && v1 == this.b()) {
                return this;
            }
            if(v == v1) {
                return b.l;
            }
            int v3 = a.e(this, v);
            int v4 = a.e(this, v1 - 1);
            byte[][] arr2_b = this.m;
            byte[][] arr2_b1 = (byte[][])n1.i.E(arr2_b, v3, v4 + 1);
            int[] arr_v = new int[arr2_b1.length * 2];
            int v5 = 0;
            int[] arr_v1 = this.n;
            if(v3 <= v4) {
                int v6 = v3;
                for(int v7 = 0; true; ++v7) {
                    arr_v[v7] = Math.min(arr_v1[v6] - v, v2);
                    arr_v[v7 + arr2_b1.length] = arr_v1[arr2_b.length + v6];
                    if(v6 == v4) {
                        break;
                    }
                    ++v6;
                }
            }
            if(v3 != 0) {
                v5 = arr_v1[v3 - 1];
            }
            arr_v[arr2_b1.length] = v - v5 + arr_v[arr2_b1.length];
            return new s(arr2_b1, arr_v);
        }
        StringBuilder stringBuilder0 = X.j("endIndex=", v1, " > length(");
        stringBuilder0.append(this.b());
        stringBuilder0.append(')');
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    @Override  // X2.b
    public final void o(X2.a a0, int v) {
        i.e(a0, "buffer");
        int v1 = a.e(this, 0);
        int v2 = 0;
        while(v2 < v) {
            int v3 = v1 == 0 ? 0 : this.n[v1 - 1];
            int v4 = Math.min(v, this.n[v1]) - v2;
            int v5 = v2 - v3 + this.n[this.m.length + v1];
            q q0 = new q(this.m[v1], v5, v5 + v4, true);
            q q1 = a0.i;
            if(q1 == null) {
                q0.g = q0;
                q0.f = q0;
                a0.i = q0;
            }
            else {
                q q2 = q1.g;
                i.b(q2);
                q2.b(q0);
            }
            v2 += v4;
            ++v1;
        }
        a0.j += (long)v;
    }

    public final byte[] p() {
        byte[] arr_b = new byte[this.b()];
        byte[][] arr2_b = this.m;
        int v = 0;
        int v2 = 0;
        for(int v1 = 0; v < arr2_b.length; v1 = v4) {
            int v3 = this.n[arr2_b.length + v];
            int v4 = this.n[v];
            int v5 = v4 - v1;
            n1.i.A(v2, v3, v3 + v5, arr2_b[v], arr_b);
            v2 += v5;
            ++v;
        }
        return arr_b;
    }

    @Override  // X2.b
    public final String toString() {
        return new b(this.p()).toString();
    }
}

