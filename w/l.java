package w;

import android.app.Notification.CallStyle;
import android.app.PendingIntent;
import android.app.Person;
import android.graphics.drawable.Icon;

public abstract class l {
    public static Notification.CallStyle a(Person person0, PendingIntent pendingIntent0, PendingIntent pendingIntent1) {
        return Notification.CallStyle.forIncomingCall(person0, pendingIntent0, pendingIntent1);
    }

    public static Notification.CallStyle b(Person person0, PendingIntent pendingIntent0) {
        return Notification.CallStyle.forOngoingCall(person0, pendingIntent0);
    }

    public static Notification.CallStyle c(Person person0, PendingIntent pendingIntent0, PendingIntent pendingIntent1) {
        return Notification.CallStyle.forScreeningCall(person0, pendingIntent0, pendingIntent1);
    }

    public static Notification.CallStyle d(Notification.CallStyle notification$CallStyle0, int v) {
        return notification$CallStyle0.setAnswerButtonColorHint(v);
    }

    public static Notification.CallStyle e(Notification.CallStyle notification$CallStyle0, int v) {
        return notification$CallStyle0.setDeclineButtonColorHint(v);
    }

    public static Notification.CallStyle f(Notification.CallStyle notification$CallStyle0, boolean z) {
        return notification$CallStyle0.setIsVideo(z);
    }

    public static Notification.CallStyle g(Notification.CallStyle notification$CallStyle0, Icon icon0) {
        return notification$CallStyle0.setVerificationIcon(icon0);
    }

    public static Notification.CallStyle h(Notification.CallStyle notification$CallStyle0, CharSequence charSequence0) {
        return notification$CallStyle0.setVerificationText(charSequence0);
    }
}

