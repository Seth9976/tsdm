import N0.b;
import android.os.Build.VERSION;
import c1.v;

public final class a implements y1.a {
    public final int i;

    public a(int v) {
        this.i = v;
        super();
    }

    @Override  // y1.a
    public final Object d() {
        switch(this.i) {
            case 0: {
                return new v();  // 初始化器: Ljava/lang/Object;-><init>()V
            }
            case 1: {
                return Build.VERSION.SDK_INT < 23 ? 0 : 0x2000000;
            }
            case 2: {
                return new b();  // 初始化器: Ljava/lang/Object;-><init>()V
            }
            case 3: {
                return new j1.b(1);
            }
            default: {
                return new t0.b();  // 初始化器: Ljava/lang/Object;-><init>()V
            }
        }
    }
}

