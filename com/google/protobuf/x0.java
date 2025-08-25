package com.google.protobuf;

import androidx.datastore.preferences.protobuf.k;

public final class x0 {
    public static w0 a(Object object0) {
        w0 w00 = ((G)object0).unknownFields;
        if(w00 == w0.f) {
            w00 = new w0();
            ((G)object0).unknownFields = w00;
        }
        return w00;
    }

    public static boolean b(Object object0, k k0) {
        int v = k0.b >>> 3;
        int v1 = k0.b & 7;
        o o0 = (o)k0.e;
        switch(v1) {
            case 0: {
                k0.P(0);
                ((w0)object0).f(v << 3, o0.r());
                return true;
            }
            case 1: {
                k0.P(1);
                ((w0)object0).f(v << 3 | 1, o0.o());
                return true;
            }
            case 2: {
                ((w0)object0).f(v << 3 | 2, k0.i());
                return true;
            }
            case 3: {
                w0 w00 = new w0();
                while(k0.a() != 0x7FFFFFFF && x0.b(w00, k0)) {
                }
                if((v << 3 | 4) != k0.b) {
                    throw new S("Protocol message end-group tag did not match expected tag.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
                }
                w00.e = false;
                ((w0)object0).f(v << 3 | 3, w00);
                return true;
            }
            case 4: {
                return false;
            }
            case 5: {
                k0.P(5);
                ((w0)object0).f(v << 3 | 5, o0.n());
                return true;
            }
            default: {
                throw S.c();
            }
        }
    }
}

