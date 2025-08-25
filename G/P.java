package G;

import android.view.View;
import android.view.WindowInsets;

public abstract class p {
    public static WindowInsets a(View view0, WindowInsets windowInsets0) {
        return view0.dispatchApplyWindowInsets(windowInsets0);
    }

    public static void b(View view0) {
        view0.requestApplyInsets();
    }
}

