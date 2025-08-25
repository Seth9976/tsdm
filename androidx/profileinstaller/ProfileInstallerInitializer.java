package androidx.profileinstaller;

import X.f;
import a0.b;
import android.content.Context;
import android.os.Build.VERSION;
import android.view.Choreographer;
import java.util.Collections;
import java.util.List;
import z2.d;

public class ProfileInstallerInitializer implements b {
    @Override  // a0.b
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override  // a0.b
    public final Object b(Context context0) {
        if(Build.VERSION.SDK_INT < 24) {
            return new d(24);
        }
        Context context1 = context0.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new f(this, context1));
        return new d(24);
    }
}

