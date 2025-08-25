package W0;

import F0.k;
import android.content.Context;
import android.os.Trace;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.Callable;
import l1.a;

public final class c implements Callable {
    public final Context i;
    public final e j;

    public c(e e0, Context context0) {
        this.j = e0;
        this.i = context0;
    }

    @Override
    public final Object call() {
        d d0;
        Context context0 = this.i;
        e e0 = this.j;
        a.b("FlutterLoader initTask");
        try {
            e0.getClass();
            FlutterJNI flutterJNI0 = e0.e;
            try {
                flutterJNI0.loadLibrary(context0);
            }
            catch(UnsatisfiedLinkError unsatisfiedLinkError0) {
                if(!unsatisfiedLinkError0.toString().contains("couldn\'t find \"libflutter.so\"") && !unsatisfiedLinkError0.toString().contains("dlopen failed: library \"libflutter.so\" not found")) {
                    throw unsatisfiedLinkError0;
                }
                File file0 = new File(e0.d.d);
                String[] arr_s = file0.list();
                throw new UnsupportedOperationException("Could not load libflutter.so this is possibly because the application is running on an architecture that Flutter Android does not support (e.g. x86) see https://docs.flutter.dev/deployment/android#what-are-the-supported-target-architectures for more detail.\nApp is using cpu architecture: aarch64, and the native libraries directory (with path " + file0.getAbsolutePath() + ") " + (file0.exists() ? "contains the following files: " + Arrays.toString(arr_s) : "does not exist."), unsatisfiedLinkError0);
            }
            flutterJNI0.updateRefreshRate();
            e0.f.execute(new k(this, 3));
            File file1 = context0.getFilesDir();
            if(file1 == null) {
                file1 = new File(android.support.v4.media.session.a.C(context0), "files");
            }
            String s = file1.getPath();
            File file2 = context0.getCodeCacheDir();
            if(file2 == null) {
                file2 = context0.getCacheDir();
            }
            if(file2 == null) {
                file2 = new File(android.support.v4.media.session.a.C(context0), "cache");
            }
            String s1 = file2.getPath();
            File file3 = context0.getDir("flutter", 0);
            if(file3 == null) {
                file3 = new File(android.support.v4.media.session.a.C(context0), "app_flutter");
            }
            file3.getPath();
            d0 = new d(s, s1);
        }
        catch(Throwable throwable0) {
            try {
                Trace.endSection();
            }
            catch(Throwable throwable1) {
                throwable0.addSuppressed(throwable1);
            }
            throw throwable0;
        }
        Trace.endSection();
        return d0;
    }
}

