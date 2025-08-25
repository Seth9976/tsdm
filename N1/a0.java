package N1;

public final class a0 extends f0 {
    public static final a0 c;

    static {
        a0.c = new a0("private_to_this", false);  // 初始化器: LN1/f0;-><init>(Ljava/lang/String;Z)V
    }

    @Override  // N1.f0
    public final String b() {
        return "private/*private to this*/";
    }
}

