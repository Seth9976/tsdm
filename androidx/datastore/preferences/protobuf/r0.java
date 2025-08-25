package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public class r0 extends Enum {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public final class n0 extends r0 {
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public final class o0 extends r0 {
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public final class p0 extends r0 {
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public final class q0 extends r0 {
    }

    public final s0 i;
    public final int j;
    public static final enum n0 k;
    public static final enum o0 l;
    public static final enum p0 m;
    public static final r0[] n;

    static {
        r0 r00 = new r0("DOUBLE", 0, s0.m, 1);
        r0 r01 = new r0("FLOAT", 1, s0.l, 5);
        r0 r02 = new r0("INT64", 2, s0.k, 0);
        r0 r03 = new r0("UINT64", 3, s0.k, 0);
        r0 r04 = new r0("INT32", 4, s0.j, 0);
        r0 r05 = new r0("FIXED64", 5, s0.k, 1);
        r0 r06 = new r0("FIXED32", 6, s0.j, 5);
        r0 r07 = new r0("BOOL", 7, s0.n, 0);
        r0.k = new n0("STRING", 8, s0.o, 2);  // 初始化器: Landroidx/datastore/preferences/protobuf/r0;-><init>(Ljava/lang/String;ILandroidx/datastore/preferences/protobuf/s0;I)V
        r0.l = new o0("GROUP", 9, s0.r, 3);  // 初始化器: Landroidx/datastore/preferences/protobuf/r0;-><init>(Ljava/lang/String;ILandroidx/datastore/preferences/protobuf/s0;I)V
        r0.m = new p0("MESSAGE", 10, s0.r, 2);  // 初始化器: Landroidx/datastore/preferences/protobuf/r0;-><init>(Ljava/lang/String;ILandroidx/datastore/preferences/protobuf/s0;I)V
        r0.n = new r0[]{r00, r01, r02, r03, r04, r05, r06, r07, r0.k, r0.l, r0.m, new q0("BYTES", 11, s0.p, 2), new r0("UINT32", 12, s0.j, 0), new r0("ENUM", 13, s0.q, 0), new r0("SFIXED32", 14, s0.j, 5), new r0("SFIXED64", 15, s0.k, 1), new r0("SINT32", 16, s0.j, 0), new r0("SINT64", 17, s0.k, 0)};  // 初始化器: Landroidx/datastore/preferences/protobuf/r0;-><init>(Ljava/lang/String;ILandroidx/datastore/preferences/protobuf/s0;I)V
    }

    public r0(String s, int v, s0 s00, int v1) {
        super(s, v);
        this.i = s00;
        this.j = v1;
    }

    public static r0 valueOf(String s) {
        return (r0)Enum.valueOf(r0.class, s);
    }

    public static r0[] values() {
        return (r0[])r0.n.clone();
    }
}

