package com.google.protobuf;

public final class s0 {
    public final h0 a;
    public final String b;
    public final Object[] c;
    public final int d;

    public s0(h0 h00, String s, Object[] arr_object) {
        this.a = h00;
        this.b = s;
        this.c = arr_object;
        int v = s.charAt(0);
        if(v < 0xD800) {
            this.d = v;
            return;
        }
        int v1 = v & 0x1FFF;
        int v2 = 13;
        int v4;
        for(int v3 = 1; (v4 = s.charAt(v3)) >= 0xD800; ++v3) {
            v1 |= (v4 & 0x1FFF) << v2;
            v2 += 13;
        }
        this.d = v1 | v4 << v2;
    }
}

