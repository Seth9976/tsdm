package w;

import android.app.Notification.MessagingStyle;
import android.app.Person;

public abstract class q {
    public static Notification.MessagingStyle a(Person person0) {
        return new Notification.MessagingStyle(person0);
    }

    public static Notification.MessagingStyle b(Notification.MessagingStyle notification$MessagingStyle0, boolean z) {
        return notification$MessagingStyle0.setGroupConversation(z);
    }
}

