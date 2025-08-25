package H;

import android.view.accessibility.AccessibilityNodeInfo;

public abstract class e {
    public static String a(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.getUniqueId();
    }

    public static boolean b(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.isTextSelectable();
    }
}

