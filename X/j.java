package X;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build.VERSION;
import java.io.File;
import java.io.IOException;
import u.g;
import u.h;
import z2.d;

public abstract class j {
    public static final h a;
    public static final Object b;
    public static d c;

    static {
        j.a = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
        j.b = new Object();
        j.c = null;
    }

    public static long a(Context context0) {
        PackageManager packageManager0 = context0.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT < 33 ? packageManager0.getPackageInfo("kzs.th000.tsdm_client", 0).lastUpdateTime : X.h.a(packageManager0, context0).lastUpdateTime;
    }

    public static d b() {
        d d0 = new d(25);
        j.c = d0;
        h h0 = j.a;
        h0.getClass();
        if(g.n.b(h0, null, d0)) {
            g.b(h0);
        }
        return j.c;
    }

    public static void c(Context context0, boolean z) {
        i i0;
        File file2;
        long v3;
        long v2;
        long v1;
        boolean z1;
        int v;
        Object object0;
        if(z || j.c == null) {
            object0 = j.b;
            synchronized(object0) {
                if(!z && j.c != null) {
                    return;
                }
                goto label_6;
            }
            return;
            try {
            label_6:
                v = 0;
                try(AssetFileDescriptor assetFileDescriptor0 = context0.getAssets().openFd("dexopt/baseline.prof")) {
                    z1 = assetFileDescriptor0.getLength() <= 0L ? false : true;
                }
                goto label_16;
            }
            catch(IOException unused_ex) {
            }
            catch(Throwable throwable0) {
                throw throwable0;
            }
            z1 = false;
        label_16:
            if(Build.VERSION.SDK_INT >= 28 && Build.VERSION.SDK_INT != 30) {
                File file0 = new File(new File("/data/misc/profiles/ref/", "kzs.th000.tsdm_client"), "primary.prof");
                v1 = file0.length();
                boolean z2 = file0.exists() && v1 > 0L;
                File file1 = new File(new File("/data/misc/profiles/cur/0/", "kzs.th000.tsdm_client"), "primary.prof");
                v2 = file1.length();
                boolean z3 = !file1.exists() || v2 <= 0L ? false : true;
                try {
                    v3 = j.a(context0);
                    goto label_31;
                }
                catch(PackageManager.NameNotFoundException unused_ex) {
                }
                j.b();
                return;
            }
            j.b();
            return;
        label_31:
            file2 = new File(context0.getFilesDir(), "profileInstalled");
            if(file2.exists()) {
                try {
                    i0 = i.a(file2);
                    goto label_40;
                }
                catch(IOException unused_ex) {
                }
                j.b();
                return;
            }
            else {
                i0 = null;
            }
        label_40:
            if(i0 == null || i0.c != v3) {
            label_45:
                if(!z1) {
                    v = 0x50000;
                }
                else if(z2) {
                    v = 1;
                }
                else if(z3) {
                    v = 2;
                }
            }
            else {
                int v4 = i0.b;
                if(v4 != 2) {
                    v = v4;
                    goto label_53;
                }
                goto label_45;
            }
        label_53:
            if(z && z3 && v != 1) {
                v = 2;
            }
            i i1 = new i(1, (i0 == null || i0.b != 2 || v != 1 || v1 >= i0.d ? v : 3), v3, v2);
            if(i0 == null || !i0.equals(i1)) {
                try {
                    i1.b(file2);
                }
                catch(IOException unused_ex) {
                }
            }
            j.b();
        }
    }
}

