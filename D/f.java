package D;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri.Builder;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import s.i;
import y.b;

public abstract class f {
    public static final i a;
    public static final c b;

    static {
        f.a = new i(2);
        f.b = new c(0);
    }

    public static l a(Context context0, List list0) {
        Trace.beginSection("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList0 = new ArrayList();
            for(int v1 = 0; v1 < list0.size(); ++v1) {
                g g0 = (g)list0.get(v1);
                ProviderInfo providerInfo0 = f.b(context0.getPackageManager(), g0, context0.getResources());
                if(providerInfo0 == null) {
                    return new l();
                }
                arrayList0.add(f.c(context0, g0, providerInfo0.authority));
            }
            return new l(arrayList0);
        }
        finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager0, g g0, Resources resources0) {
        String s;
        Trace.beginSection("FontProvider.getProvider");
        try {
            List list0 = g0.d;
            s = g0.a;
            String s1 = g0.b;
            if(list0 == null) {
                list0 = b.i(resources0, 0);
            }
            e e0 = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
            e0.a = s;
            e0.b = s1;
            e0.c = list0;
            i i0 = f.a;
            ProviderInfo providerInfo0 = (ProviderInfo)i0.a(e0);
            if(providerInfo0 != null) {
                return providerInfo0;
            }
            ProviderInfo providerInfo1 = packageManager0.resolveContentProvider(s, 0);
            if(providerInfo1 != null) {
                if(!providerInfo1.packageName.equals(s1)) {
                    throw new PackageManager.NameNotFoundException("Found content provider " + s + ", but package was not " + s1);
                }
                Signature[] arr_signature = packageManager0.getPackageInfo(providerInfo1.packageName, 0x40).signatures;
                ArrayList arrayList0 = new ArrayList();
                for(int v1 = 0; v1 < arr_signature.length; ++v1) {
                    arrayList0.add(arr_signature[v1].toByteArray());
                }
                c c0 = f.b;
                Collections.sort(arrayList0, c0);
            alab1:
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    ArrayList arrayList1 = new ArrayList(((Collection)list0.get(v2)));
                    Collections.sort(arrayList1, c0);
                    if(arrayList0.size() == arrayList1.size()) {
                        int v3 = 0;
                        while(v3 < arrayList0.size()) {
                            if(!Arrays.equals(((byte[])arrayList0.get(v3)), ((byte[])arrayList1.get(v3)))) {
                                continue alab1;
                            }
                            ++v3;
                        }
                        i0.b(e0, providerInfo1);
                        return providerInfo1;
                    }
                }
                return null;
            }
        }
        finally {
            Trace.endSection();
        }
        throw new PackageManager.NameNotFoundException("No package found for authority: " + s);
    }

    public static m[] c(Context context0, g g0, String s) {
        Cursor cursor0;
        Trace.beginSection("FontProvider.query");
        try {
            ArrayList arrayList0 = new ArrayList();
            Uri uri0 = new Uri.Builder().scheme("content").authority(s).build();
            Uri uri1 = new Uri.Builder().scheme("content").authority(s).appendPath("file").build();
            d d0 = Build.VERSION.SDK_INT >= 24 ? new d(context0, uri0, 1) : new d(context0, uri0, 0);
            try {
                String[] arr_s = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                Trace.beginSection("ContentQueryWrapper.query");
                try {
                    String[] arr_s1 = {g0.c};
                    if(d0.a == 0) {
                        cursor0 = null;
                        ContentProviderClient contentProviderClient1 = d0.b;
                        if(contentProviderClient1 != null) {
                            try {
                                cursor0 = contentProviderClient1.query(uri0, arr_s, "query = ?", arr_s1, null, null);
                            }
                            catch(RemoteException remoteException1) {
                                Log.w("FontsProvider", "Unable to query the content provider", remoteException1);
                            }
                        }
                    }
                    else {
                        cursor0 = null;
                        ContentProviderClient contentProviderClient0 = d0.b;
                        if(contentProviderClient0 != null) {
                            try {
                                cursor0 = contentProviderClient0.query(uri0, arr_s, "query = ?", arr_s1, null, null);
                            }
                            catch(RemoteException remoteException0) {
                                Log.w("FontsProvider", "Unable to query the content provider", remoteException0);
                            }
                        }
                    }
                }
                catch(Throwable throwable0) {
                    Trace.endSection();
                    throw throwable0;
                }
                Trace.endSection();
                if(cursor0 != null && cursor0.getCount() > 0) {
                    int v2 = cursor0.getColumnIndex("result_code");
                    ArrayList arrayList1 = new ArrayList();
                    int v3 = cursor0.getColumnIndex("_id");
                    int v4 = cursor0.getColumnIndex("file_id");
                    int v5 = cursor0.getColumnIndex("font_ttc_index");
                    int v6 = cursor0.getColumnIndex("font_weight");
                    int v7 = cursor0.getColumnIndex("font_italic");
                    while(cursor0.moveToNext()) {
                        int v8 = v2 == -1 ? 0 : cursor0.getInt(v2);
                        int v9 = v5 == -1 ? 0 : cursor0.getInt(v5);
                        arrayList1.add(new m((v4 == -1 ? ContentUris.withAppendedId(uri0, cursor0.getLong(v3)) : ContentUris.withAppendedId(uri1, cursor0.getLong(v4))), v9, (v6 == -1 ? 400 : cursor0.getInt(v6)), v7 != -1 && cursor0.getInt(v7) == 1, v8));
                    }
                    arrayList0 = arrayList1;
                }
            }
            finally {
                if(cursor0 != null) {
                    cursor0.close();
                }
                d0.a();
            }
            return (m[])arrayList0.toArray(new m[0]);
        }
        finally {
            Trace.endSection();
        }
    }
}

