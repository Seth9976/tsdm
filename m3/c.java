package m3;

import android.content.SharedPreferences;
import android.os.StrictMode.ThreadPolicy;
import android.os.StrictMode;
import android.preference.PreferenceManager;
import s3.h;

public abstract class c {
    public static final SharedPreferences a;

    static {
        SharedPreferences sharedPreferences0;
        StrictMode.ThreadPolicy strictMode$ThreadPolicy0 = StrictMode.allowThreadDiskWrites();
        try {
            sharedPreferences0 = PreferenceManager.getDefaultSharedPreferences(h.g);
        }
        catch(Throwable throwable0) {
            if(strictMode$ThreadPolicy0 != null) {
                try {
                    StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
                }
                catch(Throwable throwable1) {
                    throwable0.addSuppressed(throwable1);
                }
            }
            throw throwable0;
        }
        if(strictMode$ThreadPolicy0 != null) {
            StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
        }
        c.a = sharedPreferences0;
    }
}

