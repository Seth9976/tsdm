package l0;

import F.a;
import I1.u;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import androidx.window.layout.adapter.sidecar.DistinctElementSidecarCallback;
import androidx.window.layout.adapter.sidecar.SidecarCompat.TranslatingCallback;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarInterface.SidecarCallback;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import b1.e;
import i0.j;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;

public final class i {
    public final SidecarInterface a;
    public final f b;
    public final LinkedHashMap c;
    public final LinkedHashMap d;
    public u e;

    public i(Context context0) {
        z1.i.e(context0, "context");
        SidecarInterface sidecarInterface0 = g.a(context0);
        f f0 = new f();
        super();
        this.a = sidecarInterface0;
        this.b = f0;
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
    }

    public final j a(Activity activity0) {
        SidecarDeviceState sidecarDeviceState0;
        IBinder iBinder0;
        Window window0 = activity0.getWindow();
        SidecarWindowLayoutInfo sidecarWindowLayoutInfo0 = null;
        if(window0 == null) {
            iBinder0 = null;
        }
        else {
            WindowManager.LayoutParams windowManager$LayoutParams0 = window0.getAttributes();
            iBinder0 = windowManager$LayoutParams0 == null ? null : windowManager$LayoutParams0.token;
        }
        if(iBinder0 == null) {
            return new j(n1.u.i);
        }
        SidecarInterface sidecarInterface0 = this.a;
        if(sidecarInterface0 != null) {
            sidecarWindowLayoutInfo0 = sidecarInterface0.getWindowLayoutInfo(iBinder0);
        }
        SidecarInterface sidecarInterface1 = this.a;
        if(sidecarInterface1 == null) {
            sidecarDeviceState0 = new SidecarDeviceState();
        }
        else {
            sidecarDeviceState0 = sidecarInterface1.getDeviceState();
            if(sidecarDeviceState0 == null) {
                sidecarDeviceState0 = new SidecarDeviceState();
                return this.b.c(sidecarWindowLayoutInfo0, sidecarDeviceState0);
            }
        }
        return this.b.c(sidecarWindowLayoutInfo0, sidecarDeviceState0);
    }

    public final void b(Activity activity0) {
        IBinder iBinder0;
        Window window0 = activity0.getWindow();
        if(window0 == null) {
            iBinder0 = null;
        }
        else {
            WindowManager.LayoutParams windowManager$LayoutParams0 = window0.getAttributes();
            iBinder0 = windowManager$LayoutParams0 == null ? null : windowManager$LayoutParams0.token;
        }
        if(iBinder0 != null) {
            SidecarInterface sidecarInterface0 = this.a;
            if(sidecarInterface0 != null) {
                sidecarInterface0.onWindowLayoutChangeListenerRemoved(iBinder0);
            }
            LinkedHashMap linkedHashMap0 = this.d;
            if(((a)linkedHashMap0.get(activity0)) != null) {
                linkedHashMap0.remove(activity0);
            }
            u u0 = this.e;
            if(u0 != null) {
                ReentrantLock reentrantLock0 = (ReentrantLock)u0.k;
                reentrantLock0.lock();
                try {
                    ((WeakHashMap)u0.l).put(activity0, null);
                }
                finally {
                    reentrantLock0.unlock();
                }
            }
            this.c.remove(iBinder0);
            if(this.c.size() == 1) {
                SidecarInterface sidecarInterface1 = this.a;
                if(sidecarInterface1 != null) {
                    sidecarInterface1.onDeviceStateListenersChanged(true);
                }
            }
        }
    }

    public final void c(IBinder iBinder0, Activity activity0) {
        LinkedHashMap linkedHashMap0 = this.c;
        linkedHashMap0.put(iBinder0, activity0);
        SidecarInterface sidecarInterface0 = this.a;
        if(sidecarInterface0 != null) {
            sidecarInterface0.onWindowLayoutChangeListenerAdded(iBinder0);
        }
        if(linkedHashMap0.size() == 1) {
            SidecarInterface sidecarInterface1 = this.a;
            if(sidecarInterface1 != null) {
                sidecarInterface1.onDeviceStateListenersChanged(false);
            }
        }
        u u0 = this.e;
        if(u0 != null) {
            u0.L(activity0, this.a(activity0));
        }
        this.d.get(activity0);
    }

    public final void d(e e0) {
        this.e = new u(e0);
        SidecarInterface sidecarInterface0 = this.a;
        if(sidecarInterface0 != null) {
            SidecarInterface.SidecarCallback sidecarInterface$SidecarCallback0 = new SidecarCompat.TranslatingCallback(this);
            sidecarInterface0.setSidecarCallback(new DistinctElementSidecarCallback(this.b, sidecarInterface$SidecarCallback0));
        }
    }

    public final boolean e() {
        Method method3;
        Method method2;
        Method method1;
        Method method0;
        try {
            SidecarInterface sidecarInterface0 = this.a;
            Class class0 = null;
            if(sidecarInterface0 == null) {
                method0 = null;
            }
            else {
                Class class1 = sidecarInterface0.getClass();
                method0 = class1 == null ? null : class1.getMethod("setSidecarCallback", SidecarInterface.SidecarCallback.class);
            }
            Class class2 = method0 == null ? null : method0.getReturnType();
            Class class3 = Void.TYPE;
            if(z1.i.a(class2, class3)) {
                SidecarInterface sidecarInterface1 = this.a;
                if(sidecarInterface1 != null) {
                    sidecarInterface1.getDeviceState();
                }
                SidecarInterface sidecarInterface2 = this.a;
                if(sidecarInterface2 != null) {
                    sidecarInterface2.onDeviceStateListenersChanged(true);
                }
                SidecarInterface sidecarInterface3 = this.a;
                Class class4 = IBinder.class;
                if(sidecarInterface3 == null) {
                    method1 = null;
                }
                else {
                    Class class5 = sidecarInterface3.getClass();
                    method1 = class5 == null ? null : class5.getMethod("getWindowLayoutInfo", class4);
                }
                if(z1.i.a((method1 == null ? null : method1.getReturnType()), SidecarWindowLayoutInfo.class)) {
                    SidecarInterface sidecarInterface4 = this.a;
                    if(sidecarInterface4 == null) {
                        method2 = null;
                    }
                    else {
                        Class class6 = sidecarInterface4.getClass();
                        method2 = class6 == null ? null : class6.getMethod("onWindowLayoutChangeListenerAdded", class4);
                    }
                    if(z1.i.a((method2 == null ? null : method2.getReturnType()), class3)) {
                        SidecarInterface sidecarInterface5 = this.a;
                        if(sidecarInterface5 == null) {
                            method3 = null;
                        }
                        else {
                            Class class7 = sidecarInterface5.getClass();
                            method3 = class7 == null ? null : class7.getMethod("onWindowLayoutChangeListenerRemoved", class4);
                        }
                        if(method3 != null) {
                            class0 = method3.getReturnType();
                        }
                        if(z1.i.a(class0, class3)) {
                            new SidecarDeviceState().posture = 3;
                            SidecarDisplayFeature sidecarDisplayFeature0 = new SidecarDisplayFeature();
                            Rect rect0 = sidecarDisplayFeature0.getRect();
                            z1.i.d(rect0, "displayFeature.rect");
                            sidecarDisplayFeature0.setRect(rect0);
                            sidecarDisplayFeature0.getType();
                            sidecarDisplayFeature0.setType(1);
                            new SidecarWindowLayoutInfo();
                            return true;
                        }
                    }
                }
            }
        }
        catch(Throwable unused_ex) {
        }
        return false;
    }
}

