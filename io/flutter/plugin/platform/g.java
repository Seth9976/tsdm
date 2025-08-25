package io.flutter.plugin.platform;

import android.view.SurfaceControl.Builder;

public abstract class g {
    public static void i(SurfaceControl.Builder surfaceControl$Builder0) {
        surfaceControl$Builder0.setFormat(1);
    }

    public static void n(SurfaceControl.Builder surfaceControl$Builder0) {
        surfaceControl$Builder0.setName("Flutter Overlay Surface");
    }

    public static void p(SurfaceControl.Builder surfaceControl$Builder0) {
        surfaceControl$Builder0.setOpaque(false);
    }
}

