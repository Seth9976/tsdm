package H;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.storage.StorageManager;
import android.view.WindowManager;

public abstract class b {
    public static int a(Context context0) {
        return context0.checkSelfPermission("android.permission.POST_NOTIFICATIONS");
    }

    public static Object j(Activity activity0) {
        return activity0.getSystemService(WindowManager.class);
    }

    public static Object k(Context context0) {
        return context0.getSystemService(WindowManager.class);
    }

    public static void n(ConnectivityManager connectivityManager0) {
        connectivityManager0.reportNetworkConnectivity(null, false);
    }

    public static Object y(Context context0) {
        return context0.getSystemService(StorageManager.class);
    }
}

