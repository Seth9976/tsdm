package io.flutter.plugin.platform;

import Z1.e;
import android.view.View.OnSystemUiVisibilityChangeListener;
import android.view.View;

public final class c implements View.OnSystemUiVisibilityChangeListener {
    public final View a;
    public final e b;

    public c(e e0, View view0) {
        this.b = e0;
        this.a = view0;
    }

    @Override  // android.view.View$OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int v) {
        h1.c c0 = new h1.c(v, 2, this);
        this.a.post(c0);
    }
}

