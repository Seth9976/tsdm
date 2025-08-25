package org.chromium.net;

public final class HttpUtil {
    interface Natives {
        boolean isAllowedHeader(String arg1, String arg2);
    }

    public static boolean isAllowedHeader(String s, String s1) {
        return HttpUtilJni.get().isAllowedHeader(s, s1);
    }
}

