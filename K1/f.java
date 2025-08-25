package k1;

import I1.u;
import S0.d;
import Y0.b;
import Z0.a;
import android.util.Log;
import o.M0;

public final class f implements b, a {
    public u i;

    @Override  // Z0.a
    public final void onAttachedToActivity(Z0.b b0) {
        u u0 = this.i;
        if(u0 == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
            return;
        }
        u0.l = (d)((M0)b0).j;
    }

    @Override  // Y0.b
    public final void onAttachedToEngine(Y0.a a0) {
        u u0 = new u(a0.a);
        this.i = u0;
        d2.b.l(a0.b, u0);
    }

    @Override  // Z0.a
    public final void onDetachedFromActivity() {
        u u0 = this.i;
        if(u0 == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
            return;
        }
        u0.l = null;
    }

    @Override  // Z0.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.onDetachedFromActivity();
    }

    @Override  // Y0.b
    public final void onDetachedFromEngine(Y0.a a0) {
        if(this.i == null) {
            Log.wtf("UrlLauncherPlugin", "Already detached from the engine.");
            return;
        }
        d2.b.l(a0.b, null);
        this.i = null;
    }

    @Override  // Z0.a
    public final void onReattachedToActivityForConfigChanges(Z0.b b0) {
        this.onAttachedToActivity(b0);
    }
}

