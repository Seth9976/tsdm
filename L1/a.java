package l1;

import android.os.Trace;

public abstract class a implements AutoCloseable {
    public static String a(String s) {
        return s.length() >= 0x7C ? s.substring(0, 0x7C) + "..." : s;
    }

    public static void b(String s) {
        Trace.beginSection(b.a.l0(a.a(s)));
    }
}

