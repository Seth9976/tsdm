package m3;

import J.N;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.chromium.base.PowerMonitor;

public final class k extends BroadcastReceiver {
    @Override  // android.content.BroadcastReceiver
    public final void onReceive(Context context0, Intent intent0) {
        PowerMonitor.b.a = intent0.getAction().equals("android.intent.action.ACTION_POWER_DISCONNECTED");
        N.MCImhGql();
    }
}

