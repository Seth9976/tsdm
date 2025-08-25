package io.flutter.view;

import B2.a;
import S0.p;
import android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener;
import android.view.accessibility.AccessibilityManager;

public final class c implements AccessibilityManager.TouchExplorationStateChangeListener {
    public final AccessibilityManager a;
    public final k b;

    public c(k k0, AccessibilityManager accessibilityManager0) {
        this.b = k0;
        this.a = accessibilityManager0;
    }

    @Override  // android.view.accessibility.AccessibilityManager$TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        boolean z1 = false;
        k k0 = this.b;
        if(!k0.t) {
            if(!z) {
                k0.h(false);
                g g0 = k0.n;
                if(g0 != null) {
                    k0.f(g0.b, 0x100);
                    k0.n = null;
                }
            }
            a a0 = k0.r;
            if(a0 != null) {
                boolean z2 = this.a.isEnabled();
                p p0 = (p)a0.j;
                if(!p0.p.b.a.getIsSoftwareRenderingEnabled()) {
                    if(!z2 && !z) {
                        z1 = true;
                    }
                    p0.setWillNotDraw(z1);
                    return;
                }
                p0.setWillNotDraw(false);
            }
        }
    }
}

