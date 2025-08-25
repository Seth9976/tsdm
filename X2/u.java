package X2;

import E1.C;
import Y2.b;
import android.support.v4.media.session.a;
import java.io.IOException;
import java.util.LinkedHashMap;
import z1.s;
import z2.d;

public final class u extends f {
    public final l b;
    public final i c;
    public final LinkedHashMap d;
    public static final l e;

    static {
        u.e = d.b("/", false);
    }

    public u(l l0, i i0, LinkedHashMap linkedHashMap0) {
        z1.i.e(i0, "fileSystem");
        super();
        this.b = l0;
        this.c = i0;
        this.d = linkedHashMap0;
    }

    @Override  // X2.f
    public final e b(l l0) {
        p p0;
        z1.i.e(l0, "path");
        u.e.getClass();
        l l1 = b.b(u.e, l0, true);
        Y2.d d0 = (Y2.d)this.d.get(l1);
        Throwable throwable0 = null;
        if(d0 == null) {
            return null;
        }
        e e0 = new e(!d0.b, d0.b, (d0.b ? null : d0.c), null, d0.d, null);
        long v = d0.e;
        if(v == -1L) {
            return e0;
        }
        h h0 = this.c.e(this.b);
        try {
            p0 = a.d(h0.e(v));
        }
        catch(Throwable throwable1) {
            try {
                h0.close();
            }
            catch(Throwable throwable2) {
                C.g(throwable1, throwable2);
            }
            p0 = null;
            throwable0 = throwable1;
            goto label_26;
        }
        try {
            h0.close();
        }
        catch(Throwable throwable3) {
            throwable0 = throwable3;
        }
    label_26:
        if(throwable0 != null) {
            throw throwable0;
        }
        z1.i.b(p0);
        s s0 = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
        s0.i = e0.e;
        s s1 = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
        s s2 = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
        int v1 = p0.a();
        if(v1 != 0x4034B50) {
            throw new IOException("bad zip: expected 0x4034b50 but was " + Y2.a.b(v1));
        }
        p0.g(2L);
        int v2 = p0.c();
        if((v2 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + Y2.a.b(v2 & 0xFFFF));
        }
        p0.g(18L);
        long v3 = ((long)p0.c()) & 0xFFFFL;
        int v4 = p0.c();
        p0.g(v3);
        Y2.a.d(p0, v4 & 0xFFFF, new Y2.f(p0, s0, s1, s2));
        e e1 = new e(e0.a, e0.b, e0.c, ((Long)s2.i), ((Long)s0.i), ((Long)s1.i));
        z1.i.b(e1);
        return e1;
    }
}

