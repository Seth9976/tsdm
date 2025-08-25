package R1;

import N1.W;
import N1.Z;
import N1.a0;
import N1.b0;
import N1.f0;
import z1.i;

public final class b extends f0 {
    public static final b c;

    static {
        b.c = new b("protected_and_package", true);  // 初始化器: LN1/f0;-><init>(Ljava/lang/String;Z)V
    }

    @Override  // N1.f0
    public final Integer a(f0 f00) {
        i.e(f00, "visibility");
        if(this.equals(f00)) {
            return 0;
        }
        if(f00 == W.c) {
            return null;
        }
        return f00 != Z.c && f00 != a0.c ? -1 : 1;
    }

    @Override  // N1.f0
    public final String b() {
        return "protected/*protected and package*/";
    }

    @Override  // N1.f0
    public final f0 c() {
        return b0.c;
    }
}

