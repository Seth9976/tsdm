package h1;

import F0.f;
import I1.u;
import S0.d;
import Z.n;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build.VERSION;
import c1.r;
import c1.t;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import x.b;

public final class h implements r, t {
    public final String i;
    public final d j;
    public final a k;
    public final a l;
    public final e m;
    public final e n;
    public final n o;
    public final ExecutorService p;
    public int q;
    public Uri r;
    public u s;
    public final Object t;

    public h(d d0, a a0, a a1) {
        e e0 = new e(d0);
        e e1 = new e(d0);
        n n0 = new n(10);
        ExecutorService executorService0 = Executors.newSingleThreadExecutor();
        super();
        this.t = new Object();
        this.j = d0;
        this.k = a0;
        this.i = "kzs.th000.tsdm_client.flutter.image_provider";
        this.m = e0;
        this.n = e1;
        this.o = n0;
        this.l = a1;
        this.p = executorService0;
    }

    public static void a(q q0) {
        q0.a(new h1.n("already_active", "Image picker is already active"));
    }

    public final void b(String s, String s1) {
        q q0;
        synchronized(this.t) {
            q0 = this.s == null ? null : ((q)this.s.l);
            this.s = null;
        }
        if(q0 == null) {
            this.l.c(null, s, s1);
            return;
        }
        q0.a(new h1.n(s, s1));
    }

    public final void c(ArrayList arrayList0) {
        q q0;
        synchronized(this.t) {
            q0 = this.s == null ? null : ((q)this.s.l);
            this.s = null;
        }
        if(q0 == null) {
            this.l.c(arrayList0, null, null);
            return;
        }
        q0.b(arrayList0);
    }

    public final void d(String s) {
        q q0;
        ArrayList arrayList0 = new ArrayList();
        if(s != null) {
            arrayList0.add(s);
        }
        synchronized(this.t) {
            q0 = this.s == null ? null : ((q)this.s.l);
            this.s = null;
        }
        if(q0 == null) {
            if(!arrayList0.isEmpty()) {
                this.l.c(arrayList0, null, null);
            }
            return;
        }
        q0.b(arrayList0);
    }

    public final ArrayList e(Intent intent0, boolean z) {
        ArrayList arrayList0 = new ArrayList();
        Uri uri0 = intent0.getData();
        n n0 = this.o;
        d d0 = this.j;
        if(uri0 == null) {
            if(intent0.getClipData() == null) {
                return null;
            }
            for(int v = 0; v < intent0.getClipData().getItemCount(); ++v) {
                Uri uri1 = intent0.getClipData().getItemAt(v).getUri();
                if(uri1 == null) {
                    return null;
                }
                n0.getClass();
                String s = n.k(d0, uri1);
                if(s == null) {
                    return null;
                }
                arrayList0.add(new g(s, (z ? d0.getContentResolver().getType(uri1) : null)));
            }
            return arrayList0;
        }
        n0.getClass();
        String s1 = n.k(d0, uri0);
        if(s1 == null) {
            return null;
        }
        arrayList0.add(new g(s1, null));
        return arrayList0;
    }

    public final void f(Intent intent0, Uri uri0) {
        d d0 = this.j;
        PackageManager packageManager0 = d0.getPackageManager();
        for(Object object0: (Build.VERSION.SDK_INT < 33 ? packageManager0.queryIntentActivities(intent0, 0x10000) : packageManager0.queryIntentActivities(intent0, f.g()))) {
            d0.grantUriPermission(((ResolveInfo)object0).activityInfo.packageName, uri0, 3);
        }
    }

    public final void g(ArrayList arrayList0) {
        h1.r r0;
        synchronized(this.t) {
            r0 = this.s == null ? null : ((h1.r)this.s.j);
        }
        ArrayList arrayList1 = new ArrayList();
        int v1 = 0;
        if(r0 != null) {
            while(v1 < arrayList0.size()) {
                g g0 = (g)arrayList0.get(v1);
                arrayList1.add((g0.b != null && g0.b.startsWith("video/") ? g0.a : this.k.a(g0.a, r0.a, r0.b, r0.c.intValue())));
                ++v1;
            }
            this.c(arrayList1);
            return;
        }
        while(v1 < arrayList0.size()) {
            arrayList1.add(((g)arrayList0.get(v1)).a);
            ++v1;
        }
        this.c(arrayList1);
    }

