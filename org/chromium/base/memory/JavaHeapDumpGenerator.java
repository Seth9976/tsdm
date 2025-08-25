package org.chromium.base.memory;

import android.os.Debug;
import android.util.Log;
import java.io.IOException;
import org.chromium.base.annotations.CalledByNative;

public final class JavaHeapDumpGenerator {
    @CalledByNative
    public static boolean generateHprof(String s) {
        try {
            Debug.dumpHprofData(s);
            return true;
        }
        catch(IOException iOException0) {
            Log.i("cr_JavaHprofGenerator", "Error writing to file " + s + ". Error: " + iOException0.getMessage());
            return false;
        }
    }
}

