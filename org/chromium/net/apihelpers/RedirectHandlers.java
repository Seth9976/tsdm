package org.chromium.net.apihelpers;

import b;
import org.chromium.net.UrlResponseInfo;

public class RedirectHandlers {
    public static boolean a(UrlResponseInfo urlResponseInfo0, String s) {
        return true;
    }

    public static RedirectHandler alwaysFollow() {
        return new b(9);
    }

    public static boolean b(UrlResponseInfo urlResponseInfo0, String s) {
        return false;
    }

    private static boolean lambda$alwaysFollow$1(UrlResponseInfo urlResponseInfo0, String s) [...] // Inlined contents

    private static boolean lambda$neverFollow$0(UrlResponseInfo urlResponseInfo0, String s) [...] // Inlined contents

    public static RedirectHandler neverFollow() {
        return new b(8);
    }
}

