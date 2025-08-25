package x0;

import v0.i;

public final class e implements o {
    public final int i;
    public final String j;

    public e(String s, int v) {
        this.i = v;
        this.j = s;
        super();
    }

    @Override  // x0.o
    public final Object b() {
        throw new i(this.j);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
    }
}

