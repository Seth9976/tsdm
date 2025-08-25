package com.google.protobuf;

import C2.X;
import java.nio.charset.Charset;

public class i extends k {
    public final byte[] l;

    public i(byte[] arr_b) {
        this.i = 0;
        arr_b.getClass();
        this.l = arr_b;
    }

    @Override  // com.google.protobuf.k
    public byte d(int v) {
        return this.l[v];
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 != this) {
            if(!(object0 instanceof k) || this.size() != ((k)object0).size()) {
                return false;
            }
            if(this.size() != 0) {
                if(!(object0 instanceof i)) {
                    return object0.equals(this);
                }
                int v = this.i;
                int v1 = ((i)object0).i;
                if(v == 0 || v1 == 0 || v == v1) {
                    int v2 = this.size();
                    if(v2 > ((i)object0).size()) {
                        throw new IllegalArgumentException("Length too large: " + v2 + this.size());
                    }
                    if(v2 <= ((i)object0).size()) {
                        int v3 = this.v();
                        int v4 = this.v();
                        for(int v5 = ((i)object0).v(); v4 < v3 + v2; ++v5) {
                            if(this.l[v4] != ((i)object0).l[v5]) {
                                return false;
                            }
                            ++v4;
                        }
                        return true;
                    }
                    StringBuilder stringBuilder0 = X.j("Ran off end of other: 0, ", v2, ", ");
                    stringBuilder0.append(((i)object0).size());
                    throw new IllegalArgumentException(stringBuilder0.toString());
                }
                return false;
            }
        }
        return true;
    }

    @Override  // com.google.protobuf.k
    public byte n(int v) {
        return this.l[v];
    }

    @Override  // com.google.protobuf.k
    public final boolean o() {
        int v = this.v();
        return G0.a.c(this.l, v, this.size() + v);
    }

    @Override  // com.google.protobuf.k
    public final o p() {
        return o.f(this.l, this.v(), this.size(), true);
    }

    @Override  // com.google.protobuf.k
    public final int q(int v, int v1) {
        int v2 = this.v();
        for(int v3 = v2; v3 < v2 + v1; ++v3) {
            v = v * 0x1F + this.l[v3];
        }
        return v;
    }

    @Override  // com.google.protobuf.k
    public final k r(int v) {
        int v1 = k.k(0, v, this.size());
        return v1 == 0 ? k.j : new h(this.l, this.v(), v1);
    }

    @Override  // com.google.protobuf.k
    public final String s(Charset charset0) {
        return new String(this.l, this.v(), this.size(), charset0);
    }

    @Override  // com.google.protobuf.k
    public int size() {
        return this.l.length;
    }

    @Override  // com.google.protobuf.k
    public final void u(r r0) {
        r0.p0(this.l, this.v(), this.size());
    }

    public int v() {
        return 0;
    }
}

