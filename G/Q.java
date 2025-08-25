package G;

import a.a;
import android.os.Build.VERSION;
import android.view.View.OnApplyWindowInsetsListener;
import android.view.View;
import android.view.WindowInsets;

public final class q implements View.OnApplyWindowInsetsListener {
    public N a;
    public final View b;
    public final i c;

    public q(View view0, i i0) {
        this.b = view0;
        this.c = i0;
        super();
        this.a = null;
    }

    @Override  // android.view.View$OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view0, WindowInsets windowInsets0) {
        N n0 = N.c(windowInsets0, view0);
        int v = Build.VERSION.SDK_INT;
        i i0 = this.c;
        if(v < 30) {
            r.a(windowInsets0, this.b);
            if(n0.equals(this.a)) {
                ((a)i0).a(n0);
                return n0.b();
            }
        }
        this.a = n0;
        ((a)i0).a(n0);
        if(v >= 30) {
            return n0.b();
        }
        p.b(view0);
        return n0.b();
    }
}

