package v0;

import D0.a;
import D0.c;
import O2.p;
import d2.b;
import x0.d;
import x0.j;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public abstract class q extends Enum {
    public static final enum v0.q.m i;
    public static final enum v0.q.n j;
    public static final q[] k;

    static {
        v0.q.m m0 = new q() {
            @Override  // v0.q
            public final Number a(a a0) {
                return a0.p();
            }
        };
        q.i = m0;
        v0.q.n n0 = new q() {
            @Override  // v0.q
            public final Number a(a a0) {
                return new j(a0.w());
            }
        };
        q.j = n0;
        q.k = new q[]{m0, n0, new q() {
            @Override  // v0.q
            public final Number a(a a0) {
                String s = a0.w();
                if(s.indexOf(46) >= 0) {
                    return v0.q.o.b(s, a0);
                }
                try {
                    return Long.parseLong(s);
                }
                catch(NumberFormatException unused_ex) {
                    return v0.q.o.b(s, a0);
                }
            }

            public static Double b(String s, a a0) {
                try {
                    Double double0 = Double.valueOf(s);
                    if((double0.isInfinite() || double0.isNaN()) && a0.w != 1) {
                        throw new c("JSON forbids NaN and infinities: " + double0 + "; at path " + a0.k());  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
                    }
                    return double0;
                }
                catch(NumberFormatException numberFormatException0) {
                }
                StringBuilder stringBuilder0 = b.h("Cannot parse ", s, "; at path ");
                stringBuilder0.append(a0.k());
                throw new p(stringBuilder0.toString(), numberFormatException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
            }
        }, new q() {
            @Override  // v0.q
            public final Number a(a a0) {
                String s = a0.w();
                try {
                    return d.j(s);
                }
                catch(NumberFormatException numberFormatException0) {
                    StringBuilder stringBuilder0 = b.h("Cannot parse ", s, "; at path ");
                    stringBuilder0.append(a0.k());
                    throw new p(stringBuilder0.toString(), numberFormatException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
                }
            }
        }};
    }

    public abstract Number a(a arg1);

    public static q valueOf(String s) {
        return (q)Enum.valueOf(q.class, s);
    }

    public static q[] values() {
        return (q[])q.k.clone();
    }
}

