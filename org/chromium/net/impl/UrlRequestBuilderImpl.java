package org.chromium.net.impl;

import android.os.Build.VERSION;
import android.util.Log;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Executor;
import org.chromium.net.ExperimentalUrlRequest.Builder;
import org.chromium.net.ExperimentalUrlRequest;
import org.chromium.net.RequestFinishedInfo.Listener;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UrlRequest.Callback;
import org.chromium.net.UrlRequest;

public class UrlRequestBuilderImpl extends Builder {
    private static final String ACCEPT_ENCODING = "Accept-Encoding";
    private static final String TAG = "UrlRequestBuilderImpl";
    private boolean mAllowDirectExecutor;
    private final Callback mCallback;
    private final CronetEngineBase mCronetEngine;
    private boolean mDisableCache;
    private boolean mDisableConnectionMigration;
    private final Executor mExecutor;
    private int mIdempotency;
    private String mMethod;
    private long mNetworkHandle;
    private int mPriority;
    private Collection mRequestAnnotations;
    private Listener mRequestFinishedListener;
    private final ArrayList mRequestHeaders;
    private int mTrafficStatsTag;
    private boolean mTrafficStatsTagSet;
    private int mTrafficStatsUid;
    private boolean mTrafficStatsUidSet;
    private UploadDataProvider mUploadDataProvider;
    private Executor mUploadDataProviderExecutor;
    private final String mUrl;

