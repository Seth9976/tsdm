package io.flutter.plugin.platform;

import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.WindowManager;
import android.view.WindowMetrics;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

public final class p implements WindowManager {
    public final WindowManager i;
    public final j j;

    public p(WindowManager windowManager0, j j0) {
        this.i = windowManager0;
        this.j = j0;
    }

    @Override  // android.view.WindowManager
    public final void addCrossWindowBlurEnabledListener(Executor executor0, Consumer consumer0) {
        this.i.addCrossWindowBlurEnabledListener(executor0, consumer0);
    }

    @Override  // android.view.WindowManager
    public final void addCrossWindowBlurEnabledListener(Consumer consumer0) {
        this.i.addCrossWindowBlurEnabledListener(consumer0);
    }

    @Override  // android.view.ViewManager
    public final void addView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        j j0 = this.j;
        if(j0 == null) {
            Log.w("PlatformViewsController", "Embedded view called addView while detached from presentation");
            return;
        }
        j0.addView(view0, viewGroup$LayoutParams0);
    }

    @Override  // android.view.WindowManager
    public final WindowMetrics getCurrentWindowMetrics() {
        return this.i.getCurrentWindowMetrics();
    }

    @Override  // android.view.WindowManager
    public final Display getDefaultDisplay() {
        return this.i.getDefaultDisplay();
    }

    @Override  // android.view.WindowManager
    public final WindowMetrics getMaximumWindowMetrics() {
        return this.i.getMaximumWindowMetrics();
    }

    @Override  // android.view.WindowManager
    public final boolean isCrossWindowBlurEnabled() {
        return this.i.isCrossWindowBlurEnabled();
    }

    @Override  // android.view.WindowManager
    public final void removeCrossWindowBlurEnabledListener(Consumer consumer0) {
        this.i.removeCrossWindowBlurEnabledListener(consumer0);
    }

    @Override  // android.view.ViewManager
    public final void removeView(View view0) {
        j j0 = this.j;
        if(j0 == null) {
            Log.w("PlatformViewsController", "Embedded view called removeView while detached from presentation");
            return;
        }
        j0.removeView(view0);
    }

    @Override  // android.view.WindowManager
    public final void removeViewImmediate(View view0) {
        j j0 = this.j;
        if(j0 == null) {
            Log.w("PlatformViewsController", "Embedded view called removeViewImmediate while detached from presentation");
            return;
        }
        view0.clearAnimation();
        j0.removeView(view0);
    }

    @Override  // android.view.ViewManager
    public final void updateViewLayout(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        j j0 = this.j;
        if(j0 == null) {
            Log.w("PlatformViewsController", "Embedded view called updateViewLayout while detached from presentation");
            return;
        }
        j0.updateViewLayout(view0, viewGroup$LayoutParams0);
    }
}

