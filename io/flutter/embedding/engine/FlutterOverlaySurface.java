package io.flutter.embedding.engine;

import android.view.Surface;
import g.a;

@a
public class FlutterOverlaySurface {
    private final int id;
    private final Surface surface;

    public FlutterOverlaySurface(int v, Surface surface0) {
        this.id = v;
        this.surface = surface0;
    }

    public int getId() {
        return this.id;
    }

    public Surface getSurface() {
        return this.surface;
    }
}

