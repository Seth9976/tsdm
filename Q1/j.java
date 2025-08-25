package q1;

import java.io.Serializable;
import y1.c;

public final class j implements Serializable, i {
    public static final j i;

    static {
        j.i = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // q1.i
    public final i b(i i0) {
        z1.i.e(i0, "context");
        return i0;
    }

    @Override  // q1.i
    public final g e(h h0) {
        z1.i.e(h0, "key");
        return null;
    }

    @Override  // q1.i
    public final i g(h h0) {
        z1.i.e(h0, "key");
        return this;
    }

    @Override
    public final int hashCode() {
        return 0;
    }

    @Override  // q1.i
    public final Object k(Object object0, c c0) {
        return object0;
    }

    @Override
    public final String toString() {
        return "EmptyCoroutineContext";
    }
}

