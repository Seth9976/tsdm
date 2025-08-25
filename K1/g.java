package k1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import io.flutter.plugins.urllauncher.WebViewActivity;

public final class g extends BroadcastReceiver {
    public final WebViewActivity a;

    public g(WebViewActivity webViewActivity0) {
        this.a = webViewActivity0;
        super();
    }

    @Override  // android.content.BroadcastReceiver
    public final void onReceive(Context context0, Intent intent0) {
        if("close action".equals(intent0.getAction())) {
            this.a.finish();
        }
    }
}

