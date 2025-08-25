package io.flutter.plugin.editing;

import android.view.View.OnApplyWindowInsetsListener;
import android.view.View;
import android.view.WindowInsets;

public final class a implements View.OnApplyWindowInsetsListener {
    public final ImeSyncDeferringInsetsCallback a;

    public a(ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback0) {
        this.a = imeSyncDeferringInsetsCallback0;
    }

    @Override  // android.view.View$OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view0, WindowInsets windowInsets0) {
        ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback0 = this.a;
        imeSyncDeferringInsetsCallback0.view = view0;
        if(imeSyncDeferringInsetsCallback0.needsSave) {
            imeSyncDeferringInsetsCallback0.lastWindowInsets = windowInsets0;
            imeSyncDeferringInsetsCallback0.needsSave = false;
        }
        return imeSyncDeferringInsetsCallback0.animating ? WindowInsets.CONSUMED : view0.onApplyWindowInsets(windowInsets0);
    }
}

