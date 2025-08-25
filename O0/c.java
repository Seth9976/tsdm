package o0;

import F0.l;
import S0.d;
import S0.s;
import android.app.AlarmManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Environment;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.Log;
import c1.r;
import c1.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import n1.m;
import n1.y;

public final class c implements r, t {
    public final Context i;
    public s j;
    public d k;
    public int l;
    public HashMap m;

    public c(Context context0) {
        this.i = context0;
    }

    public final int a(int v) {
        Context context0 = this.i;
        switch(v) {
            case 21: {
                ArrayList arrayList0 = y.i(context0, 21);
                if(arrayList0 != null && !arrayList0.isEmpty()) {
                    return 1;
                }
                Log.d("permissions_handler", "Bluetooth permission missing in manifest");
                return 0;
            }
            case 28: 
            case 29: 
            case 30: {
                if(Build.VERSION.SDK_INT < 0x1F) {
                    ArrayList arrayList1 = y.i(context0, 21);
                    if(arrayList1 != null && !arrayList1.isEmpty()) {
                        return 1;
                    }
                    Log.d("permissions_handler", "Bluetooth permission missing in manifest");
                    return 0;
                }
            }
        }
        if(v != 0 && v != 37 || this.b()) {
            ArrayList arrayList2 = y.i(context0, v);
            if(arrayList2 == null) {
                Log.d("permissions_handler", "No android specific permissions needed for: " + v);
                return 1;
            }
            if(arrayList2.size() == 0) {
                Log.d("permissions_handler", "No permissions found in manifest for: " + arrayList2 + v);
                if(v == 16 && Build.VERSION.SDK_INT < 23 || v == 22 && Build.VERSION.SDK_INT < 30) {
                    return 2;
                }
                return Build.VERSION.SDK_INT < 23 ? 1 : 0;
            }
            HashSet hashSet0 = new HashSet();
            for(Object object0: arrayList2) {
                String s = (String)object0;
                switch(v) {
                    case 16: {
                        PowerManager powerManager0 = (PowerManager)context0.getSystemService("power");
                        if(powerManager0 == null || !powerManager0.isIgnoringBatteryOptimizations("kzs.th000.tsdm_client")) {
                            hashSet0.add(0);
                        }
                        else {
                            hashSet0.add(1);
                        }
                        break;
                    }
                    case 22: {
                        if(Build.VERSION.SDK_INT < 30) {
                            hashSet0.add(2);
                        }
                        hashSet0.add(((int)Environment.isExternalStorageManager()));
                        break;
                    }
                    case 23: {
                        hashSet0.add(((int)Settings.canDrawOverlays(context0)));
                        break;
                    }
                    case 24: {
                        if(Build.VERSION.SDK_INT < 26) {
                            break;
                        }
                        hashSet0.add(((int)context0.getPackageManager().canRequestPackageInstalls()));
                        break;
                    }
                    case 27: {
                        hashSet0.add(((int)((NotificationManager)context0.getSystemService("notification")).isNotificationPolicyAccessGranted()));
                        break;
                    }
                    case 9: 
                    case 0x20: {
                        int v1 = m.a(context0, s);
                        if((Build.VERSION.SDK_INT < 34 ? v1 : m.a(context0, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) == 0 && v1 == -1) {
                            hashSet0.add(3);
                        }
                        else if(v1 == 0) {
                            hashSet0.add(1);
                        }
                        else {
                            goto label_63;
                        }
                        break;
                    }
                    case 34: {
                        if(Build.VERSION.SDK_INT >= 0x1F) {
                            hashSet0.add(((int)((AlarmManager)context0.getSystemService("alarm")).canScheduleExactAlarms()));
                        }
                        else {
                            hashSet0.add(1);
                        }
                        break;
                    }
                    default: {
                        if(m.a(context0, s) == 0) {
                            break;
                        }
                        hashSet0.add(y.f(this.k, s));
                    }
                }
                continue;
            label_63:
                hashSet0.add(y.f(this.k, s));
            }
            return hashSet0.isEmpty() ? 1 : ((int)y.s(hashSet0));
        }
        return 0;
    }

    public final boolean b() {
        ArrayList arrayList0 = y.i(this.i, 37);
        boolean z = arrayList0 != null && arrayList0.contains("android.permission.WRITE_CALENDAR");
        boolean z1 = arrayList0 != null && arrayList0.contains("android.permission.READ_CALENDAR");
        if(z && z1) {
            return true;
        }
        if(!z) {
            Log.d("permissions_handler", "android.permission.WRITE_CALENDAR missing in manifest");
        }
        if(!z1) {
            Log.d("permissions_handler", "android.permission.READ_CALENDAR missing in manifest");
        }
        return false;
    }

    public final void c(int v, String s) {
        if(this.k == null) {
            return;
        }
        Intent intent0 = new Intent(s);
        if(!s.equals("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS")) {
            intent0.setData(Uri.parse("package:kzs.th000.tsdm_client"));
        }
        this.k.startActivityForResult(intent0, v);
        ++this.l;
    }

    @Override  // c1.r
    public final boolean onActivityResult(int v, int v1, Intent intent0) {
        boolean z;
        d d0 = this.k;
        if(d0 != null) {
            if(this.m == null) {
                this.l = 0;
                return false;
            }
            int v2 = 23;
            switch(v) {
                case 210: {
                    if(Build.VERSION.SDK_INT >= 30) {
                        z = Environment.isExternalStorageManager();
                        v2 = 22;
                        goto label_26;
                    }
                    break;
                }
                case 0xD3: {
                    if(Build.VERSION.SDK_INT >= 23) {
                        z = Settings.canDrawOverlays(d0);
                        goto label_26;
                    }
                    break;
                }
                case 0xD4: {
                    if(Build.VERSION.SDK_INT >= 26) {
                        z = d0.getPackageManager().canRequestPackageInstalls();
                        v2 = 24;
                        goto label_26;
                    }
                    break;
                }
                case 0xD5: {
                    if(Build.VERSION.SDK_INT >= 23) {
                        z = ((NotificationManager)d0.getSystemService("notification")).isNotificationPolicyAccessGranted();
                        v2 = 27;
                        goto label_26;
                    }
                    break;
                }
                case 0xD6: {
                    AlarmManager alarmManager0 = (AlarmManager)d0.getSystemService("alarm");
                    z = Build.VERSION.SDK_INT < 0x1F ? true : alarmManager0.canScheduleExactAlarms();
                    v2 = 34;
                label_26:
                    this.m.put(v2, ((int)z));
                    int v3 = this.l - 1;
                    this.l = v3;
                    s s0 = this.j;
                    if(s0 != null && v3 == 0) {
                        ((l)s0.j).b(this.m);
                    }
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
        return false;
    }

    // This method was un-flattened
    @Override  // c1.t
    public final boolean onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
        int v5;
        if(v != 24) {
            this.l = 0;
            return false;
        }
        if(this.m == null) {
            return false;
        }
        if(arr_s.length == 0 && arr_v.length == 0) {
            Log.w("permissions_handler", "onRequestPermissionsResult is called without results. This is probably caused by interfering request codes. If you see this error, please file an issue in flutter-permission-handler, including a list of plugins used by this application: https://github.com/Baseflow/flutter-permission-handler/issues");
            return false;
        }
        List list0 = Arrays.asList(arr_s);
        int v1 = list0.indexOf("android.permission.WRITE_CALENDAR");
        if(v1 >= 0) {
            int v2 = y.u(this.k, "android.permission.WRITE_CALENDAR", arr_v[v1]);
            this.m.put(36, v2);
            int v3 = list0.indexOf("android.permission.READ_CALENDAR");
            if(v3 >= 0) {
                Integer integer0 = y.u(this.k, "android.permission.READ_CALENDAR", arr_v[v3]);
                HashSet hashSet0 = new HashSet();
                hashSet0.add(v2);
                hashSet0.add(integer0);
                Integer integer1 = y.s(hashSet0);
                this.m.put(37, integer1);
                this.m.put(0, integer1);
            }
        }
        int v4 = 0;
        while(v4 < arr_s.length) {
            String s = arr_s[v4];
            if(!s.equals("android.permission.WRITE_CALENDAR") && !s.equals("android.permission.READ_CALENDAR")) {
                switch(s) {
                    case "android.permission.ACCESS_BACKGROUND_LOCATION": {
                        v5 = 4;
                        goto label_105;
                    }
                    case "android.permission.ACCESS_COARSE_LOCATION": {
                        v5 = 3;
                        goto label_105;
                    }
                    case "android.permission.ACCESS_FINE_LOCATION": {
                        v5 = 3;
                        goto label_105;
                    }
                    case "android.permission.ACCESS_MEDIA_LOCATION": {
                        v5 = 18;
                        goto label_105;
                    }
                    case "android.permission.ACCESS_NOTIFICATION_POLICY": {
                        v5 = 27;
                        goto label_105;
                    }
                    case "android.permission.ACTIVITY_RECOGNITION": {
                        v5 = 19;
                        goto label_105;
                    }
                    case "android.permission.BLUETOOTH_ADVERTISE": {
                        v5 = 29;
                        goto label_105;
                    }
                    case "android.permission.BLUETOOTH_CONNECT": {
                        v5 = 30;
                        goto label_105;
                    }
                    case "android.permission.BLUETOOTH_SCAN": {
                        v5 = 28;
                        goto label_105;
                    }
                    case "android.permission.BODY_SENSORS": {
                        v5 = 12;
                        goto label_105;
                    }
                    case "android.permission.BODY_SENSORS_BACKGROUND": {
                        v5 = 35;
                        goto label_105;
                    }
                    case "android.permission.CALL_PHONE": {
                        v5 = 8;
                        goto label_105;
                    }
                    case "android.permission.CAMERA": {
                        v5 = 1;
                        goto label_105;
                    }
                    case "android.permission.GET_ACCOUNTS": {
                        v5 = 2;
                        goto label_105;
                    }
                    case "android.permission.MANAGE_EXTERNAL_STORAGE": {
                        v5 = 22;
                        goto label_105;
                    }
                    case "android.permission.NEARBY_WIFI_DEVICES": {
                        v5 = 0x1F;
                        goto label_105;
                    }
                    case "android.permission.POST_NOTIFICATIONS": {
                        v5 = 17;
                        goto label_105;
                    }
                    case "android.permission.READ_CALENDAR": {
                        v5 = 0;
                        goto label_105;
                    }
                    case "android.permission.READ_CALL_LOG": {
                        v5 = 8;
                        goto label_105;
                    }
                    case "android.permission.READ_CONTACTS": {
                        v5 = 2;
                        goto label_105;
                    }
                    case "android.permission.READ_EXTERNAL_STORAGE": {
                        v5 = 15;
                        goto label_105;
                    }
                    case "android.permission.READ_MEDIA_AUDIO": {
                        v5 = 33;
                        goto label_105;
                    }
                    case "android.permission.READ_MEDIA_IMAGES": {
                        v5 = 9;
                        goto label_105;
                    }
                    case "android.permission.READ_MEDIA_VIDEO": {
                        v5 = 0x20;
                        goto label_105;
                    }
                    case "android.permission.READ_PHONE_NUMBERS": {
                        v5 = 8;
                        goto label_105;
                    }
                    case "android.permission.READ_PHONE_STATE": {
                        v5 = 8;
                        goto label_105;
                    }
                    case "android.permission.READ_SMS": {
                        goto label_105;
                    }
                    case "android.permission.RECEIVE_MMS": {
                        goto label_105;
                    }
                    case "android.permission.RECEIVE_SMS": {
                        goto label_105;
                    }
                    case "android.permission.RECEIVE_WAP_PUSH": {
                        goto label_105;
                    }
                    case "android.permission.RECORD_AUDIO": {
                        v5 = 7;
                        goto label_105;
                    }
                    case "android.permission.REQUEST_INSTALL_PACKAGES": {
                        v5 = 24;
                        goto label_105;
                    }
                    case "android.permission.SCHEDULE_EXACT_ALARM": {
                        v5 = 34;
                        goto label_105;
                    }
                    case "android.permission.SEND_SMS": {
                        goto label_105;
                    }
                    case "android.permission.SYSTEM_ALERT_WINDOW": {
                        v5 = 23;
                        goto label_105;
                    }
                    case "android.permission.USE_SIP": {
                        v5 = 8;
                        goto label_105;
                    }
                    case "android.permission.WRITE_CALENDAR": {
                        v5 = 0;
                        goto label_105;
                    }
                    case "android.permission.WRITE_CALL_LOG": {
                        v5 = 8;
                        goto label_105;
                    }
                    case "android.permission.WRITE_CONTACTS": {
                        v5 = 2;
                        goto label_105;
                    }
                    case "android.permission.WRITE_EXTERNAL_STORAGE": {
                        v5 = 15;
                        goto label_105;
                    }
                    case "com.android.voicemail.permission.ADD_VOICEMAIL": {
                        v5 = 8;
                    label_105:
                        int v6 = arr_v[v4];
                        if(v5 == 8) {
                            Integer integer2 = (Integer)this.m.get(8);
                            Integer integer3 = y.u(this.k, s, v6);
                            HashSet hashSet1 = new HashSet();
                            hashSet1.add(integer2);
                            hashSet1.add(integer3);
                            Integer integer4 = y.s(hashSet1);
                            this.m.put(8, integer4);
                        }
                        else if(v5 == 7) {
                            if(!this.m.containsKey(7)) {
                                this.m.put(7, y.u(this.k, s, v6));
                            }
                            if(!this.m.containsKey(14)) {
                                this.m.put(14, y.u(this.k, s, v6));
                            }
                        }
                        else if(v5 == 4) {
                            int v7 = y.u(this.k, s, v6);
                            if(!this.m.containsKey(4)) {
                                this.m.put(4, v7);
                            }
                        }
                        else if(v5 == 3) {
                            int v8 = y.u(this.k, s, v6);
                            if(Build.VERSION.SDK_INT < 29 && !this.m.containsKey(4)) {
                                this.m.put(4, v8);
                            }
                            if(!this.m.containsKey(5)) {
                                this.m.put(5, v8);
                            }
                            this.m.put(3, v8);
                        }
                        else if(v5 == 9 || v5 == 0x20) {
                            this.m.put(v5, this.a(v5));
                        }
                        else if(!this.m.containsKey(v5)) {
                            this.m.put(v5, y.u(this.k, s, v6));
                        }
                        break;
                    }
                    default: {
                        v5 = 20;
                    }
                }
            }
            ++v4;
        }
        int v9 = this.l - arr_v.length;
        this.l = v9;
        s s1 = this.j;
        if(s1 != null && v9 == 0) {
            ((l)s1.j).b(this.m);
        }
        return true;
    }
}

