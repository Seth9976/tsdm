package n;

import android.widget.PopupWindow.OnDismissListener;

public final class l implements PopupWindow.OnDismissListener {
    public final m i;

    public l(m m0) {
        this.i = m0;
    }

    @Override  // android.widget.PopupWindow$OnDismissListener
    public final void onDismiss() {
        this.i.c();
    }
}

