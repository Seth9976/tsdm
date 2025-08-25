package dev.fluttercommunity.plus.share;

import F0.f;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;
import kotlin.Metadata;
import z1.i;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ldev/fluttercommunity/plus/share/SharePlusPendingIntent;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "share_plus_release"}, k = 1, mv = {2, 1, 0}, xi = 0x30)
public final class SharePlusPendingIntent extends BroadcastReceiver {
    public static String a = "";

    @Override  // android.content.BroadcastReceiver
    public final void onReceive(Context context0, Intent intent0) {
        i.e(context0, "context");
        i.e(intent0, "intent");
        ComponentName componentName0 = Build.VERSION.SDK_INT < 33 ? ((ComponentName)intent0.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT")) : ((ComponentName)f.m(intent0));
        if(componentName0 != null) {
            String s = componentName0.flattenToString();
            i.d(s, "flattenToString(...)");
            SharePlusPendingIntent.a = s;
        }
    }
}

