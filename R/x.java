package R;

import A2.m;
import S.a;
import S.b;
import java.nio.ByteBuffer;

public final class x {
    public final int a;
    public final m b;
    public volatile int c;
    public static final ThreadLocal d;

    static {
        x.d = new ThreadLocal();
    }

    public x(m m0, int v) {
        this.c = 0;
        this.b = m0;
        this.a = v;
    }

    public final int a(int v) {
        a a0 = this.b();
        int v1 = a0.a(16);
        if(v1 != 0) {
            ByteBuffer byteBuffer0 = (ByteBuffer)a0.l;
            int v2 = v1 + a0.i;
            return byteBuffer0.getInt(v * 4 + (byteBuffer0.getInt(v2) + v2 + 4));
        }
        return 0;
    }

    public final a b() {
        ThreadLocal threadLocal0 = x.d;
        a a0 = (a)threadLocal0.get();
        if(a0 == null) {
            a0 = new a();  // 初始化器: LG/o;-><init>()V
            threadLocal0.set(a0);
        }
        b b0 = (b)this.b.j;
        int v = b0.a(6);
        if(v != 0) {
            int v1 = v + b0.i;
            int v2 = ((ByteBuffer)b0.l).getInt(v1);
            int v3 = this.a * 4 + (v2 + v1 + 4);
            int v4 = ((ByteBuffer)b0.l).getInt(v3) + v3;
            ByteBuffer byteBuffer0 = (ByteBuffer)b0.l;
            a0.l = byteBuffer0;
            if(byteBuffer0 != null) {
                a0.i = v4;
                int v5 = v4 - byteBuffer0.getInt(v4);
                a0.j = v5;
                a0.k = ((ByteBuffer)a0.l).getShort(v5);
                return a0;
            }
            a0.i = 0;
            a0.j = 0;
            a0.k = 0;
        }
        return a0;
    }

    @Override
    public final String toString() {
        int v5;
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        stringBuilder0.append(", id:");
        a a0 = this.b();
        int v = a0.a(4);
        stringBuilder0.append(Integer.toHexString((v == 0 ? 0 : ((ByteBuffer)a0.l).getInt(v + a0.i))));
        stringBuilder0.append(", codepoints:");
        a a1 = this.b();
        int v2 = a1.a(16);
        if(v2 == 0) {
            v5 = 0;
        }
        else {
            int v3 = v2 + a1.i;
            int v4 = ((ByteBuffer)a1.l).getInt(v3);
            v5 = ((ByteBuffer)a1.l).getInt(v4 + v3);
        }
        for(int v1 = 0; v1 < v5; ++v1) {
            stringBuilder0.append(Integer.toHexString(this.a(v1)));
            stringBuilder0.append(" ");
        }
        return stringBuilder0.toString();
    }
}

