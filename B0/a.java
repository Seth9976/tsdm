package b0;

import android.os.Trace;

public abstract class a {
    public static void a(int v, String s) {
        Trace.beginAsyncSection(s, v);
    }

    public static void b(int v, String s) {
        Trace.endAsyncSection(s, v);
    }

    public static boolean c() {
        return Trace.isEnabled();
    }
}

