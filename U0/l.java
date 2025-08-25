package U0;

import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;

public final class l implements e {
    public final Handler a;

    public l() {
        Looper looper0 = Looper.getMainLooper();
        this.a = Build.VERSION.SDK_INT < 28 ? new Handler(looper0) : Handler.createAsync(looper0);
    }

    @Override  // U0.e
    public final void a(c c0) {
        this.a.post(c0);
    }
}

