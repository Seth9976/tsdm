package G;

import android.view.View;
import android.view.WindowInsets;

public abstract class s {
    public static N a(View view0) {
        WindowInsets windowInsets0 = view0.getRootWindowInsets();
        if(windowInsets0 == null) {
            return null;
        }
        N n0 = N.c(windowInsets0, null);
        n0.a.p(n0);
        View view1 = view0.getRootView();
        n0.a.d(view1);
        return n0;
    }
}

