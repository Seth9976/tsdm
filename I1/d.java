package i1;

import Y0.a;
import Y0.b;
import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;

public class d implements b {
    public Context i;

    public final ArrayList a(c c0) {
        String s;
        ArrayList arrayList0 = new ArrayList();
        Context context0 = this.i;
        switch(c0.ordinal()) {
            case 0: {
                s = null;
                break;
            }
            case 1: {
                s = "music";
                break;
            }
            case 2: {
                s = "podcasts";
                break;
            }
            case 3: {
                s = "ringtones";
                break;
            }
            case 4: {
                s = "alarms";
                break;
            }
            case 5: {
                s = "notifications";
                break;
            }
            case 6: {
                s = "pictures";
                break;
            }
            case 7: {
                s = "movies";
                break;
            }
            case 8: {
                s = "downloads";
                break;
            }
            case 9: {
                s = "dcim";
                break;
            }
            case 10: {
                s = "documents";
                break;
            }
            default: {
                throw new RuntimeException("Unrecognized directory: " + c0);
            }
        }
        File[] arr_file = context0.getExternalFilesDirs(s);
        for(int v = 0; v < arr_file.length; ++v) {
            File file0 = arr_file[v];
            if(file0 != null) {
                arrayList0.add(file0.getAbsolutePath());
            }
        }
        return arrayList0;
    }

    @Override  // Y0.b
    public final void onAttachedToEngine(a a0) {
        try {
            d2.b.n(a0.b, this);
        }
        catch(Exception exception0) {
            Log.e("PathProviderPlugin", "Received exception while setting up PathProviderPlugin", exception0);
        }
        this.i = a0.a;
    }

    @Override  // Y0.b
    public final void onDetachedFromEngine(a a0) {
        d2.b.n(a0.b, null);
    }
}

