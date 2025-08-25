package k0;

import G.N;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.view.WindowManager;
import androidx.window.extensions.layout.DisplayFeature;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import i0.b;
import i0.c;
import i0.j;
import i0.k;
import i0.o;
import java.util.ArrayList;
import java.util.List;
import z1.i;

public abstract class e {
    public static c a(k k0, FoldingFeature foldingFeature0) {
        b b1;
        b b0;
        switch(foldingFeature0.getType()) {
            case 1: {
                b0 = b.o;
                break;
            }
            case 2: {
                b0 = b.p;
                break;
            }
            default: {
                return null;
            }
        }
        switch(foldingFeature0.getState()) {
            case 1: {
                b1 = b.m;
                break;
            }
            case 2: {
                b1 = b.n;
                break;
            }
            default: {
                return null;
            }
        }
        Rect rect0 = foldingFeature0.getBounds();
        i.d(rect0, "oemFeature.bounds");
        int v = rect0.left;
        int v1 = rect0.top;
        int v2 = rect0.right;
        int v3 = rect0.bottom;
        if(v > v2) {
            throw new IllegalArgumentException(("Left must be less than or equal to right, left: " + v + ", right: " + v2).toString());
        }
        if(v1 > v3) {
            throw new IllegalArgumentException(("top must be less than or equal to bottom, top: " + v1 + ", bottom: " + v3).toString());
        }
        Rect rect1 = k0.a.a();
        int v4 = v3 - v1;
        if(v4 != 0 || v2 - v != 0) {
            int v5 = v2 - v;
            if((v5 == rect1.width() || v4 == rect1.height()) && (v5 >= rect1.width() || v4 >= rect1.height()) && (v5 != rect1.width() || v4 != rect1.height())) {
                Rect rect2 = foldingFeature0.getBounds();
                i.d(rect2, "oemFeature.bounds");
                return new c(new f0.b(rect2), b0, b1);
            }
        }
        return null;
    }

    public static j b(Context context0, WindowLayoutInfo windowLayoutInfo0) {
        i.e(windowLayoutInfo0, "info");
        int v = Build.VERSION.SDK_INT;
        if(v >= 30) {
            WindowManager windowManager0 = (WindowManager)H.b.k(context0);
            N n0 = N.c(windowManager0.getCurrentWindowMetrics().getWindowInsets(), null);
            Rect rect0 = windowManager0.getCurrentWindowMetrics().getBounds();
            i.d(rect0, "wm.currentWindowMetrics.bounds");
            return e.c(new k(new f0.b(rect0), n0), windowLayoutInfo0);
        }
        if(v < 29 || !(context0 instanceof Activity)) {
            throw new UnsupportedOperationException("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
        }
        return e.c(o.a(((Activity)context0)), windowLayoutInfo0);
    }

    public static j c(k k0, WindowLayoutInfo windowLayoutInfo0) {
        c c0;
        i.e(windowLayoutInfo0, "info");
        List list0 = windowLayoutInfo0.getDisplayFeatures();
        i.d(list0, "info.displayFeatures");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            DisplayFeature displayFeature0 = (DisplayFeature)object0;
            if(displayFeature0 instanceof FoldingFeature) {
                i.d(displayFeature0, "feature");
                c0 = e.a(k0, ((FoldingFeature)displayFeature0));
            }
            else {
                c0 = null;
            }
            if(c0 != null) {
                arrayList0.add(c0);
            }
        }
        return new j(arrayList0);
    }
}

