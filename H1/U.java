package h1;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class u extends Enum {
    public final int i;
    public static final u[] j;

    static {
        u.j = new u[]{new u("REAR", 0, 0), new u("FRONT", 1, 1)};
    }

    public u(String s, int v, int v1) {
        super(s, v);
        this.i = v1;
    }

    public static u valueOf(String s) {
        return (u)Enum.valueOf(u.class, s);
    }

    public static u[] values() {
        return (u[])u.j.clone();
    }
}

