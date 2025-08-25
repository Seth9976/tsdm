package androidx.window.layout.adapter.sidecar;

import I1.u;
import android.app.Activity;
import android.os.IBinder;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface.SidecarCallback;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import i0.j;
import java.util.Collection;
import kotlin.Metadata;
import l0.f;
import l0.i;

@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001F\u0010\u000B\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010\n\u001A\u00020\tH\u0016¢\u0006\u0004\b\u000B\u0010\f¨\u0006\r"}, d2 = {"androidx/window/layout/adapter/sidecar/SidecarCompat$TranslatingCallback", "Landroidx/window/sidecar/SidecarInterface$SidecarCallback;", "Landroidx/window/sidecar/SidecarDeviceState;", "newDeviceState", "Lm1/m;", "onDeviceStateChanged", "(Landroidx/window/sidecar/SidecarDeviceState;)V", "Landroid/os/IBinder;", "windowToken", "Landroidx/window/sidecar/SidecarWindowLayoutInfo;", "newLayout", "onWindowLayoutChanged", "(Landroid/os/IBinder;Landroidx/window/sidecar/SidecarWindowLayoutInfo;)V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class SidecarCompat.TranslatingCallback implements SidecarInterface.SidecarCallback {
    public final i a;

    public SidecarCompat.TranslatingCallback(i i0) {
        this.a = i0;
    }

    public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState0) {
        IBinder iBinder0;
        z1.i.e(sidecarDeviceState0, "newDeviceState");
        Collection collection0 = this.a.c.values();
        i i0 = this.a;
        for(Object object0: collection0) {
            Activity activity0 = (Activity)object0;
            SidecarWindowLayoutInfo sidecarWindowLayoutInfo0 = null;
            if(activity0 == null) {
                iBinder0 = null;
            }
            else {
                Window window0 = activity0.getWindow();
                if(window0 != null) {
                    WindowManager.LayoutParams windowManager$LayoutParams0 = window0.getAttributes();
                    if(windowManager$LayoutParams0 != null) {
                        iBinder0 = windowManager$LayoutParams0.token;
                    }
                }
            }
            if(iBinder0 != null) {
                SidecarInterface sidecarInterface0 = i0.a;
                if(sidecarInterface0 != null) {
                    sidecarWindowLayoutInfo0 = sidecarInterface0.getWindowLayoutInfo(iBinder0);
                }
            }
            u u0 = i0.e;
            if(u0 != null) {
                u0.L(activity0, i0.b.c(sidecarWindowLayoutInfo0, sidecarDeviceState0));
            }
        }
    }

    public void onWindowLayoutChanged(IBinder iBinder0, SidecarWindowLayoutInfo sidecarWindowLayoutInfo0) {
        SidecarDeviceState sidecarDeviceState0;
        z1.i.e(iBinder0, "windowToken");
        z1.i.e(sidecarWindowLayoutInfo0, "newLayout");
        Activity activity0 = (Activity)this.a.c.get(iBinder0);
        if(activity0 == null) {
            Log.w("SidecarCompat", "Unable to resolve activity from window token. Missing a call to #onWindowLayoutChangeListenerAdded()?");
            return;
        }
        f f0 = this.a.b;
        SidecarInterface sidecarInterface0 = this.a.a;
        if(sidecarInterface0 == null) {
            sidecarDeviceState0 = new SidecarDeviceState();
        }
        else {
            sidecarDeviceState0 = sidecarInterface0.getDeviceState();
            if(sidecarDeviceState0 == null) {
                sidecarDeviceState0 = new SidecarDeviceState();
            }
        }
        j j0 = f0.c(sidecarWindowLayoutInfo0, sidecarDeviceState0);
        u u0 = this.a.e;
        if(u0 != null) {
            u0.L(activity0, j0);
        }
    }
}

