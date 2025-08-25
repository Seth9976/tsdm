package f0;

import androidx.window.extensions.WindowExtensionsProvider;
import z1.t;

public abstract class e {
    static {
        t.a.b(e.class).b();
    }

    public static int a() {
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        }
        catch(NoClassDefFoundError | UnsupportedOperationException unused_ex) {
            return 0;
        }
    }
}

