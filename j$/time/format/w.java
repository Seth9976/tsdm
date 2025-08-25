package j$.time.format;

import j..util.concurrent.ConcurrentHashMap;

public final class w {
    public static final w a;

    static {
        w.a = new w();  // 初始化器: Ljava/lang/Object;-><init>()V
        new ConcurrentHashMap(16, 0.75f, 2);
    }

    final int a(char c) {
        return c - 0x30 < 0 || c - 0x30 > 9 ? -1 : c - 0x30;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 instanceof w) {
            ((w)object0).getClass();
            return true;
        }
        return false;
    }

    @Override
    public final int hashCode() {
        return 0xB6;
    }

    @Override
    public final String toString() {
        return "DecimalStyle[0+-.]";
    }
}

