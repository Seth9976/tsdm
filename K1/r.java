package K1;

import l2.b;
import l2.c;
import l2.f;
import z1.i;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class r extends Enum {
    public final b i;
    public final f j;
    public final b k;
    public static final r[] l;

    static {
        r.l = new r[]{new r("UBYTE", 0, new b(new c("kotlin"), new c("UByte"), false)), new r("USHORT", 1, b.e("kotlin/UShort", false)), new r("UINT", 2, b.e("kotlin/UInt", false)), new r("ULONG", 3, b.e("kotlin/ULong", false))};
    }

    public r(String s, int v, b b0) {
        super(s, v);
        this.i = b0;
        f f0 = b0.i();
        i.d(f0, "classId.shortClassName");
        this.j = f0;
        this.k = new b(b0.g(), f.e((f0.b() + "Array")));
    }

    public static r valueOf(String s) {
        return (r)Enum.valueOf(r.class, s);
    }

    public static r[] values() {
        return (r[])r.l.clone();
    }
}

