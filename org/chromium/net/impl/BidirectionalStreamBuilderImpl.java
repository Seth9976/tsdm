package org.chromium.net.impl;

import android.annotation.SuppressLint;
import android.os.Build.VERSION;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Executor;
import org.chromium.net.BidirectionalStream.Callback;
import org.chromium.net.BidirectionalStream;
import org.chromium.net.ExperimentalBidirectionalStream.Builder;
import org.chromium.net.ExperimentalBidirectionalStream;

public class BidirectionalStreamBuilderImpl extends Builder {
    private final Callback mCallback;
    private final CronetEngineBase mCronetEngine;
    private boolean mDelayRequestHeadersUntilFirstFlush;
    private final Executor mExecutor;
    private String mHttpMethod;
    private long mNetworkHandle;
    private int mPriority;
    private Collection mRequestAnnotations;
    private final ArrayList mRequestHeaders;
    private int mTrafficStatsTag;
    private boolean mTrafficStatsTagSet;
    private int mTrafficStatsUid;
    private boolean mTrafficStatsUidSet;
    private final String mUrl;

    public BidirectionalStreamBuilderImpl(String s, Callback bidirectionalStream$Callback0, Executor executor0, CronetEngineBase cronetEngineBase0) {
        this.mRequestHeaders = new ArrayList();
        this.mHttpMethod = "POST";
        this.mPriority = 3;
        this.mNetworkHandle = -1L;
        if(s == null) {
            throw new NullPointerException("URL is required.");
        }
        if(bidirectionalStream$Callback0 == null) {
            throw new NullPointerException("Callback is required.");
        }
        if(executor0 == null) {
            throw new NullPointerException("Executor is required.");
        }
        if(cronetEngineBase0 == null) {
            throw new NullPointerException("CronetEngine is required.");
        }
        this.mUrl = s;
        this.mCallback = bidirectionalStream$Callback0;
        this.mExecutor = executor0;
        this.mCronetEngine = cronetEngineBase0;
    }

    @Override  // org.chromium.net.ExperimentalBidirectionalStream$Builder
    public org.chromium.net.BidirectionalStream.Builder addHeader(String s, String s1) {
        return this.addHeader(s, s1);
    }

    @Override  // org.chromium.net.ExperimentalBidirectionalStream$Builder
    public Builder addHeader(String s, String s1) {
        return this.addHeader(s, s1);
    }

    public BidirectionalStreamBuilderImpl addHeader(String s, String s1) {
        if(s == null) {
            throw new NullPointerException("Invalid header name.");
        }
        if(s1 == null) {
            throw new NullPointerException("Invalid header value.");
        }
        AbstractMap.SimpleImmutableEntry abstractMap$SimpleImmutableEntry0 = new AbstractMap.SimpleImmutableEntry(s, s1);
        this.mRequestHeaders.add(abstractMap$SimpleImmutableEntry0);
        return this;
    }

    @Override  // org.chromium.net.ExperimentalBidirectionalStream$Builder
    public org.chromium.net.BidirectionalStream.Builder addRequestAnnotation(Object object0) {
        return this.addRequestAnnotation(object0);
    }

    @Override  // org.chromium.net.ExperimentalBidirectionalStream$Builder
    public Builder addRequestAnnotation(Object object0) {
        if(object0 == null) {
            throw new NullPointerException("Invalid metrics annotation.");
        }
        if(this.mRequestAnnotations == null) {
            this.mRequestAnnotations = new ArrayList();
        }
        this.mRequestAnnotations.add(object0);
        return this;
    }

    @Override  // org.chromium.net.ExperimentalBidirectionalStream$Builder
    public Builder bindToNetwork(long v) {
        if(Build.VERSION.SDK_INT < 23) {
            throw new UnsupportedOperationException("The multi-network API is available starting from Android Marshmallow");
        }
        this.mNetworkHandle = v;
        return this;
    }

    @Override  // org.chromium.net.ExperimentalBidirectionalStream$Builder
    @SuppressLint({"WrongConstant"})
    public BidirectionalStream build() {
        return this.build();
    }

    @Override  // org.chromium.net.ExperimentalBidirectionalStream$Builder
    @SuppressLint({"WrongConstant"})
    public ExperimentalBidirectionalStream build() {
        return this.mCronetEngine.createBidirectionalStream(this.mUrl, this.mCallback, this.mExecutor, this.mHttpMethod, this.mRequestHeaders, this.mPriority, this.mDelayRequestHeadersUntilFirstFlush, this.mRequestAnnotations, this.mTrafficStatsTagSet, this.mTrafficStatsTag, this.mTrafficStatsUidSet, this.mTrafficStatsUid, this.mNetworkHandle);
    }

    @Override  // org.chromium.net.ExperimentalBidirectionalStream$Builder
    public org.chromium.net.BidirectionalStream.Builder delayRequestHeadersUntilFirstFlush(boolean z) {
        return this.delayRequestHeadersUntilFirstFlush(z);
    }

    @Override  // org.chromium.net.ExperimentalBidirectionalStream$Builder
    public Builder delayRequestHeadersUntilFirstFlush(boolean z) {
        return this.delayRequestHeadersUntilFirstFlush(z);
    }

    public BidirectionalStreamBuilderImpl delayRequestHeadersUntilFirstFlush(boolean z) {
        this.mDelayRequestHeadersUntilFirstFlush = z;
        return this;
    }

    @Override  // org.chromium.net.ExperimentalBidirectionalStream$Builder
    public org.chromium.net.BidirectionalStream.Builder setHttpMethod(String s) {
        return this.setHttpMethod(s);
    }

    @Override  // org.chromium.net.ExperimentalBidirectionalStream$Builder
    public Builder setHttpMethod(String s) {
        return this.setHttpMethod(s);
    }

    public BidirectionalStreamBuilderImpl setHttpMethod(String s) {
        if(s == null) {
            throw new NullPointerException("Method is required.");
        }
        this.mHttpMethod = s;
        return this;
    }

    @Override  // org.chromium.net.ExperimentalBidirectionalStream$Builder
    public org.chromium.net.BidirectionalStream.Builder setPriority(int v) {
        return this.setPriority(v);
    }

    @Override  // org.chromium.net.ExperimentalBidirectionalStream$Builder
    public Builder setPriority(int v) {
        return this.setPriority(v);
    }

    public BidirectionalStreamBuilderImpl setPriority(int v) {
        this.mPriority = v;
        return this;
    }

    @Override  // org.chromium.net.ExperimentalBidirectionalStream$Builder
    public org.chromium.net.BidirectionalStream.Builder setTrafficStatsTag(int v) {
        return this.setTrafficStatsTag(v);
    }

    @Override  // org.chromium.net.ExperimentalBidirectionalStream$Builder
    public Builder setTrafficStatsTag(int v) {
        this.mTrafficStatsTagSet = true;
        this.mTrafficStatsTag = v;
        return this;
    }

    @Override  // org.chromium.net.ExperimentalBidirectionalStream$Builder
    public org.chromium.net.BidirectionalStream.Builder setTrafficStatsUid(int v) {
        return this.setTrafficStatsUid(v);
    }

    @Override  // org.chromium.net.ExperimentalBidirectionalStream$Builder
    public Builder setTrafficStatsUid(int v) {
        this.mTrafficStatsUidSet = true;
        this.mTrafficStatsUid = v;
        return this;
    }
}

