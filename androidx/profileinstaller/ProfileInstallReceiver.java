package androidx.profileinstaller;

import B2.a;
import X.c;
import X.e;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import java.io.File;

public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override  // android.content.BroadcastReceiver
    public final void onReceive(Context context0, Intent intent0) {
        File file0;
        PackageInfo packageInfo0;
        if(intent0 != null) {
            String s = intent0.getAction();
            if("androidx.profileinstaller.action.INSTALL_PROFILE".equals(s)) {
                e.t(context0, new c(), new a(this, 22), true);  // 初始化器: Ljava/lang/Object;-><init>()V
                return;
            }
            if("androidx.profileinstaller.action.SKIP_FILE".equals(s)) {
                Bundle bundle0 = intent0.getExtras();
                if(bundle0 != null) {
                    String s1 = bundle0.getString("EXTRA_SKIP_FILE_OPERATION");
                    if("WRITE_SKIP_FILE".equals(s1)) {
                        a a0 = new a(this, 22);
                        PackageManager packageManager0 = context0.getPackageManager();
                        try {
                            packageInfo0 = packageManager0.getPackageInfo("kzs.th000.tsdm_client", 0);
                        }
                        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
                            a0.i(7, packageManager$NameNotFoundException0);
                            return;
                        }
                        e.e(packageInfo0, context0.getFilesDir());
                        a0.i(10, null);
                        return;
                    }
                    if("DELETE_SKIP_FILE".equals(s1)) {
                        new File(context0.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                        Log.d("ProfileInstaller", "RESULT_DELETE_SKIP_FILE_SUCCESS");
                        this.setResultCode(11);
                    }
                }
            }
            else {
                if("androidx.profileinstaller.action.SAVE_PROFILE".equals(s)) {
                    a a1 = new a(this, 22);
                    if(Build.VERSION.SDK_INT >= 24) {
                        Process.sendSignal(Process.myPid(), 10);
                        a1.i(12, null);
                        return;
                    }
                    a1.i(13, null);
                    return;
                }
                if("androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(s)) {
                    Bundle bundle1 = intent0.getExtras();
                    if(bundle1 != null) {
                        String s2 = bundle1.getString("EXTRA_BENCHMARK_OPERATION");
                        a a2 = new a(this, 22);
                        if("DROP_SHADER_CACHE".equals(s2)) {
                            int v = Build.VERSION.SDK_INT;
                            if(v >= 34) {
                                file0 = context0.createDeviceProtectedStorageContext().getCacheDir();
                            }
                            else if(v >= 24) {
                                file0 = context0.createDeviceProtectedStorageContext().getCodeCacheDir();
                            }
                            else {
                                file0 = v == 23 ? context0.getCodeCacheDir() : context0.getCacheDir();
                            }
                            if(e.c(file0)) {
                                a2.i(14, null);
                                return;
                            }
                            a2.i(15, null);
                            return;
                        }
                        a2.i(16, null);
                    }
                }
            }
        }
    }
}

