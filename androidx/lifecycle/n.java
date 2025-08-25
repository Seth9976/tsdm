package androidx.lifecycle;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build.VERSION;
import android.os.Bundle;
import z1.i;

public final class n extends g {
    @Override  // androidx.lifecycle.g
    public void onActivityCreated(Activity activity0, Bundle bundle0) {
        i.e(activity0, "activity");
        if(Build.VERSION.SDK_INT >= 29) {
            a.Companion.getClass();
            activity0.registerActivityLifecycleCallbacks(new a());
        }
        FragmentManager fragmentManager0 = activity0.getFragmentManager();
        if(fragmentManager0.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager0.beginTransaction().add(new B(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager0.executePendingTransactions();
        }
    }
}

