package w;

import android.app.Notification.MessagingStyle.Message;
import android.net.Uri;

public abstract class r {
    public static Notification.MessagingStyle.Message a(CharSequence charSequence0, long v, CharSequence charSequence1) {
        return new Notification.MessagingStyle.Message(charSequence0, v, charSequence1);
    }

    public static Notification.MessagingStyle.Message b(Notification.MessagingStyle.Message notification$MessagingStyle$Message0, String s, Uri uri0) {
        return notification$MessagingStyle$Message0.setData(s, uri0);
    }
}

