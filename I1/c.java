package i1;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class c extends Enum {
    public final int i;
    public static final c[] j;

    static {
        c.j = new c[]{new c("ROOT", 0, 0), new c("MUSIC", 1, 1), new c("PODCASTS", 2, 2), new c("RINGTONES", 3, 3), new c("ALARMS", 4, 4), new c("NOTIFICATIONS", 5, 5), new c("PICTURES", 6, 6), new c("MOVIES", 7, 7), new c("DOWNLOADS", 8, 8), new c("DCIM", 9, 9), new c("DOCUMENTS", 10, 10)};
    }

    public c(String s, int v, int v1) {
        super(s, v);
        this.i = v1;
    }

    public static c valueOf(String s) {
        return (c)Enum.valueOf(c.class, s);
    }

    public static c[] values() {
        return (c[])c.j.clone();
    }
}

