package u;

public final class f {
    public volatile Thread a;
    public volatile f b;
    public static final f c;

    static {
        f.c = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public f() {
        g.n.s(this, Thread.currentThread());
    }
}

