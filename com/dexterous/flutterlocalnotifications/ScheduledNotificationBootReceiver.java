package com.dexterous.flutterlocalnotifications;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import g.a;

@a
public class ScheduledNotificationBootReceiver extends BroadcastReceiver {
    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        String s = intent0.getAction();
        if(s != null && (s.equals("android.intent.action.BOOT_COMPLETED") || s.equals("android.intent.action.MY_PACKAGE_REPLACED") || s.equals("android.intent.action.QUICKBOOT_POWERON") || s.equals("com.htc.intent.action.QUICKBOOT_POWERON"))) {
            FlutterLocalNotificationsPlugin.rescheduleNotifications(context0);
        }
    }
}

