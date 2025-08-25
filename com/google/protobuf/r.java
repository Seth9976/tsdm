package com.google.protobuf;

import androidx.datastore.preferences.protobuf.l;
import b.a;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class r extends a {
    public b0 f;
    public static final Logger g;
    public static final boolean h;

    static {
        r.g = Logger.getLogger(r.class.getName());
        r.h = E0.e;
    }

    public static int A0(long v) {
        int v1;
        if((0xFFFFFFFFFFFFFF80L & v) == 0L) {
            return 1;
        }
        if(v < 0L) {
            return 10;
        }
        if((0xFFFFFFF800000000L & v) == 0L) {
            v1 = 2;
        }
        else {
            v >>>= 28;
            v1 = 6;
        }
        if((0xFFFFFFFFFFE00000L & v) != 0L) {
            v1 += 2;
            v >>>= 14;
        }
        return (v & 0xFFFFFFFFFFFFC000L) == 0L ? v1 : v1 + 1;
    }

    public final void B0(String s, F0 f00) {
        r.g.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", f00);
        byte[] arr_b = s.getBytes(P.a);
        try {
            this.P0(arr_b.length);
            this.p0(arr_b, 0, arr_b.length);
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
            throw new l(indexOutOfBoundsException0);
        }
    }

    public abstract void C0(byte arg1);

    public abstract void D0(int arg1, boolean arg2);

    public abstract void E0(int arg1, k arg2);

    public abstract void F0(int arg1, int arg2);

    public abstract void G0(int arg1);

    public abstract void H0(int arg1, long arg2);

    public abstract void I0(long arg1);

    public abstract void J0(int arg1, int arg2);

    public abstract void K0(int arg1);

    public abstract void L0(int arg1, h0 arg2, t0 arg3);

    public abstract void M0(int arg1, String arg2);

    public abstract void N0(int arg1, int arg2);

    public abstract void O0(int arg1, int arg2);

    public abstract void P0(int arg1);

    public abstract void Q0(int arg1, long arg2);

    public abstract void R0(long arg1);

    public static int q0(int v, k k0) {
        return r.r0(k0) + r.x0(v);
    }

    public static int r0(k k0) {
        int v = k0.size();
        return r.z0(v) + v;
    }

    public static int s0(int v) {
        return r.x0(v) + 4;
    }

    public static int t0(int v) {
        return r.x0(v) + 8;
    }

    public static int u0(int v, h0 h00, t0 t00) {
        return ((c)h00).getSerializedSize(t00) + r.x0(v) * 2;
    }

    public static int v0(int v) {
        return v < 0 ? 10 : r.z0(v);
    }

    public static int w0(String s) {
        int v;
        try {
            v = G0.c(s);
            return r.z0(v) + v;
        }
        catch(F0 unused_ex) {
            v = s.getBytes(P.a).length;
            return r.z0(v) + v;
        }
    }

    public static int x0(int v) [...] // 潜在的解密器

    public static int y0(int v, int v1) {
        return r.z0(v1) + r.x0(v);
    }

    public static int z0(int v) {
        if((v & 0xFFFFFF80) == 0) {
            return 1;
        }
        if((v & 0xFFFFC000) == 0) {
            return 2;
        }
        if((0xFFE00000 & v) == 0) {
            return 3;
        }
        return (v & 0xF0000000) == 0 ? 4 : 5;
    }
}

