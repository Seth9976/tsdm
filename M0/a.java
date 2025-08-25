package m0;

import G.N;
import H.b;
import android.content.Context;
import android.view.WindowInsets;
import android.view.WindowManager;
import z1.i;

public final class a {
    public static final a a;

    static {
        a.a = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final N a(Context context0) {
        i.e(context0, "context");
        WindowInsets windowInsets0 = ((WindowManager)b.k(context0)).getCurrentWindowMetrics().getWindowInsets();
        i.d(windowInsets0, "context.getSystemService…indowMetrics.windowInsets");
        return N.c(windowInsets0, null);
    }
}

