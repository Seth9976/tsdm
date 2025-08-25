package org.chromium.net.apihelpers;

import org.chromium.net.UrlResponseInfo;

public interface RedirectHandler {
    boolean shouldFollowRedirect(UrlResponseInfo arg1, String arg2);
}

