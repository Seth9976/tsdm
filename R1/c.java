package R1;

import N1.b0;
import N1.f0;

public final class c extends f0 {
    public static final c c;

    static {
        c.c = new c("protected_static", true);  // 初始化器: LN1/f0;-><init>(Ljava/lang/String;Z)V
    }

    @Override  // N1.f0
    public final String b() {
        return "protected/*protected static*/";
    }

    @Override  // N1.f0
    public final f0 c() {
        return b0.c;
    }
}

