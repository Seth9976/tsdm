package androidx.datastore.preferences.protobuf;

import b.a;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class m extends a {
    public F f;
    public final byte[] g;
    public final int h;
    public int i;
    public final OutputStream j;
    public static final Logger k;
    public static final boolean l;

    static {
        m.k = Logger.getLogger(m.class.getName());
        m.l = false;
    }

    public m(OutputStream outputStream0, int v) {
        if(v < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int v1 = Math.max(v, 20);
        this.g = new byte[v1];
        this.h = v1;
        if(outputStream0 == null) {
            throw new NullPointerException("out");
        }
        this.j = outputStream0;
    }

    public final void A0() {
        this.j.write(this.g, 0, this.i);
        this.i = 0;
    }

    public final void B0(int v) {
        if(this.h - this.i < v) {
            this.A0();
        }
    }

    public final void C0(byte b) {
        if(this.i == this.h) {
            this.A0();
        }
        int v = this.i;
        this.i = v + 1;
        this.g[v] = b;
    }

    public final void D0(byte[] arr_b, int v, int v1) {
        int v2 = this.i;
        int v3 = this.h;
        int v4 = v3 - v2;
        byte[] arr_b1 = this.g;
        if(v4 >= v1) {
            System.arraycopy(arr_b, v, arr_b1, v2, v1);
            this.i += v1;
            return;
        }
        System.arraycopy(arr_b, v, arr_b1, v2, v4);
        int v5 = v + v4;
        int v6 = v1 - v4;
        this.i = v3;
        this.A0();
        if(v6 <= v3) {
            System.arraycopy(arr_b, v5, arr_b1, 0, v6);
            this.i = v6;
            return;
        }
        this.j.write(arr_b, v5, v6);
    }

    public final void E0(int v, boolean z) {
        this.B0(11);
        this.s0(v, 0);
        int v1 = this.i;
        this.i = v1 + 1;
        this.g[v1] = (byte)z;
    }

    public final void F0(int v, g g0) {
        this.Q0(v, 2);
        this.G0(g0);
    }

    public final void G0(g g0) {
        this.S0(g0.size());
        this.p0(g0.j, g0.n(), g0.size());
    }

    public final void H0(int v, int v1) {
        this.B0(14);
        this.s0(v, 5);
        this.q0(v1);
    }

    public final void I0(int v) {
        this.B0(4);
        this.q0(v);
    }

    public final void J0(int v, long v1) {
        this.B0(18);
        this.s0(v, 1);
        this.r0(v1);
    }

    public final void K0(long v) {
        this.B0(8);
        this.r0(v);
    }

    public final void L0(int v, int v1) {
        this.B0(20);
        this.s0(v, 0);
        if(v1 >= 0) {
            this.t0(v1);
            return;
        }
        this.u0(((long)v1));
    }

    public final void M0(int v) {
        if(v >= 0) {
            this.S0(v);
            return;
        }
        this.U0(((long)v));
    }

    public final void N0(int v, androidx.datastore.preferences.protobuf.a a0, W w0) {
        this.Q0(v, 2);
        this.S0(a0.a(w0));
        w0.f(a0, this.f);
    }

    public final void O0(int v, String s) {
        this.Q0(v, 2);
        this.P0(s);
    }

    public final void P0(String s) {
        byte[] arr_b1;
        int v6;
        int v5;
        int v3;
        try {
            int v = s.length();
            int v1 = m.y0(v * 3);
            int v2 = v1 + v * 3;
            v3 = this.h;
            if(v2 > v3) {
                byte[] arr_b = new byte[v * 3];
                int v4 = m0.a.w(s, arr_b, 0, v * 3);
                this.S0(v4);
                this.D0(arr_b, 0, v4);
                return;
            }
            if(v2 > v3 - this.i) {
                this.A0();
            }
            v5 = m.y0(s.length());
            v6 = this.i;
            arr_b1 = this.g;
            if(v5 == v1) {
                goto label_16;
            }
            goto label_23;
        }
        catch(l0 l00) {
            goto label_34;
        }
        try {
        label_16:
            int v7 = v6 + v5;
            this.i = v7;
            int v8 = m0.a.w(s, arr_b1, v7, v3 - v7);
            this.i = v6;
            this.t0(v8 - v6 - v5);
            this.i = v8;
            return;
        label_23:
            int v9 = m0.a(s);
            this.t0(v9);
            this.i = m0.a.w(s, arr_b1, this.i, v9);
            return;
        }
        catch(l0 l01) {
        }
        catch(ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException0) {
            throw new l(arrayIndexOutOfBoundsException0);
        }
        try {
            this.i = v6;
            throw l01;
        }
        catch(l0 l00) {
        }
    label_34:
        m.k.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", l00);
        byte[] arr_b2 = s.getBytes(y.a);
        try {
            this.S0(arr_b2.length);
            this.p0(arr_b2, 0, arr_b2.length);
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
            throw new l(indexOutOfBoundsException0);
        }
    }

    public final void Q0(int v, int v1) {
        this.S0(v << 3 | v1);
    }

    public final void R0(int v, int v1) {
        this.B0(20);
        this.s0(v, 0);
        this.t0(v1);
    }

    public final void S0(int v) {
        this.B0(5);
        this.t0(v);
    }

    public final void T0(int v, long v1) {
        this.B0(20);
        this.s0(v, 0);
        this.u0(v1);
    }

    public final void U0(long v) {
        this.B0(10);
        this.u0(v);
    }

    @Override  // b.a
    public final void p0(byte[] arr_b, int v, int v1) {
        this.D0(arr_b, v, v1);
    }

    public final void q0(int v) {
        int v1 = this.i;
        this.i = v1 + 1;
        this.g[v1] = (byte)(v & 0xFF);
        this.i = v1 + 2;
        this.g[v1 + 1] = (byte)(v >> 8 & 0xFF);
        this.i = v1 + 3;
        this.g[v1 + 2] = (byte)(v >> 16 & 0xFF);
        this.i = v1 + 4;
        this.g[v1 + 3] = (byte)(v >> 24 & 0xFF);
    }

    public final void r0(long v) {
        int v1 = this.i;
        this.i = v1 + 1;
        this.g[v1] = (byte)(((int)(v & 0xFFL)));
        this.i = v1 + 2;
        this.g[v1 + 1] = (byte)(((int)(v >> 8 & 0xFFL)));
        this.i = v1 + 3;
        this.g[v1 + 2] = (byte)(((int)(v >> 16 & 0xFFL)));
        this.i = v1 + 4;
        this.g[v1 + 3] = (byte)(((int)(0xFFL & v >> 24)));
        this.i = v1 + 5;
        this.g[v1 + 4] = (byte)(((int)(v >> 0x20)) & 0xFF);
        this.i = v1 + 6;
        this.g[v1 + 5] = (byte)(((int)(v >> 40)) & 0xFF);
        this.i = v1 + 7;
        this.g[v1 + 6] = (byte)(((int)(v >> 0x30)) & 0xFF);
        this.i = v1 + 8;
        this.g[v1 + 7] = (byte)(((int)(v >> 56)) & 0xFF);
    }

    public final void s0(int v, int v1) {
        this.t0(v << 3 | v1);
    }

    public final void t0(int v) {
        byte[] arr_b = this.g;
        if(m.l) {
            while((v & 0xFFFFFF80) != 0) {
                int v1 = this.i;
                this.i = v1 + 1;
                j0.j(arr_b, ((long)v1), ((byte)((v | 0x80) & 0xFF)));
                v >>>= 7;
            }
            int v2 = this.i;
            this.i = v2 + 1;
            j0.j(arr_b, ((long)v2), ((byte)v));
            return;
        }
        while((v & 0xFFFFFF80) != 0) {
            int v3 = this.i;
            this.i = v3 + 1;
            arr_b[v3] = (byte)((v | 0x80) & 0xFF);
            v >>>= 7;
        }
        int v4 = this.i;
        this.i = v4 + 1;
        arr_b[v4] = (byte)v;
    }

    public final void u0(long v) {
        byte[] arr_b = this.g;
        if(m.l) {
            while((v & 0xFFFFFFFFFFFFFF80L) != 0L) {
                int v1 = this.i;
                this.i = v1 + 1;
                j0.j(arr_b, ((long)v1), ((byte)((((int)v) | 0x80) & 0xFF)));
                v >>>= 7;
            }
            int v2 = this.i;
            this.i = v2 + 1;
            j0.j(arr_b, ((long)v2), ((byte)(((int)v))));
            return;
        }
        while((v & 0xFFFFFFFFFFFFFF80L) != 0L) {
            int v3 = this.i;
            this.i = v3 + 1;
            arr_b[v3] = (byte)((((int)v) | 0x80) & 0xFF);
            v >>>= 7;
        }
        int v4 = this.i;
        this.i = v4 + 1;
        arr_b[v4] = (byte)(((int)v));
    }

    public static int v0(int v, g g0) {
        int v1 = g0.size();
        return m.y0(v1) + v1 + m.x0(v);
    }

    public static int w0(String s) {
        int v;
        try {
            v = m0.a(s);
            return m.y0(v) + v;
        }
        catch(l0 unused_ex) {
            v = s.getBytes(y.a).length;
            return m.y0(v) + v;
        }
    }

    public static int x0(int v) [...] // 潜在的解密器

    public static int y0(int v) {
        return 0x160 - Integer.numberOfLeadingZeros(v) * 9 >>> 6;
    }

    public static int z0(long v) {
        return 640 - Long.numberOfLeadingZeros(v) * 9 >>> 6;
    }
}

