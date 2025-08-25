package j$.util;

import java.util.List;
import java.util.RandomAccess;

final class u extends o implements RandomAccess {
    private static final long serialVersionUID = -2542308836966382001L;

    @Override  // j$.util.o
    public final List subList(int v, int v1) {
        return new u(this.b.subList(v, v1));  // 初始化器: Lj$/util/o;-><init>(Ljava/util/List;)V
    }

    private Object writeReplace() {
        return new o(this.b);
    }
}

