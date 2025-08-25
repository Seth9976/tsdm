package h1;

import I1.u;
import S0.d;
import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.app.Application;
import android.content.SharedPreferences.Editor;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.r;

public final class i implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {
    public final d a;
    public final j b;

    public i(j j0, d d0) {
        this.b = j0;
        this.a = d0;
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public final void a(r r0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public final void b(r r0) {
        this.onActivityDestroyed(this.a);
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public final void c(r r0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public final void e(r r0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public final void f(r r0) {
        this.onActivityStopped(this.a);
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public final void g(r r0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity0, Bundle bundle0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity0) {
        if(this.a == activity0 && activity0.getApplicationContext() != null) {
            ((Application)activity0.getApplicationContext()).unregisterActivityLifecycleCallbacks(this);
        }
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity0, Bundle bundle0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity0) {
        h1.r r0;
        if(this.a == activity0) {
            h h0 = (h)this.b.j.l;
            synchronized(h0.t) {
                u u0 = h0.s;
                if(u0 == null) {
                    return;
                }
                r0 = (h1.r)u0.j;
            }
            a a0 = h0.l;
            a0.getClass();
            switch(P.i.b((r0 == null ? 2 : 1))) {
                case 0: {
                    a0.a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().putString("flutter_image_picker_type", "image").apply();
                    break;
                }
                case 1: {
                    a0.a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().putString("flutter_image_picker_type", "video").apply();
                }
            }
            if(r0 != null) {
                SharedPreferences.Editor sharedPreferences$Editor0 = h0.l.a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit();
                Double double0 = r0.a;
                if(double0 != null) {
                    sharedPreferences$Editor0.putLong("flutter_image_picker_max_width", Double.doubleToRawLongBits(((double)double0)));
                }
                Double double1 = r0.b;
                if(double1 != null) {
                    sharedPreferences$Editor0.putLong("flutter_image_picker_max_height", Double.doubleToRawLongBits(((double)double1)));
                }
                sharedPreferences$Editor0.putInt("flutter_image_picker_image_quality", r0.c.intValue());
                sharedPreferences$Editor0.apply();
            }
            Uri uri0 = h0.r;
            if(uri0 != null) {
                h0.l.a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().putString("flutter_image_picker_pending_image_uri", uri0.getPath()).apply();
            }
        }
    }
}

