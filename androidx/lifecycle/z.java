package androidx.lifecycle;

import C2.X;
import android.app.Activity;
import z1.i;

public abstract class z {
    public static void a(Activity activity0, k k0) {
        i.e(k0, "event");
        if(activity0 instanceof r) {
            t t0 = ((r)activity0).a();
            if(X.l(t0)) {
                t0.e(k0);
            }
        }
    }
}

