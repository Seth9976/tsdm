package l0;

import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.List;
import n1.u;
import z1.i;

public abstract class a {
    public static int a(SidecarDeviceState sidecarDeviceState0) {
        i.e(sidecarDeviceState0, "sidecarDeviceState");
        return sidecarDeviceState0.posture;
    }

    public static int b(SidecarDeviceState sidecarDeviceState0) {
        i.e(sidecarDeviceState0, "sidecarDeviceState");
        int v = a.a(sidecarDeviceState0);
        return v < 0 || v > 4 ? 0 : v;
    }

    public static List c(SidecarWindowLayoutInfo sidecarWindowLayoutInfo0) {
        i.e(sidecarWindowLayoutInfo0, "info");
        return sidecarWindowLayoutInfo0.displayFeatures == null ? u.i : sidecarWindowLayoutInfo0.displayFeatures;
    }

    public static void d(SidecarDeviceState sidecarDeviceState0, int v) {
        sidecarDeviceState0.posture = v;
    }
}