    public UrlRequestBuilderImpl(String s, Callback urlRequest$Callback0, Executor executor0, CronetEngineBase cronetEngineBase0) {
        this.mRequestHeaders = new ArrayList();
        this.mPriority = 3;
        this.mNetworkHandle = -1L;
        this.mIdempotency = 0;
        if(s == null) {
            throw new NullPointerException("URL is required.");
        }
        if(urlRequest$Callback0 == null) {
            throw new NullPointerException("Callback is required.");
        }
        if(executor0 == null) {
            throw new NullPointerException("Executor is required.");
        }
        if(cronetEngineBase0 == null) {
            throw new NullPointerException("CronetEngine is required.");
        }
        this.mUrl = s;
        this.mCallback = urlRequest$Callback0;
        this.mExecutor = executor0;
        this.mCronetEngine = cronetEngineBase0;
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public Builder addHeader(String s, String s1) {
        return this.addHeader(s, s1);
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public org.chromium.net.UrlRequest.Builder addHeader(String s, String s1) {
        return this.addHeader(s, s1);
    }

    public UrlRequestBuilderImpl addHeader(String s, String s1) {
        if(s == null) {
            throw new NullPointerException("Invalid header name.");
        }
        if(s1 == null) {
            throw new NullPointerException("Invalid header value.");
        }
        if("Accept-Encoding".equalsIgnoreCase(s)) {
            Log.w("UrlRequestBuilderImpl", "It\'s not necessary to set Accept-Encoding on requests - cronet will do this automatically for you, and setting it yourself has no effect. See https://crbug.com/581399 for details.", new Exception());
            return this;
        }
        Pair pair0 = Pair.create(s, s1);
        this.mRequestHeaders.add(pair0);
        return this;
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public Builder addRequestAnnotation(Object object0) {
        return this.addRequestAnnotation(object0);
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public org.chromium.net.UrlRequest.Builder addRequestAnnotation(Object object0) {
        return this.addRequestAnnotation(object0);
    }

    public UrlRequestBuilderImpl addRequestAnnotation(Object object0) {
        if(object0 == null) {
            throw new NullPointerException("Invalid metrics annotation.");
        }
        if(this.mRequestAnnotations == null) {
            this.mRequestAnnotations = new ArrayList();
        }
        this.mRequestAnnotations.add(object0);
        return this;
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public Builder allowDirectExecutor() {
        return this.allowDirectExecutor();
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public org.chromium.net.UrlRequest.Builder allowDirectExecutor() {
        return this.allowDirectExecutor();
    }

    public UrlRequestBuilderImpl allowDirectExecutor() {
        this.mAllowDirectExecutor = true;
        return this;
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public Builder bindToNetwork(long v) {
        return this.bindToNetwork(v);
    }

    public UrlRequestBuilderImpl bindToNetwork(long v) {
        if(Build.VERSION.SDK_INT < 23) {
            throw new UnsupportedOperationException("The multi-network API is available starting from Android Marshmallow");
        }
        this.mNetworkHandle = v;
        return this;
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public ExperimentalUrlRequest build() {
        return this.build();
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public UrlRequest build() {
        return this.build();
    }

    public UrlRequestBase build() {
        UrlRequestBase urlRequestBase0 = this.mCronetEngine.createRequest(this.mUrl, this.mCallback, this.mExecutor, this.mPriority, this.mRequestAnnotations, this.mDisableCache, this.mDisableConnectionMigration, this.mAllowDirectExecutor, this.mTrafficStatsTagSet, this.mTrafficStatsTag, this.mTrafficStatsUidSet, this.mTrafficStatsUid, this.mRequestFinishedListener, this.mIdempotency, this.mNetworkHandle);
        String s = this.mMethod;
        if(s != null) {
            urlRequestBase0.setHttpMethod(s);
        }
        for(Object object0: this.mRequestHeaders) {
            urlRequestBase0.addHeader(((String)((Pair)object0).first), ((String)((Pair)object0).second));
        }
        UploadDataProvider uploadDataProvider0 = this.mUploadDataProvider;
        if(uploadDataProvider0 != null) {
            urlRequestBase0.setUploadDataProvider(uploadDataProvider0, this.mUploadDataProviderExecutor);
        }
        return urlRequestBase0;
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public Builder disableCache() {
        return this.disableCache();
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public org.chromium.net.UrlRequest.Builder disableCache() {
        return this.disableCache();
    }

    public UrlRequestBuilderImpl disableCache() {
        this.mDisableCache = true;
        return this;
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public Builder disableConnectionMigration() {
        return this.disableConnectionMigration();
    }

    public UrlRequestBuilderImpl disableConnectionMigration() {
        this.mDisableConnectionMigration = true;
        return this;
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public Builder setHttpMethod(String s) {
        if(s == null) {
            throw new NullPointerException("Method is required.");
        }
        this.mMethod = s;
        return this;
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public org.chromium.net.UrlRequest.Builder setHttpMethod(String s) {
        return this.setHttpMethod(s);
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public Builder setIdempotency(int v) {
        return this.setIdempotency(v);
    }

    public UrlRequestBuilderImpl setIdempotency(int v) {
        this.mIdempotency = v;
        return this;
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public Builder setPriority(int v) {
        return this.setPriority(v);
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public org.chromium.net.UrlRequest.Builder setPriority(int v) {
        return this.setPriority(v);
    }

    public UrlRequestBuilderImpl setPriority(int v) {
        this.mPriority = v;
        return this;
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public Builder setRequestFinishedListener(Listener requestFinishedInfo$Listener0) {
        return this.setRequestFinishedListener(requestFinishedInfo$Listener0);
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public org.chromium.net.UrlRequest.Builder setRequestFinishedListener(Listener requestFinishedInfo$Listener0) {
        return this.setRequestFinishedListener(requestFinishedInfo$Listener0);
    }

    public UrlRequestBuilderImpl setRequestFinishedListener(Listener requestFinishedInfo$Listener0) {
        this.mRequestFinishedListener = requestFinishedInfo$Listener0;
        return this;
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public Builder setTrafficStatsTag(int v) {
        return this.setTrafficStatsTag(v);
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public org.chromium.net.UrlRequest.Builder setTrafficStatsTag(int v) {
        return this.setTrafficStatsTag(v);
    }

    public UrlRequestBuilderImpl setTrafficStatsTag(int v) {
        this.mTrafficStatsTagSet = true;
        this.mTrafficStatsTag = v;
        return this;
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public Builder setTrafficStatsUid(int v) {
        return this.setTrafficStatsUid(v);
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public org.chromium.net.UrlRequest.Builder setTrafficStatsUid(int v) {
        return this.setTrafficStatsUid(v);
    }

    public UrlRequestBuilderImpl setTrafficStatsUid(int v) {
        this.mTrafficStatsUidSet = true;
        this.mTrafficStatsUid = v;
        return this;
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public Builder setUploadDataProvider(UploadDataProvider uploadDataProvider0, Executor executor0) {
        return this.setUploadDataProvider(uploadDataProvider0, executor0);
    }

    @Override  // org.chromium.net.ExperimentalUrlRequest$Builder
    public org.chromium.net.UrlRequest.Builder setUploadDataProvider(UploadDataProvider uploadDataProvider0, Executor executor0) {
        return this.setUploadDataProvider(uploadDataProvider0, executor0);
    }

    public UrlRequestBuilderImpl setUploadDataProvider(UploadDataProvider uploadDataProvider0, Executor executor0) {
        if(uploadDataProvider0 == null) {
            throw new NullPointerException("Invalid UploadDataProvider.");
        }
        if(executor0 == null) {
            throw new NullPointerException("Invalid UploadDataProvider Executor.");
        }
        if(this.mMethod == null) {
            this.mMethod = "POST";
        }
        this.mUploadDataProvider = uploadDataProvider0;
        this.mUploadDataProviderExecutor = executor0;
        return this;
    }
}

