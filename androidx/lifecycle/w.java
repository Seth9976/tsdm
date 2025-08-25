package androidx.lifecycle;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import z1.i;

public abstract class w {
    public static final void a(Activity activity0, Application.ActivityLifecycleCallbacks application$ActivityLifecycleCallbacks0) {
        i.e(activity0, "activity");
        i.e(application$ActivityLifecycleCallbacks0, "callback");
        activity0.registerActivityLifecycleCallbacks(application$ActivityLifecycleCallbacks0);
    }
}

