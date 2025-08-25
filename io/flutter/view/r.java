package io.flutter.view;

import android.hardware.display.DisplayManager.DisplayListener;
import android.hardware.display.DisplayManager;

public final class r implements DisplayManager.DisplayListener {
    public final DisplayManager a;
    public final t b;

    public r(t t0, DisplayManager displayManager0) {
        this.b = t0;
        this.a = displayManager0;
    }

    @Override  // android.hardware.display.DisplayManager$DisplayListener
    public final void onDisplayAdded(int v) {
    }

    @Override  // android.hardware.display.DisplayManager$DisplayListener
    public final void onDisplayChanged(int v) {
        if(v == 0) {
            float f = this.a.getDisplay(0).getRefreshRate();
            this.b.a = (long)(1000000000.0 / ((double)f));
            this.b.b.setRefreshRateFPS(f);
        }
    }

    @Override  // android.hardware.display.DisplayManager$DisplayListener
    public final void onDisplayRemoved(int v) {
    }
}

