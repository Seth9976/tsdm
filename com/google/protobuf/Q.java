package com.google.protobuf;

import androidx.datastore.preferences.protobuf.l;
import java.io.OutputStream;

public final class q extends r {
    public final byte[] i;
    public final int j;
    public int k;
    public final OutputStream l;

    public q(OutputStream outputStream0, int v) {
        if(v < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int v1 = Math.max(v, 20);
        this.i = new byte[v1];
        this.j = v1;
        if(outputStream0 == null) {
            throw new NullPointerException("out");
        }
        this.l = outputStream0;
    }

    @Override  // com.google.protobuf.r
    public final void C0(byte b) {
        if(this.k == this.j) {
            this.X0();
        }
        int v = this.k;
        this.k = v + 1;
        this.i[v] = b;
    }

    @Override  // com.google.protobuf.r
    public final void D0(int v, boolean z) {
        this.Y0(11);
        this.U0(v, 0);
        int v1 = this.k;
        this.k = v1 + 1;
        this.i[v1] = (byte)z;
    }

    @Override  // com.google.protobuf.r
    public final void E0(int v, k k0) {
        this.N0(v, 2);
        this.P0(k0.size());
        k0.u(this);
    }

    @Override  // com.google.protobuf.r
    public final void F0(int v, int v1) {
        this.Y0(14);
        this.U0(v, 5);
        this.S0(v1);
    }

    @Override  // com.google.protobuf.r
    public final void G0(int v) {
        this.Y0(4);
        this.S0(v);
    }

    @Override  // com.google.protobuf.r
    public final void H0(int v, long v1) {
        this.Y0(18);
        this.U0(v, 1);
        this.T0(v1);
    }

    @Override  // com.google.protobuf.r
    public final void I0(long v) {
        this.Y0(8);
        this.T0(v);
    }

    @Override  // com.google.protobuf.r
    public final void J0(int v, int v1) {
        this.Y0(20);
        this.U0(v, 0);
        if(v1 >= 0) {
            this.V0(v1);
            return;
        }
        this.W0(((long)v1));
    }

    @Override  // com.google.protobuf.r
    public final void K0(int v) {
        if(v >= 0) {
            this.P0(v);
            return;
        }
        this.R0(((long)v));
    }

    @Override  // com.google.protobuf.r
    public final void L0(int v, h0 h00, t0 t00) {
        this.N0(v, 2);
        this.P0(((c)h00).getSerializedSize(t00));
        t00.e(h00, this.f);
    }

    @Override  // com.google.protobuf.r
    public final void M0(int v, String s) {
        byte[] arr_b1;
        int v7;
        int v6;
        int v4;
        this.N0(v, 2);
        try {
            int v1 = s.length();
            int v2 = r.z0(v1 * 3);
            int v3 = v2 + v1 * 3;
            v4 = this.j;
            if(v3 > v4) {
                byte[] arr_b = new byte[v1 * 3];
                int v5 = G0.b(s, arr_b, 0, v1 * 3);
                this.P0(v5);
                this.Z0(arr_b, 0, v5);
                return;
            }
            if(v3 > v4 - this.k) {
                this.X0();
            }
            v6 = r.z0(s.length());
            v7 = this.k;
            arr_b1 = this.i;
            if(v6 == v2) {
                goto label_17;
            }
            goto label_24;
        }
        catch(F0 f00) {
            this.B0(s, f00);
            return;
        }
        try {
        label_17:
            int v8 = v7 + v6;
            this.k = v8;
            int v9 = G0.b(s, arr_b1, v8, v4 - v8);
            this.k = v7;
            this.V0(v9 - v7 - v6);
            this.k = v9;
            return;
        label_24:
            int v10 = G0.c(s);
            this.V0(v10);
            this.k = G0.b(s, arr_b1, this.k, v10);
            return;
        }
        catch(F0 f01) {
        }
        catch(ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException0) {
            throw new l(arrayIndexOutOfBoundsException0);
        }
        try {
            this.k = v7;
            throw f01;
        }
        catch(F0 f00) {
        }
        this.B0(s, f00);
    }

    @Override  // com.google.protobuf.r
    public final void N0(int v, int v1) {
        this.P0(v << 3 | v1);
    }

    @Override  // com.google.protobuf.r
    public final void O0(int v, int v1) {
        this.Y0(20);
        this.U0(v, 0);
        this.V0(v1);
    }

    @Override  // com.google.protobuf.r
    public final void P0(int v) {
        this.Y0(5);
        this.V0(v);
    }

    @Override  // com.google.protobuf.r
    public final void Q0(int v, long v1) {
        this.Y0(20);
        this.U0(v, 0);
        this.W0(v1);
    }

    @Override  // com.google.protobuf.r
    public final void R0(long v) {
        this.Y0(10);
        this.W0(v);
    }

    public final void S0(int v) {
        int v1 = this.k;
        this.k = v1 + 1;
        this.i[v1] = (byte)(v & 0xFF);
        this.k = v1 + 2;
        this.i[v1 + 1] = (byte)(v >> 8 & 0xFF);
        this.k = v1 + 3;
        this.i[v1 + 2] = (byte)(v >> 16 & 0xFF);
        this.k = v1 + 4;
        this.i[v1 + 3] = (byte)(v >> 24 & 0xFF);
    }

    public final void T0(long v) {
        int v1 = this.k;
        this.k = v1 + 1;
        this.i[v1] = (byte)(((int)(v & 0xFFL)));
        this.k = v1 + 2;
        this.i[v1 + 1] = (byte)(((int)(v >> 8 & 0xFFL)));
        this.k = v1 + 3;
        this.i[v1 + 2] = (byte)(((int)(v >> 16 & 0xFFL)));
        this.k = v1 + 4;
        this.i[v1 + 3] = (byte)(((int)(0xFFL & v >> 24)));
        this.k = v1 + 5;
        this.i[v1 + 4] = (byte)(((int)(v >> 0x20)) & 0xFF);
        this.k = v1 + 6;
        this.i[v1 + 5] = (byte)(((int)(v >> 40)) & 0xFF);
        this.k = v1 + 7;
        this.i[v1 + 6] = (byte)(((int)(v >> 0x30)) & 0xFF);
        this.k = v1 + 8;
        this.i[v1 + 7] = (byte)(((int)(v >> 56)) & 0xFF);
    }

    public final void U0(int v, int v1) {
        this.V0(v << 3 | v1);
    }

    public final void V0(int v) {
        byte[] arr_b = this.i;
        if(r.h) {
            while((v & 0xFFFFFF80) != 0) {
                int v1 = this.k;
                this.k = v1 + 1;
                E0.i(arr_b, ((long)v1), ((byte)(v & 0x7F | 0x80)));
                v >>>= 7;
            }
            int v2 = this.k;
            this.k = v2 + 1;
            E0.i(arr_b, ((long)v2), ((byte)v));
            return;
        }
        while((v & 0xFFFFFF80) != 0) {
            int v3 = this.k;
            this.k = v3 + 1;
            arr_b[v3] = (byte)(v & 0x7F | 0x80);
            v >>>= 7;
        }
        int v4 = this.k;
        this.k = v4 + 1;
        arr_b[v4] = (byte)v;
    }

    public final void W0(long v) {
        byte[] arr_b = this.i;
        if(r.h) {
            while((v & 0xFFFFFFFFFFFFFF80L) != 0L) {
                int v1 = this.k;
                this.k = v1 + 1;
                E0.i(arr_b, ((long)v1), ((byte)(((int)v) & 0x7F | 0x80)));
                v >>>= 7;
            }
            int v2 = this.k;
            this.k = v2 + 1;
            E0.i(arr_b, ((long)v2), ((byte)(((int)v))));
            return;
        }
        while((v & 0xFFFFFFFFFFFFFF80L) != 0L) {
            int v3 = this.k;
            this.k = v3 + 1;
            arr_b[v3] = (byte)(((int)v) & 0x7F | 0x80);
            v >>>= 7;
        }
        int v4 = this.k;
        this.k = v4 + 1;
        arr_b[v4] = (byte)(((int)v));
    }

    public final void X0() {
        this.l.write(this.i, 0, this.k);
        this.k = 0;
    }

    public final void Y0(int v) {
        if(this.j - this.k < v) {
            this.X0();
        }
    }

    public final void Z0(byte[] arr_b, int v, int v1) {
        int v2 = this.k;
        int v3 = this.j;
        int v4 = v3 - v2;
        byte[] arr_b1 = this.i;
        if(v4 >= v1) {
            System.arraycopy(arr_b, v, arr_b1, v2, v1);
            this.k += v1;
            return;
        }
        System.arraycopy(arr_b, v, arr_b1, v2, v4);
        int v5 = v + v4;
        int v6 = v1 - v4;
        this.k = v3;
        this.X0();
        if(v6 <= v3) {
            System.arraycopy(arr_b, v5, arr_b1, 0, v6);
            this.k = v6;
            return;
        }
        this.l.write(arr_b, v5, v6);
    }

    @Override  // b.a
    public final void p0(byte[] arr_b, int v, int v1) {
        this.Z0(arr_b, v, v1);
    }
}