    public final void h() {
        File file1;
        Intent intent0 = new Intent("android.media.action.IMAGE_CAPTURE");
        if(this.q == 2) {
            int v = Build.VERSION.SDK_INT;
            if(v >= 22) {
                intent0.putExtra("android.intent.extras.CAMERA_FACING", 0);
                if(v >= 26) {
                    intent0.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
                }
            }
            else {
                intent0.putExtra("android.intent.extras.CAMERA_FACING", 1);
            }
        }
        d d0 = this.j;
        File file0 = d0.getCacheDir();
        try {
            file0.mkdirs();
            file1 = File.createTempFile("8256c2ff-3649-40e5-b900-389c620a6ec6", ".jpg", file0);
        }
        catch(IOException iOException0) {
            throw new RuntimeException(iOException0);
        }
        this.r = Uri.parse(("file:" + file1.getAbsolutePath()));
        Uri uri0 = b.d(this.n.a, this.i, file1);
        intent0.putExtra("output", uri0);
        this.f(intent0, uri0);
        try {
            d0.startActivityForResult(intent0, 0x927);
        }
        catch(ActivityNotFoundException unused_ex) {
            try {
                file1.delete();
            }
            catch(SecurityException securityException0) {
                securityException0.printStackTrace();
            }
            this.b("no_available_camera", "No cameras available for taking pictures.");
        }
    }

    public final void i() {
        x x0;
        File file1;
        Intent intent0 = new Intent("android.media.action.VIDEO_CAPTURE");
        synchronized(this.t) {
            x0 = this.s == null ? null : ((x)this.s.k);
        }
        if(x0 != null) {
            Long long0 = x0.a;
            if(long0 != null) {
                intent0.putExtra("android.intent.extra.durationLimit", long0.intValue());
            }
        }
        if(this.q == 2) {
            int v1 = Build.VERSION.SDK_INT;
            if(v1 >= 22) {
                intent0.putExtra("android.intent.extras.CAMERA_FACING", 0);
                if(v1 >= 26) {
                    intent0.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
                }
            }
            else {
                intent0.putExtra("android.intent.extras.CAMERA_FACING", 1);
            }
        }
        File file0 = this.j.getCacheDir();
        try {
            file0.mkdirs();
            file1 = File.createTempFile("edf87151-e7a7-48b1-9636-5ae5dbd199d9", ".mp4", file0);
        }
        catch(IOException iOException0) {
            throw new RuntimeException(iOException0);
        }
        this.r = Uri.parse(("file:" + file1.getAbsolutePath()));
        Uri uri0 = b.d(this.n.a, this.i, file1);
        intent0.putExtra("output", uri0);
        this.f(intent0, uri0);
        try {
            this.j.startActivityForResult(intent0, 0x931);
        }
        catch(ActivityNotFoundException unused_ex) {
            try {
                file1.delete();
            }
            catch(SecurityException securityException0) {
                securityException0.printStackTrace();
            }
            this.b("no_available_camera", "No cameras available for taking pictures.");
        }
    }

    public final boolean j() {
        e e0 = this.m;
        if(e0 == null) {
            return false;
        }
        d d0 = e0.a;
        int v = Build.VERSION.SDK_INT;
        if(v >= 23) {
            try {
                PackageManager packageManager0 = d0.getPackageManager();
                return Arrays.asList((v < 33 ? packageManager0.getPackageInfo("kzs.th000.tsdm_client", 0x1000) : packageManager0.getPackageInfo("kzs.th000.tsdm_client", f.f())).requestedPermissions).contains("android.permission.CAMERA");
            }
            catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            }
            packageManager$NameNotFoundException0.printStackTrace();
            return false;
        }
        return false;
    }

    public final boolean k(h1.r r0, x x0, q q0) {
        synchronized(this.t) {
            if(this.s != null) {
                return false;
            }
            this.s = new u(r0, x0, q0, 13);
        }
        this.l.a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().clear().apply();
        return true;
    }

    @Override  // c1.r
    public final boolean onActivityResult(int v, int v1, Intent intent0) {
        h1.b b0;
        switch(v) {
            case 0x926: {
                b0 = new h1.b(v1, 0, this, intent0);
                break;
            }
            case 0x927: {
                b0 = new c(v1, 0, this);
                break;
            }
            case 0x92A: {
                b0 = new h1.b(v1, 1, this, intent0);
                break;
            }
            case 0x92B: {
                b0 = new h1.b(v1, 2, this, intent0);
                break;
            }
            case 0x930: {
                b0 = new h1.b(v1, 3, this, intent0);
                break;
            }
            case 0x931: {
                b0 = new c(v1, 1, this);
                break;
            }
            default: {
                return false;
            }
        }
        this.p.execute(b0);
        return true;
    }

    @Override  // c1.t
    public final boolean onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
        boolean z = arr_v.length > 0 && arr_v[0] == 0;
        switch(v) {
            case 0x929: {
                if(z) {
                    this.h();
                }
                break;
            }
            case 0x933: {
                if(z) {
                    this.i();
                }
                break;
            }
            default: {
                return false;
            }
        }
        if(!z && (v == 0x929 || v == 0x933)) {
            this.b("camera_access_denied", "The user did not allow camera access.");
        }
        return true;
    }
}

