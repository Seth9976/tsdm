package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import z1.i;

public final class x extends g {
    public x(y y0) {
        y.this = y0;
        super();
    }

    @Override  // androidx.lifecycle.g
    public void onActivityCreated(Activity activity0, Bundle bundle0) {
        i.e(activity0, "activity");
        if(Build.VERSION.SDK_INT < 29) {
            Fragment fragment0 = activity0.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            i.c(fragment0, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((B)fragment0).i = y.this.p;
        }
    }

    @Override  // androidx.lifecycle.g
    public void onActivityPaused(Activity activity0) {
        i.e(activity0, "activity");
        y y0 = y.this;
        int v = y0.j - 1;
        y0.j = v;
        if(v == 0) {
            Handler handler0 = y0.m;
            i.b(handler0);
            handler0.postDelayed(y0.o, 700L);
        }
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity0, Bundle bundle0) {
        public static final class a extends g {
            public a(y y0) {
                y.this = y0;
                super();
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity0) {
                i.e(activity0, "activity");
                y.this.b();
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity0) {
                i.e(activity0, "activity");
                y y0 = y.this;
                int v = y0.i + 1;
                y0.i = v;
                if(v == 1 && y0.l) {
                    y0.n.e(k.ON_START);
                    y0.l = false;
                }
            }
        }

        i.e(activity0, "activity");
        w.a(activity0, new a(y.this));
    }

    @Override  // androidx.lifecycle.g
    public void onActivityStopped(Activity activity0) {
        i.e(activity0, "activity");
        y y0 = y.this;
        int v = y0.i - 1;
        y0.i = v;
        if(v == 0 && y0.k) {
            y0.n.e(k.ON_STOP);
            y0.l = true;
        }
    }
}

