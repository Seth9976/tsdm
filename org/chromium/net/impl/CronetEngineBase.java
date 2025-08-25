package org.chromium.net.impl;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;
import org.chromium.net.BidirectionalStream.Callback;
import org.chromium.net.ExperimentalBidirectionalStream;
import org.chromium.net.ExperimentalCronetEngine;
import org.chromium.net.ExperimentalUrlRequest.Builder;
import org.chromium.net.RequestFinishedInfo.Listener;

public abstract class CronetEngineBase extends ExperimentalCronetEngine {
    @Retention(RetentionPolicy.SOURCE)
    public @interface Idempotency {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RequestPriority {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface StreamPriority {
    }

    protected static final long DEFAULT_NETWORK_HANDLE = -1L;

    public abstract ExperimentalBidirectionalStream createBidirectionalStream(String arg1, Callback arg2, Executor arg3, String arg4, List arg5, int arg6, boolean arg7, Collection arg8, boolean arg9, int arg10, boolean arg11, int arg12, long arg13);

    public abstract UrlRequestBase createRequest(String arg1, org.chromium.net.UrlRequest.Callback arg2, Executor arg3, int arg4, Collection arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9, int arg10, boolean arg11, int arg12, Listener arg13, int arg14, long arg15);

    @Override  // org.chromium.net.ExperimentalCronetEngine
    public Builder newUrlRequestBuilder(String s, org.chromium.net.UrlRequest.Callback urlRequest$Callback0, Executor executor0) {
        return new UrlRequestBuilderImpl(s, urlRequest$Callback0, executor0, this);
    }

    @Override  // org.chromium.net.ExperimentalCronetEngine
    public org.chromium.net.UrlRequest.Builder newUrlRequestBuilder(String s, org.chromium.net.UrlRequest.Callback urlRequest$Callback0, Executor executor0) {
        return this.newUrlRequestBuilder(s, urlRequest$Callback0, executor0);
    }
}

