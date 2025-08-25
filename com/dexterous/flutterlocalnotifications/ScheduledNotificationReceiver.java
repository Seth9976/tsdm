package com.dexterous.flutterlocalnotifications;

import F0.f;
import android.app.Notification;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;
import android.util.Log;
import com.dexterous.flutterlocalnotifications.models.NotificationDetails;
import com.dexterous.flutterlocalnotifications.utils.StringUtils;
import g.a;
import w.C;

@a
public class ScheduledNotificationReceiver extends BroadcastReceiver {
    private static final String TAG = "ScheduledNotifReceiver";

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        class com.dexterous.flutterlocalnotifications.ScheduledNotificationReceiver.a extends C0.a {
        }

        String s = intent0.getStringExtra(FlutterLocalNotificationsPlugin.NOTIFICATION_DETAILS);
        if(StringUtils.isNullOrEmpty(s).booleanValue()) {
            int v = intent0.getIntExtra("notification_id", 0);
            Notification notification0 = Build.VERSION.SDK_INT < 33 ? ((Notification)intent0.getParcelableExtra("notification")) : ((Notification)f.z(intent0));
            if(notification0 == null) {
                FlutterLocalNotificationsPlugin.removeNotificationFromCache(context0, v);
                Log.e("ScheduledNotifReceiver", "Failed to parse a notification from  Intent. ID: " + v);
                return;
            }
            notification0.when = System.currentTimeMillis();
            new C(context0).c(null, v, notification0);
            if(!intent0.getBooleanExtra("repeat", false)) {
                FlutterLocalNotificationsPlugin.removeNotificationFromCache(context0, v);
            }
            return;
        }
        NotificationDetails notificationDetails0 = (NotificationDetails)FlutterLocalNotificationsPlugin.buildGson().b(s, new com.dexterous.flutterlocalnotifications.ScheduledNotificationReceiver.a().b);  // 初始化器: LC0/a;-><init>()V
        FlutterLocalNotificationsPlugin.showNotification(context0, notificationDetails0);
        FlutterLocalNotificationsPlugin.scheduleNextNotification(context0, notificationDetails0);
    }
}

