package n1;

import L2.g;
import S0.d;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode.ThreadPolicy;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import i2.f;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel.MapMode;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import jeb.synthetic.TWR;
import l2.b;
import o.J0;
import o.L0;
import v2.a;
import v2.n;
import w.C;
import z1.i;

public abstract class m {
    public static int a(Context context0, String s) {
        if(s == null) {
            throw new NullPointerException("permission must be non-null");
        }
        if(Build.VERSION.SDK_INT < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", s)) {
            return new C(context0).a() ? 0 : -1;
        }
        return context0.checkPermission(s, Process.myPid(), Process.myUid());
    }

    public static void b(Closeable closeable0) {
        if(closeable0 != null) {
            try {
                closeable0.close();
            }
            catch(IOException unused_ex) {
            }
        }
    }

    public static int c(Comparable comparable0, Comparable comparable1) {
        if(comparable0 == comparable1) {
            return 0;
        }
        if(comparable0 == null) {
            return -1;
        }
        return comparable1 == null ? 1 : comparable0.compareTo(comparable1);
    }

    public static boolean d(File file0, Resources resources0, int v) {
        InputStream inputStream0;
        try {
            inputStream0 = resources0.openRawResource(v);
            return m.e(file0, inputStream0);
        }
        finally {
            m.b(inputStream0);
        }
    }

    public static boolean e(File file0, InputStream inputStream0) {
        StrictMode.ThreadPolicy strictMode$ThreadPolicy0 = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream0 = null;
        try {
            fileOutputStream0 = new FileOutputStream(file0, false);
            byte[] arr_b = new byte[0x400];
            int v1;
            while((v1 = inputStream0.read(arr_b)) != -1) {
                fileOutputStream0.write(arr_b, 0, v1);
            }
            return true;
        }
        catch(IOException iOException0) {
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + iOException0.getMessage());
            return false;
        }
        finally {
            m.b(fileOutputStream0);
            StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
        }
    }

    public static n f(String s, List list0) {
        n n0;
        i.e(s, "debugName");
        g g0 = new g();
        Iterator iterator0 = list0.iterator();
        while(true) {
            boolean z = iterator0.hasNext();
            n0 = v2.m.b;
            if(!z) {
                break;
            }
            Object object0 = iterator0.next();
            n n1 = (n)object0;
            if(n1 == n0) {
            }
            else if(n1 instanceof a) {
                i.e(((a)n1).c, "elements");
                g0.addAll(n1.i.x(((a)n1).c));
            }
            else {
                g0.add(n1);
            }
        }
        switch(g0.i) {
            case 0: {
                return n0;
            }
            case 1: {
                return (n)g0.get(0);
            }
            default: {
                return new a(s, ((n[])g0.toArray(new n[0])));
            }
        }
    }

    public static final b g(f f0, int v) {
        i.e(f0, "<this>");
        return b.e(f0.u0(v), f0.G(v));
    }

    public static final l2.f h(f f0, int v) {
        i.e(f0, "<this>");
        return l2.f.d(f0.p(v));
    }

    public static File i(Context context0) {
        File file0 = context0.getCacheDir();
        if(file0 == null) {
            return null;
        }
        String s = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for(int v = 0; v < 100; ++v) {
            File file1 = new File(file0, s + v);
            try {
                if(file1.createNewFile()) {
                    return file1;
                }
            }
            catch(IOException unused_ex) {
            }
        }
        return null;
    }

    public static List j(Object object0) {
        List list0 = Collections.singletonList(object0);
        i.d(list0, "singletonList(...)");
        return list0;
    }

    public static MappedByteBuffer k(Context context0, Uri uri0) {
        ContentResolver contentResolver0 = context0.getContentResolver();
        try(ParcelFileDescriptor parcelFileDescriptor0 = contentResolver0.openFileDescriptor(uri0, "r", null)) {
            if(parcelFileDescriptor0 != null) {
                FileInputStream fileInputStream0 = new FileInputStream(parcelFileDescriptor0.getFileDescriptor());
                TWR.declareResource(fileInputStream0);
                TWR.useResource$NT(fileInputStream0);
                FileChannel fileChannel0 = fileInputStream0.getChannel();
                long v = fileChannel0.size();
                return fileChannel0.map(FileChannel.MapMode.READ_ONLY, 0L, v);
            }
        }
        catch(IOException unused_ex) {
        }
        return null;
    }

    public static Long l(Object object0) {
        if(object0 instanceof Integer) {
            return ((Integer)object0).longValue();
        }
        return object0 instanceof Long ? ((Long)object0) : null;
    }

    public static void m(Activity activity0, String[] arr_s, int v) {
        HashSet hashSet0 = new HashSet();
        int v1 = 0;
        for(int v2 = 0; v2 < arr_s.length; ++v2) {
            if(TextUtils.isEmpty(arr_s[v2])) {
                throw new IllegalArgumentException(d2.b.f(new StringBuilder("Permission request for permissions "), Arrays.toString(arr_s), " must not contain null or empty values"));
            }
            if(Build.VERSION.SDK_INT < 33 && TextUtils.equals(arr_s[v2], "android.permission.POST_NOTIFICATIONS")) {
                hashSet0.add(v2);
            }
        }
        int v3 = hashSet0.size();
        String[] arr_s1 = v3 <= 0 ? arr_s : new String[arr_s.length - v3];
        if(v3 <= 0) {
        label_21:
            if(Build.VERSION.SDK_INT >= 23) {
                A.a.k(activity0, arr_s, v);
            }
        }
        else if(v3 != arr_s.length) {
            int v4 = 0;
            while(true) {
                if(v1 >= arr_s.length) {
                    goto label_21;
                }
                if(!hashSet0.contains(v1)) {
                    arr_s1[v4] = arr_s[v1];
                    ++v4;
                }
                ++v1;
            }
        }
    }

    public static void n(View view0, CharSequence charSequence0) {
        if(Build.VERSION.SDK_INT >= 26) {
            J0.a(view0, charSequence0);
            return;
        }
        if(L0.s != null && L0.s.i == view0) {
            L0.b(null);
        }
        if(TextUtils.isEmpty(charSequence0)) {
            L0 l00 = L0.t;
            if(l00 != null && l00.i == view0) {
                l00.a();
            }
            view0.setOnLongClickListener(null);
            view0.setLongClickable(false);
            view0.setOnHoverListener(null);
            return;
        }
        new L0(view0, charSequence0);
    }

    public static boolean o(d d0, String s) {
        int v = Build.VERSION.SDK_INT;
        if(v >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", s)) {
            if(v >= 0x20) {
                return A.a.x(d0, s);
            }
            if(v == 0x1F) {
                return A.a.w(d0, s);
            }
            return v < 23 ? false : A.a.v(d0, s);
        }
        return false;
    }
}

