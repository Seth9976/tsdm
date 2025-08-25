package androidx.emoji2.text;

import R.j;
import R.k;
import R.n;
import R.t;
import a0.a;
import a0.b;
import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.r;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class EmojiCompatInitializer implements b {
    @Override  // a0.b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override  // a0.b
    public final Object b(Context context0) {
        t t0 = new t(new n(context0, 0));
        t0.b = 1;
        if(j.k == null) {
            synchronized(j.j) {
                if(j.k == null) {
                    j.k = new j(t0);
                }
            }
        }
        this.c(context0);
        return true;
    }

    public final void c(Context context0) {
        Object object1;
        a a0 = a.c(context0);
        Class class0 = ProcessLifecycleInitializer.class;
        a0.getClass();
        synchronized(a.e) {
            object1 = a0.a.get(class0);
            if(object1 == null) {
                object1 = a0.b(class0, new HashSet());
            }
        }
        androidx.lifecycle.t t0 = ((r)object1).a();
        t0.a(new k(this, t0));
    }
}

