package com.google.protobuf;

import androidx.datastore.preferences.protobuf.l;

public final class p extends r {
    public final byte[] i;
    public final int j;
    public int k;

    public p(byte[] arr_b, int v) {
        if((arr_b.length - v | v) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", ((int)arr_b.length), 0, v));
        }
        this.i = arr_b;
        this.k = 0;
        this.j = v;
    }

    @Override  // com.google.protobuf.r
    public final void C0(byte b) {
        try {
            int v = this.k;
            this.k = v + 1;
            this.i[v] = b;
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
            throw new l(String.format("Pos: %d, limit: %d, len: %d", this.k, this.j, 1), indexOutOfBoundsException0);
        }
    }

    @Override  // com.google.protobuf.r
    public final void D0(int v, boolean z) {
        this.N0(v, 0);
        this.C0(((byte)z));
    }

    @Override  // com.google.protobuf.r
    public final void E0(int v, k k0) {
        this.N0(v, 2);
        this.P0(k0.size());
        k0.u(this);
    }

    @Override  // com.google.protobuf.r
    public final void F0(int v, int v1) {
        this.N0(v, 5);
        this.G0(v1);
    }

    @Override  // com.google.protobuf.r
    public final void G0(int v) {
        try {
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
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
            throw new l(String.format("Pos: %d, limit: %d, len: %d", this.k, this.j, 1), indexOutOfBoundsException0);
        }
    }

    @Override  // com.google.protobuf.r
    public final void H0(int v, long v1) {
        this.N0(v, 1);
        this.I0(v1);
    }

    @Override  // com.google.protobuf.r
    public final void I0(long v) {
        try {
            int v1 = this.k;
            this.k = v1 + 1;
            this.i[v1] = (byte)(((int)v) & 0xFF);
            this.k = v1 + 2;
            this.i[v1 + 1] = (byte)(((int)(v >> 8)) & 0xFF);
            this.k = v1 + 3;
            this.i[v1 + 2] = (byte)(((int)(v >> 16)) & 0xFF);
            this.k = v1 + 4;
            this.i[v1 + 3] = (byte)(((int)(v >> 24)) & 0xFF);
            this.k = v1 + 5;
            this.i[v1 + 4] = (byte)(((int)(v >> 0x20)) & 0xFF);
            this.k = v1 + 6;
            this.i[v1 + 5] = (byte)(((int)(v >> 40)) & 0xFF);
            this.k = v1 + 7;
            this.i[v1 + 6] = (byte)(((int)(v >> 0x30)) & 0xFF);
            this.k = v1 + 8;
            this.i[v1 + 7] = (byte)(((int)(v >> 56)) & 0xFF);
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
            throw new l(String.format("Pos: %d, limit: %d, len: %d", this.k, this.j, 1), indexOutOfBoundsException0);
        }
    }

    @Override  // com.google.protobuf.r
    public final void J0(int v, int v1) {
        this.N0(v, 0);
        this.K0(v1);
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
        this.N0(v, 2);
        int v1 = this.k;
        try {
            int v2 = r.z0(s.length());
            byte[] arr_b = this.i;
            if(v2 == r.z0(s.length() * 3)) {
                int v3 = v1 + v2;
                this.k = v3;
                int v4 = G0.b(s, arr_b, v3, this.S0());
                this.k = v1;
                this.P0(v4 - v1 - v2);
                this.k = v4;
                return;
            }
            this.P0(G0.c(s));
            this.k = G0.b(s, arr_b, this.k, this.S0());
            return;
        }
        catch(F0 f00) {
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
            throw new l(indexOutOfBoundsException0);
        }
        this.k = v1;
        this.B0(s, f00);
    }

    @Override  // com.google.protobuf.r
    public final void N0(int v, int v1) {
        this.P0(v << 3 | v1);
    }

    @Override  // com.google.protobuf.r
    public final void O0(int v, int v1) {
        this.N0(v, 0);
        this.P0(v1);
    }

    @Override  // com.google.protobuf.r
    public final void P0(int v) {
        try {
            while(true) {
                byte[] arr_b = this.i;
                if((v & 0xFFFFFF80) == 0) {
                    int v1 = this.k;
                    this.k = v1 + 1;
                    arr_b[v1] = (byte)v;
                    return;
                }
                int v2 = this.k;
                this.k = v2 + 1;
                arr_b[v2] = (byte)(v & 0x7F | 0x80);
                v >>>= 7;
            }
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
        }
        throw new l(String.format("Pos: %d, limit: %d, len: %d", this.k, this.j, 1), indexOutOfBoundsException0);
    }

    @Override  // com.google.protobuf.r
    public final void Q0(int v, long v1) {
        this.N0(v, 0);
        this.R0(v1);
    }

    @Override  // com.google.protobuf.r
    public final void R0(long v) {
        byte[] arr_b = this.i;
        if(r.h && this.S0() >= 10) {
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
        try {
            while(true) {
                if((v & 0xFFFFFFFFFFFFFF80L) == 0L) {
                    int v3 = this.k;
                    this.k = v3 + 1;
                    arr_b[v3] = (byte)(((int)v));
                    return;
                }
                int v4 = this.k;
                this.k = v4 + 1;
                arr_b[v4] = (byte)(((int)v) & 0x7F | 0x80);
                v >>>= 7;
            }
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
        }
        throw new l(String.format("Pos: %d, limit: %d, len: %d", this.k, this.j, 1), indexOutOfBoundsException0);
    }

    public final int S0() {
        return this.j - this.k;
    }

    @Override  // b.a
    public final void p0(byte[] arr_b, int v, int v1) {
        try {
            System.arraycopy(arr_b, v, this.i, this.k, v1);
            this.k += v1;
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
            throw new l(String.format("Pos: %d, limit: %d, len: %d", this.k, this.j, v1), indexOutOfBoundsException0);
        }
    }
}

