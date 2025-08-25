package E1;

import H1.m0;
import O2.p;
import z1.i;

public final class v {
    public final w a;
    public final m0 b;
    public static final v c;

    static {
        v.c = new v(null, null);
    }

    public v(w w0, m0 m00) {
        this.a = w0;
        this.b = m00;
        if((w0 == null ? 1 : 0) != (m00 == null ? 1 : 0)) {
            throw new IllegalArgumentException((w0 == null ? "Star projection must have no type specified." : "The projection variance " + w0 + " requires type to be specified.").toString());
        }
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 || object0 instanceof v && this.a == ((v)object0).a && i.a(this.b, ((v)object0).b);
    }

    @Override
    public final int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        m0 m00 = this.b;
        if(m00 != null) {
            v = m00.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override
    public final String toString() {
        int v = this.a == null ? -1 : u.a[this.a.ordinal()];
        if(v != -1) {
            m0 m00 = this.b;
            switch(v) {
                case 1: {
                    return String.valueOf(m00);
                }
                case 2: {
                    return "in " + m00;
                }
                case 3: {
                    return "out " + m00;
                }
                default: {
                    throw new p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
                }
            }
        }
        return "*";
    }
}

