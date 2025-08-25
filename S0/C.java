package S0;

import android.util.Log;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import b1.b;
import java.util.HashMap;

public final class c implements OnBackAnimationCallback {
    public final d a;

    public c(d d0) {
        this.a = d0;
    }

    @Override  // android.window.OnBackAnimationCallback
    public final void onBackCancelled() {
        d d0 = this.a;
        if(d0.k("cancelBackGesture")) {
            g g0 = d0.j;
            g0.c();
            T0.c c0 = g0.b;
            if(c0 != null) {
                c0.j.a.a("cancelBackGesture", null, null);
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "Invoked cancelBackGesture() before FlutterFragment was attached to an Activity.");
        }
    }

    @Override  // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        d d0 = this.a;
        if(d0.k("commitBackGesture")) {
            g g0 = d0.j;
            g0.c();
            T0.c c0 = g0.b;
            if(c0 != null) {
                c0.j.a.a("commitBackGesture", null, null);
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "Invoked commitBackGesture() before FlutterFragment was attached to an Activity.");
        }
    }

    @Override  // android.window.OnBackAnimationCallback
    public final void onBackProgressed(BackEvent backEvent0) {
        d d0 = this.a;
        if(d0.k("updateBackGestureProgress")) {
            g g0 = d0.j;
            g0.c();
            T0.c c0 = g0.b;
            if(c0 != null) {
                c0.j.getClass();
                HashMap hashMap0 = b.a(backEvent0);
                c0.j.a.a("updateBackGestureProgress", hashMap0, null);
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "Invoked updateBackGestureProgress() before FlutterFragment was attached to an Activity.");
        }
    }

    @Override  // android.window.OnBackAnimationCallback
    public final void onBackStarted(BackEvent backEvent0) {
        d d0 = this.a;
        if(d0.k("startBackGesture")) {
            g g0 = d0.j;
            g0.c();
            T0.c c0 = g0.b;
            if(c0 != null) {
                c0.j.getClass();
                HashMap hashMap0 = b.a(backEvent0);
                c0.j.a.a("startBackGesture", hashMap0, null);
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "Invoked startBackGesture() before FlutterFragment was attached to an Activity.");
        }
    }
}

