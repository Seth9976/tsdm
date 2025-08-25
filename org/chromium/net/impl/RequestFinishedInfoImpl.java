package org.chromium.net.impl;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collection;
import java.util.Collections;
import org.chromium.net.CronetException;
import org.chromium.net.RequestFinishedInfo.Metrics;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UrlResponseInfo;

public class RequestFinishedInfoImpl extends RequestFinishedInfo {
    @Retention(RetentionPolicy.SOURCE)
    public @interface FinishedReason {
    }

    private final Collection mAnnotations;
    private final CronetException mException;
    private final int mFinishedReason;
    private final Metrics mMetrics;
    private final UrlResponseInfo mResponseInfo;
    private final String mUrl;

    public RequestFinishedInfoImpl(String s, Collection collection0, Metrics requestFinishedInfo$Metrics0, int v, UrlResponseInfo urlResponseInfo0, CronetException cronetException0) {
        this.mUrl = s;
        this.mAnnotations = collection0;
        this.mMetrics = requestFinishedInfo$Metrics0;
        this.mFinishedReason = v;
        this.mResponseInfo = urlResponseInfo0;
        this.mException = cronetException0;
    }

    @Override  // org.chromium.net.RequestFinishedInfo
    public Collection getAnnotations() {
        Collection collection0 = this.mAnnotations;
        return collection0 == null ? Collections.EMPTY_LIST : collection0;
    }

    @Override  // org.chromium.net.RequestFinishedInfo
    public CronetException getException() {
        return this.mException;
    }

    @Override  // org.chromium.net.RequestFinishedInfo
    public int getFinishedReason() {
        return this.mFinishedReason;
    }

    @Override  // org.chromium.net.RequestFinishedInfo
    public Metrics getMetrics() {
        return this.mMetrics;
    }

    @Override  // org.chromium.net.RequestFinishedInfo
    public UrlResponseInfo getResponseInfo() {
        return this.mResponseInfo;
    }

    @Override  // org.chromium.net.RequestFinishedInfo
    public String getUrl() {
        return this.mUrl;
    }
}

