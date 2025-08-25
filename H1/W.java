package h1;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class w extends Enum {
    public final int i;
    public static final w[] j;

    static {
        w.j = new w[]{new w("CAMERA", 0, 0), new w("GALLERY", 1, 1)};
    }

    public w(String s, int v, int v1) {
        super(s, v);
        this.i = v1;
    }

    public static w valueOf(String s) {
        return (w)Enum.valueOf(w.class, s);
    }

    public static w[] values() {
        return (w[])w.j.clone();
    }
}

