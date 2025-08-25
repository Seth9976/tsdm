package io.flutter.view;

import B2.a;
import I1.u;
import S0.p;
import android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener;
import io.flutter.embedding.engine.FlutterJNI;

public final class b implements AccessibilityManager.AccessibilityStateChangeListener {
    public final k a;

    public b(k k0) {
        this.a = k0;
    }

    @Override  // android.view.accessibility.AccessibilityManager$AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        k k0 = this.a;
        if(!k0.t) {
            boolean z1 = false;
            u u0 = k0.b;
            if(z) {
                u0.l = k0.u;
                ((FlutterJNI)u0.k).setAccessibilityDelegate(k0.u);
                ((FlutterJNI)u0.k).setSemanticsEnabled(true);
            }
            else {
                k0.h(false);
                u0.l = null;
                ((FlutterJNI)u0.k).setAccessibilityDelegate(null);
                ((FlutterJNI)u0.k).setSemanticsEnabled(false);
            }
            a a0 = k0.r;
            if(a0 != null) {
                boolean z2 = k0.c.isTouchExplorationEnabled();
                p p0 = (p)a0.j;
                if(!p0.p.b.a.getIsSoftwareRenderingEnabled()) {
                    if(!z && !z2) {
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

