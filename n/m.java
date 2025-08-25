package n;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;

public class m {
    public final Context a;
    public final i b;
    public final boolean c;
    public final int d;
    public View e;
    public int f;
    public boolean g;
    public n h;
    public k i;
    public l j;
    public final l k;

    public m(int v, Context context0, View view0, i i0, boolean z) {
        this.f = 0x800003;
        this.k = () -> {
            this.i = null;
            l l0 = this.j;
            if(l0 != null) {
                l0.onDismiss();
            }
        };
        this.a = context0;
        this.b = i0;
        this.e = view0;
        this.c = z;
        this.d = v;
    }

    public final k a() {
        if(this.i == null) {
            Context context0 = this.a;
            Display display0 = ((WindowManager)context0.getSystemService("window")).getDefaultDisplay();
            Point point0 = new Point();
            display0.getRealSize(point0);
            f f0 = Math.min(point0.x, point0.y) >= context0.getResources().getDimensionPixelSize(0x7F060016) ? new f(context0, this.e, this.d, this.c) : new r(this.d, this.a, this.e, this.b, this.c);  // dimen:abc_cascading_menus_min_smallest_width
            f0.l(this.b);
            f0.r(this.k);
            f0.n(this.e);
            f0.f(this.h);
            f0.o(this.g);
            f0.p(this.f);
            this.i = f0;
        }
        return this.i;
    }

    public final boolean b() {
        return this.i != null && this.i.h();
    }

    // 检测为 Lambda 实现
    public void c() [...]

    public final void d(int v, int v1, boolean z, boolean z1) {
        k k0 = this.a();
        k0.s(z1);
        if(z) {
            if((Gravity.getAbsoluteGravity(this.f, this.e.getLayoutDirection()) & 7) == 5) {
                v -= this.e.getWidth();
            }
            k0.q(v);
            k0.t(v1);
            int v2 = (int)(this.a.getResources().getDisplayMetrics().density * 48.0f / 2.0f);
            k0.i = new Rect(v - v2, v1 - v2, v + v2, v1 + v2);
        }
        k0.c();
    }
}

