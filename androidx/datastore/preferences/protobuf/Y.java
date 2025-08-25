package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public abstract class y {
    public static final Charset a;
    public static final byte[] b;

    static {
        Charset.forName("US-ASCII");
        y.a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] arr_b = new byte[0];
        y.b = arr_b;
        ByteBuffer.wrap(arr_b);
        h h0 = new h(arr_b, 0, 0, false);
        try {
            h0.e(0);
        }
        catch(A a0) {
            throw new IllegalArgumentException(a0);
        }
    }

    public static void a(Object object0, String s) {
        if(object0 == null) {
            throw new NullPointerException(s);
        }
    }

    public static int b(long v) {
        return (int)(v ^ v >>> 0x20);
    }
}

