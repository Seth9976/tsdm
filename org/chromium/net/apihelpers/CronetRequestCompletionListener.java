package org.chromium.net.apihelpers;

import org.chromium.net.CronetException;
import org.chromium.net.UrlResponseInfo;

public interface CronetRequestCompletionListener {
    void onCanceled(UrlResponseInfo arg1);

    void onFailed(UrlResponseInfo arg1, CronetException arg2);

    void onSucceeded(UrlResponseInfo arg1, Object arg2);
}

