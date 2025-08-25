package i0;

import A2.l;
import S1.b;
import android.app.Activity;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import n1.y;
import z1.i;

public final class e {
    public final ClassLoader a;
    public final b b;
    public final b c;

    public e(ClassLoader classLoader0, b b0) {
        this.a = classLoader0;
        this.b = b0;
        this.c = new b(classLoader0);
    }

    public final WindowLayoutComponent a() {
        b b0 = this.c;
        b0.getClass();
        boolean z = false;
        try {
            i.d(b0.a.loadClass("androidx.window.extensions.WindowExtensionsProvider"), "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
        }
        catch(ClassNotFoundException | NoClassDefFoundError unused_ex) {
            goto label_11;
        }
        if(y.v("WindowExtensionsProvider#getWindowExtensions is not valid", new l(b0, 23)) && y.v("WindowExtensions#getWindowLayoutComponent is not valid", new d(this, 3)) && y.v("FoldingFeature class is not valid", new d(this, 0))) {
            int v = f0.e.a();
            if(v == 1) {
                z = this.b();
            }
            else if(2 <= v && v <= 0x7FFFFFFF && this.b() && y.v("WindowLayoutComponent#addWindowLayoutInfoListener(android.content.Context, androidx.window.extensions.core.util.function.Consumer) is not valid", new d(this, 2))) {
                z = true;
            }
        }
    label_11:
        if(z) {
            try {
                return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
            }
            catch(UnsupportedOperationException unused_ex) {
            }
        }
        return null;
    }

    public final boolean b() {
        return y.v(("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid"), new d(this, 1));
    }
}

