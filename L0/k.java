package l0;

import S0.m;
import X.c;
import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import b1.e;
import j0.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import n1.u;

public final class k implements a {
    public final i a;
    public final CopyOnWriteArrayList b;
    public static volatile k c;
    public static final ReentrantLock d;

    static {
        k.d = new ReentrantLock();
    }

    public k(i i0) {
        this.a = i0;
        this.b = new CopyOnWriteArrayList();
        if(i0 != null) {
            i0.d(new e(this, 25));
        }
    }

    @Override  // j0.a
    public final void a(m m0) {
        ReentrantLock reentrantLock0 = k.d;
        __monitor_enter(reentrantLock0);
        try {
            if(this.a != null) {
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: this.b) {
                    j j0 = (j)object0;
                    if(j0.b == m0) {
                        arrayList0.add(j0);
                    }
                }
                this.b.removeAll(arrayList0);
                Iterator iterator1 = arrayList0.iterator();
            alab1:
                while(true) {
                    if(!iterator1.hasNext()) {
                        goto label_30;
                    }
                    Object object1 = iterator1.next();
                    Activity activity0 = ((j)object1).a;
                    CopyOnWriteArrayList copyOnWriteArrayList0 = this.b;
                    if(copyOnWriteArrayList0 == null || !copyOnWriteArrayList0.isEmpty()) {
                        for(Object object2: copyOnWriteArrayList0) {
                            if(((j)object2).a.equals(activity0)) {
                                continue alab1;
                            }
                            if(false) {
                                break;
                            }
                        }
                    }
                    i i0 = this.a;
                    if(i0 != null) {
                        i0.b(activity0);
                    }
                }
            }
            goto label_32;
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(reentrantLock0);
        throw throwable0;
    label_30:
        __monitor_exit(reentrantLock0);
        return;
    label_32:
        __monitor_exit(reentrantLock0);
    }

    @Override  // j0.a
    public final void b(Context context0, c c0, m m0) {
        IBinder iBinder0 = null;
        Activity activity0 = context0 instanceof Activity ? ((Activity)context0) : null;
        u u0 = u.i;
        if(activity0 != null) {
            ReentrantLock reentrantLock0 = k.d;
            reentrantLock0.lock();
            try {
                i i0 = this.a;
                if(i0 == null) {
                    m0.accept(new i0.j(u0));
                    return;
                }
                CopyOnWriteArrayList copyOnWriteArrayList0 = this.b;
                boolean z = false;
                if(copyOnWriteArrayList0 == null || !copyOnWriteArrayList0.isEmpty()) {
                    for(Object object0: copyOnWriteArrayList0) {
                        if(((j)object0).a.equals(activity0)) {
                            z = true;
                            break;
                        }
                        if(false) {
                            break;
                        }
                    }
                }
                j j0 = new j(activity0, c0, m0);
                copyOnWriteArrayList0.add(j0);
                if(z) {
                    Object object1 = null;
                    for(Object object2: copyOnWriteArrayList0) {
                        if(activity0.equals(((j)object2).a)) {
                            object1 = object2;
                            break;
                        }
                    }
                    if(((j)object1) != null) {
                        iBinder0 = ((j)object1).c;
                    }
                    if(iBinder0 != null) {
                        j0.c = iBinder0;
                        j0.b.accept(iBinder0);
                    }
                }
                else {
                    Window window0 = activity0.getWindow();
                    if(window0 != null) {
                        WindowManager.LayoutParams windowManager$LayoutParams0 = window0.getAttributes();
                        if(windowManager$LayoutParams0 != null) {
                            iBinder0 = windowManager$LayoutParams0.token;
                        }
                    }
                    if(iBinder0 == null) {
                        h h0 = new h(i0, activity0);
                        activity0.getWindow().getDecorView().addOnAttachStateChangeListener(h0);
                    }
                    else {
                        i0.c(iBinder0, activity0);
                    }
                }
            }
            finally {
                reentrantLock0.unlock();
            }
            iBinder0 = m1.m.a;
        }
        if(iBinder0 == null) {
            m0.accept(new i0.j(u0));
        }
    }
}

