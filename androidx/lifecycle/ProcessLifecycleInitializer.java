package androidx.lifecycle;

import a0.a;
import a0.b;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
import kotlin.Metadata;
import n1.u;
import z1.i;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "La0/b;", "Landroidx/lifecycle/r;", "<init>", "()V", "lifecycle-process_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class ProcessLifecycleInitializer implements b {
    @Override  // a0.b
    public final List a() {
        return u.i;
    }

    @Override  // a0.b
    public final Object b(Context context0) {
        i.e(context0, "context");
        a a0 = a.c(context0);
        i.d(a0, "getInstance(context)");
        if(!a0.b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name=\'androidx.lifecycle.ProcessLifecycleInitializer\'\n                   android:value=\'androidx.startup\' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if(!o.a.getAndSet(true)) {
            Context context1 = context0.getApplicationContext();
            i.c(context1, "null cannot be cast to non-null type android.app.Application");
            ((Application)context1).registerActivityLifecycleCallbacks(new n());
        }
        () -> this.n.getClass();
        () -> this.n.m = new Handler();
        () -> this.n.n.e(k.ON_CREATE);
        Context context2 = context0.getApplicationContext();
        i.c(context2, "null cannot be cast to non-null type android.app.Application");
        ((Application)context2).registerActivityLifecycleCallbacks(new x(() -> this.n));
        return () -> this.n;
    }
}

