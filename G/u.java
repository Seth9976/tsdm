package G;

import android.view.View;

public abstract class u {
    public static CharSequence a(View view0) {
        return view0.getAccessibilityPaneTitle();
    }

    public static boolean b(View view0) {
        return view0.isAccessibilityHeading();
    }

    public static boolean c(View view0) {
        return view0.isScreenReaderFocusable();
    }

    public static void d(View view0, CharSequence charSequence0) {
        view0.setAccessibilityPaneTitle(charSequence0);
    }
}

