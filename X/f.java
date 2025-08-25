package X;

import android.content.Context;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer.FrameCallback;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.util.Random;

public final class f implements Choreographer.FrameCallback {
    public final ProfileInstallerInitializer a;
    public final Context b;

    public f(ProfileInstallerInitializer profileInstallerInitializer0, Context context0) {
        this.a = profileInstallerInitializer0;
        this.b = context0;
    }

    @Override  // android.view.Choreographer$FrameCallback
    public final void doFrame(long v) {
        this.a.getClass();
        Handler handler0 = Build.VERSION.SDK_INT < 28 ? new Handler(Looper.getMainLooper()) : Handler.createAsync(Looper.getMainLooper());
        int v1 = new Random().nextInt(1000);
        handler0.postDelayed(new g(this.b, 0), ((long)(v1 + 5000)));
    }
}

