package org.chromium.net;

public final class GURLUtils {
    public interface Natives {
        String getOrigin(String arg1);
    }

    public static String getOrigin(String s) {
        return GURLUtilsJni.get().getOrigin(s);
    }
}

