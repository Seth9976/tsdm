package S0;

import android.window.OnBackInvokedCallback;

public final class b implements OnBackInvokedCallback {
    public final int a;
    public final Object b;

    public b(Object object0, int v) {
        this.a = v;
        this.b = object0;
        super();
    }

    @Override  // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        if(this.a != 0) {
            ((Runnable)this.b).run();
            return;
        }
        ((d)this.b).onBackPressed();
    }
}

