package io.flutter.view;

import android.hardware.display.DisplayManager;
import io.flutter.embedding.engine.FlutterJNI;
import j..util.Objects;

public final class t {
    public long a;
    public final FlutterJNI b;
    public s c;
    public final a d;
    public static t e;
    public static r f;

    public t(FlutterJNI flutterJNI0) {
        this.a = -1L;
        this.c = new s(this, 0L);
        this.d = new a(this);
        this.b = flutterJNI0;
    }

    public static t a(DisplayManager displayManager0, FlutterJNI flutterJNI0) {
        if(t.e == null) {
            t.e = new t(flutterJNI0);
        }
        if(t.f == null) {
            t t0 = t.e;
            Objects.requireNonNull(t0);
            r r0 = new r(t0, displayManager0);
            t.f = r0;
            displayManager0.registerDisplayListener(r0, null);
        }
        if(t.e.a == -1L) {
            float f = displayManager0.getDisplay(0).getRefreshRate();
            t.e.a = (long)(1000000000.0 / ((double)f));
            flutterJNI0.setRefreshRateFPS(f);
        }
        return t.e;
    }
}

