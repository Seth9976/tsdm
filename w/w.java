package w;

import android.app.Notification.Action.Builder;
import android.app.Notification.Builder;
import android.app.RemoteInput.Builder;
import android.graphics.Insets;

public abstract class w {
    public static Insets a(int v, int v1, int v2, int v3) {
        return Insets.of(v, v1, v2, v3);
    }

    public static void b(Notification.Builder notification$Builder0, boolean z) {
        notification$Builder0.setAllowSystemGeneratedContextualActions(z);
    }

    public static void c(Notification.Builder notification$Builder0) {
        notification$Builder0.setBubbleMetadata(null);
    }

    public static void d(Notification.Action.Builder notification$Action$Builder0, boolean z) {
        notification$Action$Builder0.setContextual(z);
    }

    public static void e(RemoteInput.Builder remoteInput$Builder0) {
        remoteInput$Builder0.setEditChoicesBeforeSending(0);
    }
}

