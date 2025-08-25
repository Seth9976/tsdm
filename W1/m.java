package W1;

import l2.f;
import z1.i;

public final class m {
    public static final m a;

    static {
        m.a = new m();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final C a(String s, String s1, String s2, String s3) {
        f f0 = f.e(s1);
        String s4 = s1 + '(' + s2 + ')' + s3;
        i.e(s, "internalName");
        i.e(s4, "jvmDescriptor");
        return new C(f0, s + '.' + s4);
    }
}

