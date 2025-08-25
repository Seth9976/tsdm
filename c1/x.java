package c1;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public final class x implements l {
    public static final Charset a;
    public static final x b;

    static {
        x.a = Charset.forName("UTF8");
        x.b = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // c1.l
    public final Object a(ByteBuffer byteBuffer0) {
        return x.c(byteBuffer0);
    }

    @Override  // c1.l
    public final ByteBuffer b(Object object0) {
        return x.d(((String)object0));
    }

    public static String c(ByteBuffer byteBuffer0) {
        if(byteBuffer0 == null) {
            return null;
        }
        int v = byteBuffer0.remaining();
        if(byteBuffer0.hasArray()) {
            return new String(byteBuffer0.array(), byteBuffer0.arrayOffset(), v, x.a);
        }
        byte[] arr_b = new byte[v];
        byteBuffer0.get(arr_b);
        return new String(arr_b, 0, v, x.a);
    }

    public static ByteBuffer d(String s) {
        if(s == null) {
            return null;
        }
        byte[] arr_b = s.getBytes(x.a);
        ByteBuffer byteBuffer0 = ByteBuffer.allocateDirect(arr_b.length);
        byteBuffer0.put(arr_b);
        return byteBuffer0;
    }
}

