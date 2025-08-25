package S0;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings.Global;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.k;

public final class n extends ContentObserver {
    public final int a;
    public final Object b;

    public n(Object object0, Handler handler0, int v) {
        this.a = v;
        this.b = object0;
        super(handler0);
    }

    @Override  // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return this.a == 0 ? true : super.deliverSelfNotifications();
    }

    @Override  // android.database.ContentObserver
    public final void onChange(boolean z) {
        if(this.a != 0) {
            this.onChange(z, null);
            return;
        }
        super.onChange(z);
        p p0 = (p)this.b;
        if(p0.p != null) {
            p0.d();
        }
    }

    @Override  // android.database.ContentObserver
    public void onChange(boolean z, Uri uri0) {
        if(this.a != 1) {
            super.onChange(z, uri0);
            return;
        }
        k k0 = (k)this.b;
        if(!k0.t) {
            if(Settings.Global.getFloat(k0.f, "transition_animation_scale", 1.0f) == 0.0f) {
                k0.k |= 4;
            }
            else {
                k0.k &= -5;
            }
            ((FlutterJNI)k0.b.k).setAccessibilityFeatures(k0.k);
        }
    }
}

