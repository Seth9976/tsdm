package androidx.window.layout.adapter.sidecar;

import android.os.IBinder;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface.SidecarCallback;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.WeakHashMap;
import l0.a;
import l0.f;
import z1.i;

public class DistinctElementSidecarCallback implements SidecarInterface.SidecarCallback {
    public final Object a;
    public SidecarDeviceState b;
    public final WeakHashMap c;
    public final f d;
    public final SidecarInterface.SidecarCallback e;

    public DistinctElementSidecarCallback(f f0, SidecarInterface.SidecarCallback sidecarInterface$SidecarCallback0) {
        this.a = new Object();
        this.c = new WeakHashMap();
        this.d = f0;
        this.e = sidecarInterface$SidecarCallback0;
    }

    public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState0) {
        if(sidecarDeviceState0 == null) {
            return;
        }
        synchronized(this.a) {
            SidecarDeviceState sidecarDeviceState1 = this.b;
            this.d.getClass();
            if(i.a(sidecarDeviceState1, sidecarDeviceState0) || sidecarDeviceState1 != null && a.b(sidecarDeviceState1) == a.b(sidecarDeviceState0)) {
                return;
            }
            this.b = sidecarDeviceState0;
            this.e.onDeviceStateChanged(sidecarDeviceState0);
        }
    }

    public void onWindowLayoutChanged(IBinder iBinder0, SidecarWindowLayoutInfo sidecarWindowLayoutInfo0) {
        boolean z;
        synchronized(this.a) {
            SidecarWindowLayoutInfo sidecarWindowLayoutInfo1 = (SidecarWindowLayoutInfo)this.c.get(iBinder0);
            this.d.getClass();
            if(i.a(sidecarWindowLayoutInfo1, sidecarWindowLayoutInfo0)) {
                z = true;
            }
            else if(sidecarWindowLayoutInfo1 == null) {
                z = false;
            }
            else if(sidecarWindowLayoutInfo0 != null) {
                z = f.b(a.c(sidecarWindowLayoutInfo1), a.c(sidecarWindowLayoutInfo0));
            }
            else {
                z = false;
            }
            if(z) {
                return;
            }
            this.c.put(iBinder0, sidecarWindowLayoutInfo0);
            this.e.onWindowLayoutChanged(iBinder0, sidecarWindowLayoutInfo0);
        }
    }
}

