package y2;

import k2.f;
import l2.b;
import z1.i;

public final class n {
    public final Object a;
    public final f b;
    public final f c;
    public final f d;
    public final String e;
    public final b f;

    public n(Object object0, f f0, f f1, f f2, String s, b b0) {
        i.e(s, "filePath");
        super();
        this.a = object0;
        this.b = f0;
        this.c = f1;
        this.d = f2;
        this.e = s;
        this.f = b0;
    }

    // 去混淆评级： 中等(70)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 || object0 instanceof n && this.a.equals(((n)object0).a) && i.a(this.b, ((n)object0).b) && i.a(this.c, ((n)object0).c) && this.d.equals(((n)object0).d) && i.a(this.e, ((n)object0).e) && this.f.equals(((n)object0).f);
    }

    @Override
    public final int hashCode() {
        int v = this.a.hashCode();
        int v1 = 0;
        int v2 = this.b == null ? 0 : this.b.hashCode();
        f f0 = this.c;
        if(f0 != null) {
            v1 = f0.hashCode();
        }
        return this.f.hashCode() + (this.e.hashCode() + (this.d.hashCode() + ((v * 0x1F + v2) * 0x1F + v1) * 0x1F) * 0x1F) * 0x1F;
    }

    @Override
    public final String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.a + ", compilerVersion=" + this.b + ", languageVersion=" + this.c + ", expectedVersion=" + this.d + ", filePath=" + this.e + ", classId=" + this.f + ')';
    }
}

