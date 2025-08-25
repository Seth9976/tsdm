package F0;

import L0.a;
import U0.g;
import android.os.Handler;
import android.os.Looper;
import b1.k;
import c1.o;
import c1.p;
import java.nio.ByteBuffer;

public final class l implements o {
    public final int a;
    public final Object b;
    public final Object c;

    public l(l l0) {
        this.a = 0;
        super();
        this.b = l0;
        this.c = new Handler(Looper.getMainLooper());
    }

    public l(Object object0, Object object1, int v) {
        this.a = v;
        this.c = object0;
        this.b = object1;
        super();
    }

    // 检测为 Lambda 实现
    @Override  // c1.o
    public final void a(String s, String s1, Object object0) [...]

    @Override  // c1.o
    public final void b(Object object0) {
        switch(this.a) {
            case 0: {
                j j0 = new j(this, object0, 0);
                ((Handler)this.c).post(j0);
                return;
            }
            case 1: {
                ((k)this.c).b = (byte[])this.b;
                return;
            }
            default: {
                ByteBuffer byteBuffer0 = ((p)((a)this.c).k).c.b(object0);
                ((g)this.b).a(byteBuffer0);
            }
        }
    }

    @Override  // c1.o
    public final void c() {
        switch(this.a) {
            case 0: {
                F0.k k0 = new F0.k(this, 0);
                ((Handler)this.c).post(k0);
                return;
            }
            case 1: {
                break;
            }
            default: {
                ((g)this.b).a(null);
                break;
            }
        }
    }

    private final void d() {
    }
}

