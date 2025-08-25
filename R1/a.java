package r1;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class a extends Enum {
    public static final enum a i;
    public static final a[] j;

    static {
        a.i = new a("COROUTINE_SUSPENDED", 0);  // 初始化器: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
        a.j = new a[]{a.i, new a("UNDECIDED", 1), new a("RESUMED", 2)};  // 初始化器: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V / 初始化器: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
    }

    public static a valueOf(String s) {
        return (a)Enum.valueOf(a.class, s);
    }

    public static a[] values() {
        return (a[])a.j.clone();
    }
}

