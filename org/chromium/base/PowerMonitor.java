package org.chromium.base;

import J.N;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build.VERSION;
import android.os.PowerManager;
import m3.k;
import m3.l;
import org.chromium.base.annotations.CalledByNative;
import s3.h;

public class PowerMonitor {
    public boolean a;
    public static PowerMonitor b;

    public static void a() {
        if(PowerMonitor.b == null) {
            Context context0 = h.g;
            PowerMonitor.b = new PowerMonitor();  // 初始化器: Ljava/lang/Object;-><init>()V
            Intent intent0 = h.C(context0, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if(intent0 != null) {
                PowerMonitor.b.a = intent0.getIntExtra("plugged", 0) == 0;
                N.MCImhGql();
            }
            IntentFilter intentFilter0 = new IntentFilter();
            intentFilter0.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter0.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
            k k0 = new k();  // 初始化器: Landroid/content/BroadcastReceiver;-><init>()V
            int v = Build.VERSION.SDK_INT;
            if(v >= 26) {
                io.flutter.plugin.editing.h.b(context0, k0, intentFilter0, 0);
            }
            else {
                context0.registerReceiver(k0, intentFilter0, null, null);
            }
            if(v >= 29) {
                PowerManager powerManager0 = (PowerManager)context0.getSystemService("power");
                if(powerManager0 != null) {
                    powerManager0.addThermalStatusListener(new l());  // 初始化器: Ljava/lang/Object;-><init>()V
                }
            }
        }
    }

    @CalledByNative
    public static int getCurrentThermalStatus() {
        if(Build.VERSION.SDK_INT >= 29) {
            if(PowerMonitor.b == null) {
                PowerMonitor.a();
            }
            PowerManager powerManager0 = (PowerManager)h.g.getSystemService("power");
            return powerManager0 == null ? -1 : powerManager0.getCurrentThermalStatus();
        }
        return -1;
    }

    @CalledByNative
    public static int getRemainingBatteryCapacity() {
        if(PowerMonitor.b == null) {
            PowerMonitor.a();
        }
        return ((BatteryManager)h.g.getSystemService("batterymanager")).getIntProperty(1);
    }

    @CalledByNative
    public static boolean isBatteryPower() {
        if(PowerMonitor.b == null) {
            PowerMonitor.a();
        }
        return PowerMonitor.b.a;
    }
}

