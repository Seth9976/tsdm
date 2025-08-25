package E;

import S0.p;
import android.app.NotificationChannel;
import android.graphics.ColorSpace.Named;
import android.graphics.ColorSpace;

public abstract class e {
    public static void C() {
    }

    public static void D() {
    }

    public static ColorSpace.Named d() {
        return ColorSpace.Named.SRGB;
    }

    public static ColorSpace e() {
        return ColorSpace.get(ColorSpace.Named.SRGB);
    }

    public static void m() {
    }

    public static void n(p p0) {
        p0.setImportantForAutofill(1);
    }

    public static void o(NotificationChannel notificationChannel0) {
        notificationChannel0.setSound(null, null);
    }

    public static void y() {
    }

    public static void z(NotificationChannel notificationChannel0) {
        notificationChannel0.setBypassDnd(true);
    }
}

