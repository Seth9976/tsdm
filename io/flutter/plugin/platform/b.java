package io.flutter.plugin.platform;

import S0.h;
import android.view.MotionEvent;

public final class b extends h {
    public a o;

    @Override  // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent0) {
        a a0 = this.o;
        if(a0 != null) {
            return (a0.a == null ? false : a0.a.d(motionEvent0, true)) ? true : super.onHoverEvent(motionEvent0);
        }
        return super.onHoverEvent(motionEvent0);
    }
}

