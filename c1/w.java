package c1;

import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class w implements q {
    public static final w a;

    static {
        w.a = new w();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // c1.q
    public final ByteBuffer a(m m0) {
        u u0 = new u();  // 初始化器: Ljava/io/ByteArrayOutputStream;-><init>()V
        v.a.k(u0, m0.a);
        v.a.k(u0, m0.b);
        ByteBuffer byteBuffer0 = ByteBuffer.allocateDirect(u0.size());
        byteBuffer0.put(u0.a(), 0, u0.size());
        return byteBuffer0;
    }

    @Override  // c1.q
    public final ByteBuffer b(Object object0) {
        u u0 = new u();  // 初始化器: Ljava/io/ByteArrayOutputStream;-><init>()V
        u0.write(0);
        v.a.k(u0, object0);
        ByteBuffer byteBuffer0 = ByteBuffer.allocateDirect(u0.size());
        byteBuffer0.put(u0.a(), 0, u0.size());
        return byteBuffer0;
    }

    @Override  // c1.q
    public final m c(ByteBuffer byteBuffer0) {
        byteBuffer0.order(ByteOrder.nativeOrder());
        Object object0 = v.a.e(byteBuffer0);
        Object object1 = v.a.e(byteBuffer0);
        if(!(object0 instanceof String) || byteBuffer0.hasRemaining()) {
            throw new IllegalArgumentException("Method call corrupted");
        }
        return new m(((String)object0), object1);
    }

    @Override  // c1.q
    public final Object d(ByteBuffer byteBuffer0) {
        byteBuffer0.order(ByteOrder.nativeOrder());
        switch(byteBuffer0.get()) {
            case 0: {
                Object object0 = v.a.e(byteBuffer0);
                if(!byteBuffer0.hasRemaining()) {
                    return object0;
                }
                goto label_6;
            }
            case 1: {
            label_6:
                Object object1 = v.a.e(byteBuffer0);
                Object object2 = v.a.e(byteBuffer0);
                Object object3 = v.a.e(byteBuffer0);
                if(object1 instanceof String && (object2 == null || object2 instanceof String) && !byteBuffer0.hasRemaining()) {
                    throw new i(((String)object1), ((String)object2), object3);
                }
            }
        }
        throw new IllegalArgumentException("Envelope corrupted");
    }

    @Override  // c1.q
    public final ByteBuffer e(String s, String s1) {
        u u0 = new u();  // 初始化器: Ljava/io/ByteArrayOutputStream;-><init>()V
        u0.write(1);
        v.a.k(u0, "error");
        v.a.k(u0, s);
        u0.write(0);
        v.a.k(u0, s1);
        ByteBuffer byteBuffer0 = ByteBuffer.allocateDirect(u0.size());
        byteBuffer0.put(u0.a(), 0, u0.size());
        return byteBuffer0;
    }

    @Override  // c1.q
    public final ByteBuffer f(String s, String s1, Object object0) {
        u u0 = new u();  // 初始化器: Ljava/io/ByteArrayOutputStream;-><init>()V
        u0.write(1);
        v v0 = v.a;
        v0.k(u0, s);
        v0.k(u0, s1);
        if(object0 instanceof Throwable) {
            v0.k(u0, Log.getStackTraceString(((Throwable)object0)));
        }
        else {
            v0.k(u0, object0);
        }
        ByteBuffer byteBuffer0 = ByteBuffer.allocateDirect(u0.size());
        byteBuffer0.put(u0.a(), 0, u0.size());
        return byteBuffer0;
    }
}

