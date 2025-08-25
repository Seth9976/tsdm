package androidx.datastore.preferences.protobuf;

public final class e0 {
    public static d0 a(Object object0) {
        d0 d00 = ((w)object0).unknownFields;
        if(d00 == d0.f) {
            d00 = new d0(0, new int[8], new Object[8], true);
            ((w)object0).unknownFields = d00;
        }
        return d00;
    }

    public static boolean b(int v, k k0, Object object0) {
        int v1 = k0.b >>> 3;
        int v2 = k0.b & 7;
        j j0 = (j)k0.e;
        switch(v2) {
            case 0: {
                k0.P(0);
                ((d0)object0).c(v1 << 3, j0.n());
                return true;
            }
            case 1: {
                k0.P(1);
                ((d0)object0).c(v1 << 3 | 1, j0.k());
                return true;
            }
            case 2: {
                ((d0)object0).c(v1 << 3 | 2, k0.h());
                return true;
            }
            case 3: {
                d0 d00 = new d0(0, new int[8], new Object[8], true);
                if(v + 1 >= 100) {
                    throw new A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
                }
                while(k0.a() != 0x7FFFFFFF && e0.b(v + 1, k0, d00)) {
                }
                if((v1 << 3 | 4) != k0.b) {
                    throw new A("Protocol message end-group tag did not match expected tag.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
                }
                if(d00.e) {
                    d00.e = false;
                }
                ((d0)object0).c(v1 << 3 | 3, d00);
                return true;
            }
            case 4: {
                return false;
            }
            case 5: {
                k0.P(5);
                ((d0)object0).c(5 | v1 << 3, j0.j());
                return true;
            }
            default: {
                throw A.b();
            }
        }
    }
}

