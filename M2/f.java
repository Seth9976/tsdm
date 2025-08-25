package m2;

import F0.k;
import android.graphics.Typeface;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import androidx.datastore.preferences.protobuf.l;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import o.B;
import o.C;
import o.x;

public final class f {
    public final int a;
    public int b;
    public final Object c;
    public final Object d;

    public f(OutputStream outputStream0, byte[] arr_b) {
        this.d = outputStream0;
        this.c = arr_b;
        this.b = 0;
        this.a = arr_b.length;
    }

    public f(C c0, int v, int v1, WeakReference weakReference0) {
        this.d = c0;
        this.a = v;
        this.b = v1;
        this.c = weakReference0;
    }

    public void a() {
        new Handler(Looper.getMainLooper()).post(new k(this, 10));
    }

    public static int b(int v, int v1) {
        return f.d(v1) + f.i(v);
    }

    public static int c(int v, int v1) {
        return f.d(v1) + f.i(v);
    }

    public static int d(int v) {
        return v < 0 ? 10 : f.g(v);
    }

    public static int e(int v, a a0) {
        return f.f(a0) + f.i(v);
    }

    public static int f(a a0) {
        int v = a0.a();
        return f.g(v) + v;
    }

    public static int g(int v) {
        if((v & 0xFFFFFF80) == 0) {
            return 1;
        }
        if((v & 0xFFFFC000) == 0) {
            return 2;
        }
        if((0xFFE00000 & v) == 0) {
            return 3;
        }
        return (v & 0xF0000000) == 0 ? 4 : 5;
    }

    public static int h(long v) {
        if((0xFFFFFFFFFFFFFF80L & v) == 0L) {
            return 1;
        }
        if((0xFFFFFFFFFFFFC000L & v) == 0L) {
            return 2;
        }
        if((0xFFFFFFFFFFE00000L & v) == 0L) {
            return 3;
        }
        if((0xFFFFFFFFF0000000L & v) == 0L) {
            return 4;
        }
        if((0xFFFFFFF800000000L & v) == 0L) {
            return 5;
        }
        if((0xFFFFFC0000000000L & v) == 0L) {
            return 6;
        }
        if((0xFFFE000000000000L & v) == 0L) {
            return 7;
        }
        if((0xFF00000000000000L & v) == 0L) {
            return 8;
        }
        return (v & 0x8000000000000000L) == 0L ? 9 : 10;
    }

    public static int i(int v) [...] // 潜在的解密器

    public void j() {
        if(((OutputStream)this.d) != null) {
            this.m();
        }
    }

    public static f k(OutputStream outputStream0, int v) {
        return new f(outputStream0, new byte[v]);
    }

    public void l(Typeface typeface0) {
        if(Build.VERSION.SDK_INT >= 28) {
            int v = this.a;
            if(v != -1) {
                typeface0 = B.a(typeface0, v, (this.b & 2) != 0);
            }
        }
        C c0 = (C)this.d;
        if(c0.m) {
            c0.l = typeface0;
            TextView textView0 = (TextView)((WeakReference)this.c).get();
            if(textView0 != null) {
                if(textView0.isAttachedToWindow()) {
                    textView0.post(new x(textView0, typeface0, c0.j));
                    return;
                }
                textView0.setTypeface(typeface0, c0.j);
            }
        }
    }

    public void m() {
        OutputStream outputStream0 = (OutputStream)this.d;
        if(outputStream0 == null) {
            throw new l("CodedOutputStream was writing to a flat byte array and ran out of space.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
        }
        outputStream0.write(((byte[])this.c), 0, this.b);
        this.b = 0;
    }

    public void n(int v, int v1) {
        this.z(v, 0);
        this.p(v1);
    }

    public void o(int v, int v1) {
        this.z(v, 0);
        this.p(v1);
    }

    public void p(int v) {
        if(v >= 0) {
            this.x(v);
            return;
        }
        this.y(((long)v));
    }

    public void q(int v, a a0) {
        this.z(v, 2);
        this.r(a0);
    }

    public void r(a a0) {
        this.x(a0.a());
        a0.d(this);
    }

    public void s(int v) {
        if(this.b == this.a) {
            this.m();
        }
        int v1 = this.b;
        this.b = v1 + 1;
        ((byte[])this.c)[v1] = (byte)v;
    }

    public void t(d d0) {
        int v = d0.size();
        int v1 = this.b;
        int v2 = this.a;
        int v3 = v2 - v1;
        byte[] arr_b = (byte[])this.c;
        if(v3 >= v) {
            d0.l(0, v1, v, arr_b);
            this.b += v;
            return;
        }
        d0.l(0, v1, v3, arr_b);
        int v4 = v - v3;
        this.b = v2;
        this.m();
        if(v4 <= v2) {
            d0.l(v3, 0, v4, arr_b);
            this.b = v4;
            return;
        }
        if(v3 < 0) {
            throw new IndexOutOfBoundsException("Source offset < 0: " + v3);
        }
        if(v4 < 0) {
            throw new IndexOutOfBoundsException("Length < 0: " + v4);
        }
        int v5 = v3 + v4;
        if(v5 > d0.size()) {
            throw new IndexOutOfBoundsException("Source end offset exceeded: " + v5);
        }
        if(v4 > 0) {
            d0.w(((OutputStream)this.d), v3, v4);
        }
    }

    public void u(byte[] arr_b) {
        int v = this.b;
        int v1 = this.a;
        int v2 = v1 - v;
        byte[] arr_b1 = (byte[])this.c;
        if(v2 >= arr_b.length) {
            System.arraycopy(arr_b, 0, arr_b1, v, arr_b.length);
            this.b += arr_b.length;
            return;
        }
        System.arraycopy(arr_b, 0, arr_b1, v, v2);
        int v3 = arr_b.length - v2;
        this.b = v1;
        this.m();
        if(v3 <= v1) {
            System.arraycopy(arr_b, v2, arr_b1, 0, v3);
            this.b = v3;
            return;
        }
        ((OutputStream)this.d).write(arr_b, v2, v3);
    }

    public void v(int v) {
        this.s(v & 0xFF);
        this.s(v >> 8 & 0xFF);
        this.s(v >> 16 & 0xFF);
        this.s(v >> 24 & 0xFF);
    }

    public void w(long v) {
        this.s(((int)v) & 0xFF);
        this.s(((int)(v >> 8)) & 0xFF);
        this.s(((int)(v >> 16)) & 0xFF);
        this.s(((int)(v >> 24)) & 0xFF);
        this.s(((int)(v >> 0x20)) & 0xFF);
        this.s(((int)(v >> 40)) & 0xFF);
        this.s(((int)(v >> 0x30)) & 0xFF);
        this.s(((int)(v >> 56)) & 0xFF);
    }

    public void x(int v) {
        while((v & 0xFFFFFF80) != 0) {
            this.s(v & 0x7F | 0x80);
            v >>>= 7;
        }
        this.s(v);
    }

    public void y(long v) {
        while((0xFFFFFFFFFFFFFF80L & v) != 0L) {
            this.s(((int)v) & 0x7F | 0x80);
            v >>>= 7;
        }
        this.s(((int)v));
    }

    public void z(int v, int v1) {
        this.x(v << 3 | v1);
    }
}

