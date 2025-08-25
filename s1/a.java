package s1;

import q1.d;
import q1.i;

public final class a implements d {
    public static final a i;

    static {
        a.i = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // q1.d
    public final i getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override  // q1.d
    public final void resumeWith(Object object0) {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override
    public final String toString() {
        return "This continuation is already complete";
    }
}

