package w;

import android.app.Notification.Builder;
import android.graphics.drawable.Icon;
import android.os.Parcelable;

public abstract class j {
    public static Parcelable a(Icon icon0) {
        return icon0;
    }

    public static void b(Notification.Builder notification$Builder0, Icon icon0) {
        notification$Builder0.setLargeIcon(icon0);
    }
}

