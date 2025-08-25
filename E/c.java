package E;

import android.app.Notification.DecoratedCustomViewStyle;
import android.app.Notification.MessagingStyle;
import android.text.Html;
import android.text.Spanned;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.concurrent.CompletableFuture;

public abstract class c {
    public static Notification.MessagingStyle c(Object object0) [...] // Inlined contents

    public static Spanned h(String s) {
        return Html.fromHtml(s, 0);
    }

    public static Class l() {
        return Notification.MessagingStyle.class;
    }

    public static CompletableFuture n() {
        return new CompletableFuture();
    }

    public static void o(AccessibilityNodeInfo accessibilityNodeInfo0) {
        accessibilityNodeInfo0.setImportantForAccessibility(false);
    }

    public static Class y() {
        return Notification.DecoratedCustomViewStyle.class;
    }
}

