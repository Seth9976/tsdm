package K;

import android.app.Notification.Action.Builder;
import android.app.Notification.Builder;
import android.app.NotificationManager;
import android.icu.text.DecimalFormatSymbols;
import java.util.Locale;

public abstract class i {
    public static boolean a(NotificationManager notificationManager0) {
        return notificationManager0.areNotificationsEnabled();
    }

    public static DecimalFormatSymbols b(Locale locale0) {
        return DecimalFormatSymbols.getInstance(locale0);
    }

    public static void c(Notification.Action.Builder notification$Action$Builder0, boolean z) {
        notification$Action$Builder0.setAllowGeneratedReplies(z);
    }

    public static void d(Notification.Builder notification$Builder0) {
        notification$Builder0.setRemoteInputHistory(null);
    }
}

