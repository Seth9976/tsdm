package com.google.protobuf;

import androidx.datastore.preferences.protobuf.k;
import java.io.InputStream;

public abstract class o {
    public int a;
    public k b;

    public abstract int A();

    public abstract long B();

    public abstract void a(int arg1);

    public static int b(int v) [...] // Inlined contents

    public static long c(long v) [...] // Inlined contents

    public abstract int d();

    public abstract boolean e();

    public static l f(byte[] arr_b, int v, int v1, boolean z) {
        l l0 = new l(arr_b, v, v1, z);
        try {
            l0.i(v1);
            return l0;
        }
        catch(S s0) {
            throw new IllegalArgumentException(s0);
        }
    }

    public static o g(InputStream inputStream0) {
        return inputStream0 == null ? o.f(P.b, 0, P.b.length, false) : new m(inputStream0);
    }

    public abstract void h(int arg1);

    public abstract int i(int arg1);

    public abstract boolean j();

    public abstract i k();

    public abstract double l();

    public abstract int m();

    public abstract int n();

    public abstract long o();

    public abstract float p();

    public abstract int q();

    public abstract long r();

    public static int s(InputStream inputStream0, int v) {
        if((v & 0x80) == 0) {
            return v;
        }
        int v1 = v & 0x7F;
        int v2;
        for(v2 = 7; v2 < 0x20; v2 += 7) {
            int v3 = inputStream0.read();
            if(v3 == -1) {
                throw S.g();
            }
            v1 |= (v3 & 0x7F) << v2;
            if((v3 & 0x80) == 0) {
                return v1;
            }
        }
        while(v2 < 0x40) {
            int v4 = inputStream0.read();
            if(v4 == -1) {
                throw S.g();
            }
            if((v4 & 0x80) == 0) {
                return v1;
            }
            v2 += 7;
        }
        throw S.d();
    }

    public abstract int t();

    public abstract long u();

    public abstract int v();

    public abstract long w();

    public abstract String x();

    public abstract String y();

    public abstract int z();
}

