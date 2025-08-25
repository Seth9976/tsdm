package R;

import D.f;
import D.g;
import D.l;
import D.m;
import E1.C;
import F0.k;
import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Handler;
import b.a;
import j..util.DesugarCollections;
import j..util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import z2.d;

public final class s implements i {
    public final Context a;
    public final g b;
    public final d c;
    public final Object d;
    public Handler e;
    public ThreadPoolExecutor f;
    public ThreadPoolExecutor g;
    public a h;

    public s(Context context0, g g0) {
        this.d = new Object();
        C.m(context0, "Context cannot be null");
        this.a = context0.getApplicationContext();
        this.b = g0;
        this.c = t.d;
    }

    @Override  // R.i
    public final void a(a a0) {
        synchronized(this.d) {
            this.h = a0;
        }
        this.c();
    }

    public final void b() {
        synchronized(this.d) {
            this.h = null;
            Handler handler0 = this.e;
            if(handler0 != null) {
                handler0.removeCallbacks(null);
            }
            this.e = null;
            ThreadPoolExecutor threadPoolExecutor0 = this.g;
            if(threadPoolExecutor0 != null) {
                threadPoolExecutor0.shutdown();
            }
            this.f = null;
            this.g = null;
        }
    }

    public final void c() {
        synchronized(this.d) {
            if(this.h == null) {
                return;
            }
            if(this.f == null) {
                R.a a0 = new R.a("emojiCompat");
                ThreadPoolExecutor threadPoolExecutor0 = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), a0);
                threadPoolExecutor0.allowCoreThreadTimeOut(true);
                this.g = threadPoolExecutor0;
                this.f = threadPoolExecutor0;
            }
            this.f.execute(new k(this, 2));
        }
    }

    public final m d() {
        int v;
        l l0;
        try {
            this.c.getClass();
            ArrayList arrayList0 = new ArrayList(1);
            Objects.requireNonNull(this.b);
            arrayList0.add(this.b);
            List list0 = DesugarCollections.unmodifiableList(arrayList0);
            l0 = f.a(this.a, list0);
            v = l0.a;
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            throw new RuntimeException("provider not found", packageManager$NameNotFoundException0);
        }
        if(v != 0) {
            throw new RuntimeException("fetchFonts failed (" + v + ")");
        }
        m[] arr_m = (m[])((List)l0.b).get(0);
        if(arr_m == null || arr_m.length == 0) {
            throw new RuntimeException("fetchFonts failed (empty result)");
        }
        return arr_m[0];
    }
}

