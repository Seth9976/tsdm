package com.dexterous.flutterlocalnotifications;

import I1.u;
import L0.a;
import R.n;
import T0.c;
import U0.b;
import W0.e;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.os.Trace;
import android.util.Log;
import c1.g;
import io.flutter.plugin.platform.i;
import io.flutter.view.FlutterCallbackInformation;
import java.util.ArrayList;
import java.util.Map;
import w.C;

public class ActionBroadcastReceiver extends BroadcastReceiver {
    public n a;
    public static a b;
    public static c c;

    @Override  // android.content.BroadcastReceiver
    public final void onReceive(Context context0, Intent intent0) {
        if(!"com.dexterous.flutterlocalnotifications.ActionBroadcastReceiver.ACTION_TAPPED".equalsIgnoreCase(intent0.getAction())) {
            return;
        }
        this.a = this.a == null ? new n(context0, 1) : this.a;
        Map map0 = FlutterLocalNotificationsPlugin.extractNotificationResponseMap(intent0);
        if(intent0.getBooleanExtra("cancelNotification", false)) {
            int v = (int)(((Integer)map0.get("notificationId")));
            Object object0 = map0.get("notificationTag");
            if(object0 instanceof String) {
                new C(context0).b(v, ((String)object0));
            }
            else {
                new C(context0).b(v, null);
            }
        }
        if(ActionBroadcastReceiver.b == null) {
            ActionBroadcastReceiver.b = new a(27);
        }
        a a0 = ActionBroadcastReceiver.b;
        g g0 = (g)a0.k;
        if(g0 == null) {
            ((ArrayList)a0.j).add(map0);
        }
        else {
            g0.a(map0);
        }
        if(ActionBroadcastReceiver.c != null) {
            Log.e("ActionBroadcastReceiver", "Engine is already initialised");
            return;
        }
        e e0 = (e)u.H().j;
        e0.b(context0);
        e0.a(context0, null);
        ActionBroadcastReceiver.c = new c(context0, null, new i(), true, false);
        FlutterCallbackInformation flutterCallbackInformation0 = FlutterCallbackInformation.lookupCallbackInformation(this.a.a.getSharedPreferences("flutter_local_notifications_plugin", 0).getLong("com.dexterous.flutterlocalnotifications.CALLBACK_DISPATCHER_HANDLE_KEY", -1L));
        if(flutterCallbackInformation0 == null) {
            Log.w("ActionBroadcastReceiver", "Callback information could not be retrieved");
            return;
        }
        b b0 = ActionBroadcastReceiver.c.c;
        new u(b0.m, "dexterous.com/flutter/local_notifications/actions").R(ActionBroadcastReceiver.b);
        String s = e0.d.b;
        AssetManager assetManager0 = context0.getAssets();
        new a(assetManager0, s, flutterCallbackInformation0);
        if(b0.n) {
            Log.w("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        l1.a.b("DartExecutor#executeDartCallback");
        try {
            b0.i.runBundleAndSnapshotFromLibrary(s, flutterCallbackInformation0.callbackName, flutterCallbackInformation0.callbackLibraryPath, assetManager0, null, b0.k);
            b0.n = true;
        }
        catch(Throwable throwable0) {
            try {
                Trace.endSection();
            }
            catch(Throwable throwable1) {
                throwable0.addSuppressed(throwable1);
            }
            throw throwable0;
        }
        Trace.endSection();
    }
}

