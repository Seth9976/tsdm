package org.chromium.net.impl;

import android.os.Build.VERSION;
import android.os.ConditionVariable;
import android.util.Log;
import java.net.Proxy.Type;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandlerFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import m3.h;
import m3.i;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.build.annotations.UsedByReflection;
import org.chromium.net.BidirectionalStream.Callback;
import org.chromium.net.CronetEngine;
import org.chromium.net.ExperimentalBidirectionalStream;
import org.chromium.net.NetworkQualityRttListener;
import org.chromium.net.NetworkQualityThroughputListener;
import org.chromium.net.RequestContextConfigOptions.Builder;
import org.chromium.net.RequestContextConfigOptions;
import org.chromium.net.RequestFinishedInfo.Listener;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.urlconnection.CronetHttpURLConnection;
import org.chromium.net.urlconnection.CronetURLStreamHandlerFactory;

@UsedByReflection
public class CronetUrlRequestContext extends CronetEngineBase {
    interface Natives {
        void addPkp(long arg1, String arg2, byte[][] arg3, boolean arg4, long arg5);

        void addQuicHint(long arg1, String arg2, int arg3, int arg4);

        void configureNetworkQualityEstimatorForTesting(long arg1, CronetUrlRequestContext arg2, boolean arg3, boolean arg4, boolean arg5);

        long createRequestContextAdapter(long arg1);

        long createRequestContextConfig(byte[] arg1);

        void destroy(long arg1, CronetUrlRequestContext arg2);

        boolean getEnableTelemetry(long arg1, CronetUrlRequestContext arg2);

        byte[] getHistogramDeltas();

        void initRequestContextOnInitThread(long arg1, CronetUrlRequestContext arg2);

        void provideRTTObservations(long arg1, CronetUrlRequestContext arg2, boolean arg3);

        void provideThroughputObservations(long arg1, CronetUrlRequestContext arg2, boolean arg3);

        int setMinLogLevel(int arg1);

        void startNetLogToDisk(long arg1, CronetUrlRequestContext arg2, String arg3, boolean arg4, int arg5);

        boolean startNetLogToFile(long arg1, CronetUrlRequestContext arg2, String arg3, boolean arg4);

        void stopNetLog(long arg1, CronetUrlRequestContext arg2);
    }

    private static final int LOG_DEBUG = -1;
    private static final int LOG_NONE = 3;
    static final String LOG_TAG = "CronetUrlRequestContext";
    private static final int LOG_VERBOSE = -2;
    private final AtomicInteger mActiveRequestCount;
    private final int mCronetEngineId;
    private int mDownstreamThroughputKbps;
    private int mEffectiveConnectionType;
    private final boolean mEnableTelemetry;
    private final Object mFinishedListenerLock;
    private final Map mFinishedListenerMap;
    private int mHttpRttMs;
    private final String mInUseStoragePath;
    private final ConditionVariable mInitCompleted;
    private boolean mIsLogging;
    private boolean mIsStoppingNetLog;
    private final Object mLock;
    private final CronetLogger mLogger;
    private long mNetworkHandle;
    private final boolean mNetworkQualityEstimatorEnabled;
    private final Object mNetworkQualityLock;
    private Thread mNetworkThread;
    private final i mRttListenerList;
    private final ConditionVariable mStopNetLogCompleted;
    private final i mThroughputListenerList;
    private int mTransportRttMs;
    private long mUrlRequestContextAdapter;
    private static final HashSet sInUseStoragePaths;

    static {
        CronetUrlRequestContext.sInUseStoragePaths = new HashSet();
    }

    @UsedByReflection
    public CronetUrlRequestContext(CronetEngineBuilderImpl cronetEngineBuilderImpl0) {
        Object object0 = new Object();
        this.mLock = object0;
        this.mInitCompleted = new ConditionVariable(false);
        this.mActiveRequestCount = new AtomicInteger(0);
        this.mNetworkQualityLock = new Object();
        this.mFinishedListenerLock = new Object();
        this.mEffectiveConnectionType = 0;
        this.mHttpRttMs = -1;
        this.mTransportRttMs = -1;
        this.mDownstreamThroughputKbps = -1;
        i i0 = new i();
        this.mRttListenerList = i0;
        i i1 = new i();
        this.mThroughputListenerList = i1;
        this.mFinishedListenerMap = new HashMap();
        this.mStopNetLogCompleted = new ConditionVariable();
        this.mNetworkHandle = -1L;
        this.mCronetEngineId = this.hashCode();
        i0.n = false;
        i1.n = false;
        this.mNetworkQualityEstimatorEnabled = cronetEngineBuilderImpl0.networkQualityEstimatorEnabled();
        CronetLibraryLoader.ensureInitialized(cronetEngineBuilderImpl0.getContext(), cronetEngineBuilderImpl0);
        CronetUrlRequestContextJni.get().setMinLogLevel(3);
        if(cronetEngineBuilderImpl0.httpCacheMode() == 1) {
            String s = cronetEngineBuilderImpl0.storagePath();
            this.mInUseStoragePath = s;
            HashSet hashSet0 = CronetUrlRequestContext.sInUseStoragePaths;
            synchronized(hashSet0) {
                if(hashSet0.add(s)) {
                    goto label_38;
                }
            }
            throw new IllegalStateException("Disk cache storage path already in use");
        }
        else {
            this.mInUseStoragePath = null;
        }
    label_38:
        synchronized(object0) {
            long v2 = CronetUrlRequestContextJni.get().createRequestContextAdapter(CronetUrlRequestContext.createNativeUrlRequestContextConfig(cronetEngineBuilderImpl0));
            this.mUrlRequestContextAdapter = v2;
            if(v2 != 0L) {
                boolean z = CronetUrlRequestContextJni.get().getEnableTelemetry(this.mUrlRequestContextAdapter, this);
                this.mEnableTelemetry = z;
                this.mLogger = z ? CronetLoggerFactory.createLogger(cronetEngineBuilderImpl0.getContext(), CronetUrlRequestContext.getCronetSource()) : CronetLoggerFactory.createNoOpLogger();
                try {
                    CronetEngineBuilderInfo cronetLogger$CronetEngineBuilderInfo0 = new CronetEngineBuilderInfo(cronetEngineBuilderImpl0);
                    CronetVersion cronetLogger$CronetVersion0 = this.buildCronetVersion();
                    CronetSource cronetLogger$CronetSource0 = CronetUrlRequestContext.getCronetSource();
                    this.mLogger.logCronetEngineCreation(this.getCronetEngineId(), cronetLogger$CronetEngineBuilderInfo0, cronetLogger$CronetVersion0, cronetLogger$CronetSource0);
                }
                catch(RuntimeException runtimeException0) {
                    Log.e("cr_CronetUrlRequestContext", "Error while trying to log CronetEngine creation: ", runtimeException0);
                }
                CronetLibraryLoader.postToInitThread(new Runnable() {
                    @Override
                    public void run() {
                        CronetLibraryLoader.ensureInitializedOnInitThread();
                        synchronized(CronetUrlRequestContext.this.mLock) {
                            CronetUrlRequestContextJni.get().initRequestContextOnInitThread(CronetUrlRequestContext.this.mUrlRequestContextAdapter, CronetUrlRequestContext.this);
                        }
                    }
                });
                return;
            }
        }
        throw new NullPointerException("Context Adapter creation failed.");
    }

    @Override  // org.chromium.net.CronetEngine
    public void addRequestFinishedListener(Listener requestFinishedInfo$Listener0) {
        synchronized(this.mFinishedListenerLock) {
            RequestFinishedInfoListener versionSafeCallbacks$RequestFinishedInfoListener0 = new RequestFinishedInfoListener(requestFinishedInfo$Listener0);
            this.mFinishedListenerMap.put(requestFinishedInfo$Listener0, versionSafeCallbacks$RequestFinishedInfoListener0);
        }
    }

    @Override  // org.chromium.net.CronetEngine
    public void addRttListener(NetworkQualityRttListener networkQualityRttListener0) {
        if(!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized(this.mNetworkQualityLock) {
            if(this.mRttListenerList.isEmpty()) {
                synchronized(this.mLock) {
                    this.checkHaveAdapter();
                    CronetUrlRequestContextJni.get().provideRTTObservations(this.mUrlRequestContextAdapter, this, true);
                }
            }
            NetworkQualityRttListenerWrapper versionSafeCallbacks$NetworkQualityRttListenerWrapper0 = new NetworkQualityRttListenerWrapper(networkQualityRttListener0);
            this.mRttListenerList.d(versionSafeCallbacks$NetworkQualityRttListenerWrapper0);
        }
    }

    @Override  // org.chromium.net.CronetEngine
    public void addThroughputListener(NetworkQualityThroughputListener networkQualityThroughputListener0) {
        if(!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized(this.mNetworkQualityLock) {
            if(this.mThroughputListenerList.isEmpty()) {
                synchronized(this.mLock) {
                    this.checkHaveAdapter();
                    CronetUrlRequestContextJni.get().provideThroughputObservations(this.mUrlRequestContextAdapter, this, true);
                }
            }
            NetworkQualityThroughputListenerWrapper versionSafeCallbacks$NetworkQualityThroughputListenerWrapper0 = new NetworkQualityThroughputListenerWrapper(networkQualityThroughputListener0);
            this.mThroughputListenerList.d(versionSafeCallbacks$NetworkQualityThroughputListenerWrapper0);
        }
    }

    @Override  // org.chromium.net.ExperimentalCronetEngine
    public void bindToNetwork(long v) {
        if(Build.VERSION.SDK_INT < 23) {
            throw new UnsupportedOperationException("The multi-network API is available starting from Android Marshmallow");
        }
        this.mNetworkHandle = v;
    }

    // 去混淆评级： 中等(60)
    private CronetVersion buildCronetVersion() {
        return new CronetVersion("113.0.5672.61");
    }

    private void checkHaveAdapter() {
        if(!this.haveRequestContextAdapter()) {
            throw new IllegalStateException("Engine is shut down.");
        }
    }

    @Override  // org.chromium.net.CronetEngine
    public void configureNetworkQualityEstimatorForTesting(boolean z, boolean z1, boolean z2) {
        if(!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized(this.mLock) {
            this.checkHaveAdapter();
            CronetUrlRequestContextJni.get().configureNetworkQualityEstimatorForTesting(this.mUrlRequestContextAdapter, this, z, z1, z2);
        }
    }

    private static int convertConnectionTypeToApiValue(int v) {
        int v1 = 1;
        switch(v) {
            case 0: {
                return 0;
            label_4:
                if(v != 2 && v != 3) {
                    v1 = 4;
                    switch(v) {
                        case 4: {
                            break;
                        }
                        case 5: {
                            return 5;
                        }
                        default: {
                            throw new RuntimeException("Internal Error: Illegal EffectiveConnectionType value " + v);
                        }
                    }
                }
                break;
            }
            case 1: {
                break;
            }
            default: {
                goto label_4;
            }
        }
        return v1;
    }

    @Override  // org.chromium.net.impl.CronetEngineBase
    public ExperimentalBidirectionalStream createBidirectionalStream(String s, Callback bidirectionalStream$Callback0, Executor executor0, String s1, List list0, int v, boolean z, Collection collection0, boolean z1, int v1, boolean z2, int v2, long v3) {
        Object object0;
        long v4 = v3 == -1L ? this.mNetworkHandle : v3;
        __monitor_enter(this.mLock);
        try {
            object0 = this.mLock;
            this.checkHaveAdapter();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(this.mLock);
        return new CronetBidirectionalStream(this, s, v, bidirectionalStream$Callback0, executor0, s1, list0, z, collection0, z1, v1, z2, v2, v4);
    }

    public static long createNativeUrlRequestContextConfig(CronetEngineBuilderImpl cronetEngineBuilderImpl0) {
        long v = CronetUrlRequestContextJni.get().createRequestContextConfig(CronetUrlRequestContext.createRequestContextConfigOptions(cronetEngineBuilderImpl0).toByteArray());
        if(v == 0L) {
            throw new IllegalArgumentException("Experimental options parsing failed.");
        }
        for(Object object0: cronetEngineBuilderImpl0.quicHints()) {
            CronetUrlRequestContextJni.get().addQuicHint(v, ((QuicHint)object0).mHost, ((QuicHint)object0).mPort, ((QuicHint)object0).mAlternatePort);
        }
        for(Object object1: cronetEngineBuilderImpl0.publicKeyPins()) {
            Natives cronetUrlRequestContext$Natives0 = CronetUrlRequestContextJni.get();
            long v1 = ((Pkp)object1).mExpirationDate.getTime();
            cronetUrlRequestContext$Natives0.addPkp(v, ((Pkp)object1).mHost, ((Pkp)object1).mHashes, ((Pkp)object1).mIncludeSubdomains, v1);
        }
        return v;
    }

    @Override  // org.chromium.net.impl.CronetEngineBase
    public UrlRequestBase createRequest(String s, org.chromium.net.UrlRequest.Callback urlRequest$Callback0, Executor executor0, int v, Collection collection0, boolean z, boolean z1, boolean z2, boolean z3, int v1, boolean z4, int v2, Listener requestFinishedInfo$Listener0, int v3, long v4) {
        Object object0;
        long v5 = v4 == -1L ? this.mNetworkHandle : v4;
        __monitor_enter(this.mLock);
        try {
            object0 = this.mLock;
            this.checkHaveAdapter();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(this.mLock);
        return new CronetUrlRequest(this, s, v, urlRequest$Callback0, executor0, collection0, z, z1, z2, z3, v1, z4, v2, requestFinishedInfo$Listener0, v3, v5);
    }

    private static RequestContextConfigOptions createRequestContextConfigOptions(CronetEngineBuilderImpl cronetEngineBuilderImpl0) {
        Builder requestContextConfigOptions$Builder0 = RequestContextConfigOptions.newBuilder().setQuicEnabled(cronetEngineBuilderImpl0.quicEnabled()).setHttp2Enabled(cronetEngineBuilderImpl0.http2Enabled()).setBrotliEnabled(cronetEngineBuilderImpl0.brotliEnabled()).setDisableCache(cronetEngineBuilderImpl0.cacheDisabled()).setHttpCacheMode(cronetEngineBuilderImpl0.httpCacheMode()).setHttpCacheMaxSize(cronetEngineBuilderImpl0.httpCacheMaxSize()).setMockCertVerifier(cronetEngineBuilderImpl0.mockCertVerifier()).setEnableNetworkQualityEstimator(cronetEngineBuilderImpl0.networkQualityEstimatorEnabled()).setBypassPublicKeyPinningForLocalTrustAnchors(cronetEngineBuilderImpl0.publicKeyPinningBypassForLocalTrustAnchorsEnabled()).setNetworkThreadPriority(cronetEngineBuilderImpl0.threadPriority(10));
        if(cronetEngineBuilderImpl0.getUserAgent() != null) {
            requestContextConfigOptions$Builder0.setUserAgent(cronetEngineBuilderImpl0.getUserAgent());
        }
        if(cronetEngineBuilderImpl0.storagePath() != null) {
            requestContextConfigOptions$Builder0.setStoragePath(cronetEngineBuilderImpl0.storagePath());
        }
        if(cronetEngineBuilderImpl0.getDefaultQuicUserAgentId() != null) {
            requestContextConfigOptions$Builder0.setQuicDefaultUserAgentId(cronetEngineBuilderImpl0.getDefaultQuicUserAgentId());
        }
        if(cronetEngineBuilderImpl0.experimentalOptions() != null) {
            requestContextConfigOptions$Builder0.setExperimentalOptions(cronetEngineBuilderImpl0.experimentalOptions());
        }
        return (RequestContextConfigOptions)requestContextConfigOptions$Builder0.build();
    }

    @Override  // org.chromium.net.CronetEngine
    public URLStreamHandlerFactory createURLStreamHandlerFactory() {
        return new CronetURLStreamHandlerFactory(this);
    }

    @Override  // org.chromium.net.CronetEngine
    public int getActiveRequestCount() {
        return this.mActiveRequestCount.get();
    }

    public int getCronetEngineId() {
        return this.mCronetEngineId;
    }

    public CronetLogger getCronetLogger() {
        return this.mLogger;
    }

    // 去混淆评级： 低(20)
    public static CronetSource getCronetSource() {
        return CronetEngine.class.getClassLoader().equals(CronetUrlRequest.class.getClassLoader()) ? CronetSource.CRONET_SOURCE_STATICALLY_LINKED : CronetSource.CRONET_SOURCE_PLAY_SERVICES;
    }

    @Override  // org.chromium.net.CronetEngine
    public int getDownstreamThroughputKbps() {
        if(!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        return this.mDownstreamThroughputKbps == -1 ? -1 : this.mDownstreamThroughputKbps;
    }

    @Override  // org.chromium.net.CronetEngine
    public int getEffectiveConnectionType() {
        if(!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        Object object0 = this.mNetworkQualityLock;
        return CronetUrlRequestContext.convertConnectionTypeToApiValue(this.mEffectiveConnectionType);
    }

    public boolean getEnableTelemetryForTesting() {
        return this.mEnableTelemetry;
    }

    @Override  // org.chromium.net.CronetEngine
    public byte[] getGlobalMetricsDeltas() {
        return CronetUrlRequestContextJni.get().getHistogramDeltas();
    }

    @Override  // org.chromium.net.CronetEngine
    public int getHttpRttMs() {
        if(!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        return this.mHttpRttMs == -1 ? -1 : this.mHttpRttMs;
    }

    private int getLoggingLevel() [...] // Inlined contents

    @Override  // org.chromium.net.CronetEngine
    public int getTransportRttMs() {
        if(!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        return this.mTransportRttMs == -1 ? -1 : this.mTransportRttMs;
    }

    public long getUrlRequestContextAdapter() {
        synchronized(this.mLock) {
            this.checkHaveAdapter();
            return this.mUrlRequestContextAdapter;
        }
    }

    @Override  // org.chromium.net.CronetEngine
    public String getVersionString() [...] // 潜在的解密器

    public boolean hasRequestFinishedListener() {
        synchronized(this.mFinishedListenerLock) {
        }
        return !this.mFinishedListenerMap.isEmpty();
    }

    private boolean haveRequestContextAdapter() {
        return this.mUrlRequestContextAdapter != 0L;
    }

    @CalledByNative
    private void initNetworkThread() {
        this.mNetworkThread = Thread.currentThread();
        this.mInitCompleted.open();
        Thread.currentThread().setName("ChromiumNet");
    }

    public boolean isNetworkThread(Thread thread0) {
        return thread0 == this.mNetworkThread;
    }

    @Override  // org.chromium.net.ExperimentalCronetEngine
    public org.chromium.net.ExperimentalBidirectionalStream.Builder newBidirectionalStreamBuilder(String s, Callback bidirectionalStream$Callback0, Executor executor0) {
        return new BidirectionalStreamBuilderImpl(s, bidirectionalStream$Callback0, executor0, this);
    }

    @Override  // org.chromium.net.impl.CronetEngineBase
    public org.chromium.net.UrlRequest.Builder newUrlRequestBuilder(String s, org.chromium.net.UrlRequest.Callback urlRequest$Callback0, Executor executor0) {
        return super.newUrlRequestBuilder(s, urlRequest$Callback0, executor0);
    }

    @CalledByNative
    private void onEffectiveConnectionTypeChanged(int v) {
        synchronized(this.mNetworkQualityLock) {
            this.mEffectiveConnectionType = v;
        }
    }

    @CalledByNative
    private void onRTTOrThroughputEstimatesComputed(int v, int v1, int v2) {
        synchronized(this.mNetworkQualityLock) {
            this.mHttpRttMs = v;
            this.mTransportRttMs = v1;
            this.mDownstreamThroughputKbps = v2;
        }
    }

    public void onRequestDestroyed() {
        this.mActiveRequestCount.decrementAndGet();
    }

    public void onRequestStarted() {
        this.mActiveRequestCount.incrementAndGet();
    }

    @CalledByNative
    private void onRttObservation(int v, long v1, int v2) {
        synchronized(this.mNetworkQualityLock) {
            Iterator iterator0 = this.mRttListenerList.iterator();
            while(((h)iterator0).hasNext()) {
                Object object1 = ((h)iterator0).next();
                org.chromium.net.impl.CronetUrlRequestContext.2 cronetUrlRequestContext$20 = new Runnable() {
                    @Override
                    public void run() {
                        ((NetworkQualityRttListenerWrapper)object1).onRttObservation(v, v1, v2);
                    }
                };
                CronetUrlRequestContext.postObservationTaskToExecutor(((NetworkQualityRttListenerWrapper)object1).getExecutor(), cronetUrlRequestContext$20);
            }
        }
    }

    @CalledByNative
    private void onThroughputObservation(int v, long v1, int v2) {
        synchronized(this.mNetworkQualityLock) {
            Iterator iterator0 = this.mThroughputListenerList.iterator();
            while(((h)iterator0).hasNext()) {
                Object object1 = ((h)iterator0).next();
                org.chromium.net.impl.CronetUrlRequestContext.3 cronetUrlRequestContext$30 = new Runnable() {
                    @Override
                    public void run() {
                        ((NetworkQualityThroughputListenerWrapper)object1).onThroughputObservation(v, v1, v2);
                    }
                };
                CronetUrlRequestContext.postObservationTaskToExecutor(((NetworkQualityThroughputListenerWrapper)object1).getExecutor(), cronetUrlRequestContext$30);
            }
        }
    }

    @Override  // org.chromium.net.CronetEngine
    public URLConnection openConnection(URL uRL0) {
        return this.openConnection(uRL0, Proxy.NO_PROXY);
    }

    @Override  // org.chromium.net.ExperimentalCronetEngine
    public URLConnection openConnection(URL uRL0, Proxy proxy0) {
        if(proxy0.type() != Proxy.Type.DIRECT) {
            throw new UnsupportedOperationException();
        }
        String s = uRL0.getProtocol();
        if(!"http".equals(s) && !"https".equals(s)) {
            throw new UnsupportedOperationException("Unexpected protocol:" + s);
        }
        return new CronetHttpURLConnection(uRL0, this);
    }

    private static void postObservationTaskToExecutor(Executor executor0, Runnable runnable0) {
        try {
            executor0.execute(runnable0);
        }
        catch(RejectedExecutionException rejectedExecutionException0) {
            Log.e("cr_CronetUrlRequestContext", "Exception posting task to executor", rejectedExecutionException0);
        }
    }

    @Override  // org.chromium.net.CronetEngine
    public void removeRequestFinishedListener(Listener requestFinishedInfo$Listener0) {
        synchronized(this.mFinishedListenerLock) {
            this.mFinishedListenerMap.remove(requestFinishedInfo$Listener0);
        }
    }

    @Override  // org.chromium.net.CronetEngine
    public void removeRttListener(NetworkQualityRttListener networkQualityRttListener0) {
        if(!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized(this.mNetworkQualityLock) {
            NetworkQualityRttListenerWrapper versionSafeCallbacks$NetworkQualityRttListenerWrapper0 = new NetworkQualityRttListenerWrapper(networkQualityRttListener0);
            if(this.mRttListenerList.k(versionSafeCallbacks$NetworkQualityRttListenerWrapper0) && this.mRttListenerList.isEmpty()) {
                synchronized(this.mLock) {
                    this.checkHaveAdapter();
                    CronetUrlRequestContextJni.get().provideRTTObservations(this.mUrlRequestContextAdapter, this, false);
                }
            }
        }
    }

    @Override  // org.chromium.net.CronetEngine
    public void removeThroughputListener(NetworkQualityThroughputListener networkQualityThroughputListener0) {
        if(!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized(this.mNetworkQualityLock) {
            NetworkQualityThroughputListenerWrapper versionSafeCallbacks$NetworkQualityThroughputListenerWrapper0 = new NetworkQualityThroughputListenerWrapper(networkQualityThroughputListener0);
            if(this.mThroughputListenerList.k(versionSafeCallbacks$NetworkQualityThroughputListenerWrapper0) && this.mThroughputListenerList.isEmpty()) {
                synchronized(this.mLock) {
                    this.checkHaveAdapter();
                    CronetUrlRequestContextJni.get().provideThroughputObservations(this.mUrlRequestContextAdapter, this, false);
                }
            }
        }
    }

    public void reportRequestFinished(RequestFinishedInfo requestFinishedInfo0) {
        synchronized(this.mFinishedListenerLock) {
            if(this.mFinishedListenerMap.isEmpty()) {
                return;
            }
            ArrayList arrayList0 = new ArrayList(this.mFinishedListenerMap.values());
        }
        for(Object object1: arrayList0) {
            org.chromium.net.impl.CronetUrlRequestContext.4 cronetUrlRequestContext$40 = new Runnable() {
                @Override
                public void run() {
                    ((RequestFinishedInfoListener)object1).onRequestFinished(requestFinishedInfo0);
                }
            };
            CronetUrlRequestContext.postObservationTaskToExecutor(((RequestFinishedInfoListener)object1).getExecutor(), cronetUrlRequestContext$40);
        }
    }

    @Override  // org.chromium.net.CronetEngine
    public void shutdown() {
        if(this.mInUseStoragePath != null) {
            synchronized(CronetUrlRequestContext.sInUseStoragePaths) {
                CronetUrlRequestContext.sInUseStoragePaths.remove(this.mInUseStoragePath);
            }
        }
        synchronized(this.mLock) {
            this.checkHaveAdapter();
            if(this.mActiveRequestCount.get() == 0) {
                if(Thread.currentThread() == this.mNetworkThread) {
                    throw new IllegalThreadStateException("Cannot shutdown from network thread.");
                }
                this.mInitCompleted.block();
                this.stopNetLog();
                synchronized(this.mLock) {
                    if(!this.haveRequestContextAdapter()) {
                        return;
                    }
                    CronetUrlRequestContextJni.get().destroy(this.mUrlRequestContextAdapter, this);
                    this.mUrlRequestContextAdapter = 0L;
                }
                return;
            }
        }
        throw new IllegalStateException("Cannot shutdown with active requests.");
    }

    @Override  // org.chromium.net.CronetEngine
    public void startNetLogToDisk(String s, boolean z, int v) {
        Throwable throwable2;
        Object object0 = this.mLock;
        __monitor_enter(object0);
        try {
            this.checkHaveAdapter();
            if(!this.mIsLogging) {
                CronetUrlRequestContextJni.get().startNetLogToDisk(this.mUrlRequestContextAdapter, this, s, z, v);
                this.mIsLogging = true;
                __monitor_exit(object0);
                return;
            }
            try {
                __monitor_exit(object0);
                return;
            }
            catch(Throwable throwable1) {
                throwable2 = throwable1;
            }
            while(true) {
            label_12:
                __monitor_exit(object0);
                break;
            }
        }
        catch(Throwable throwable0) {
            throwable2 = throwable0;
            goto label_12;
        }
        throw throwable2;
    }

    @Override  // org.chromium.net.CronetEngine
    public void startNetLogToFile(String s, boolean z) {
        Throwable throwable2;
        Object object0 = this.mLock;
        __monitor_enter(object0);
        try {
            this.checkHaveAdapter();
            if(!this.mIsLogging) {
                if(!CronetUrlRequestContextJni.get().startNetLogToFile(this.mUrlRequestContextAdapter, this, s, z)) {
                    throw new RuntimeException("Unable to start NetLog");
                }
                this.mIsLogging = true;
                __monitor_exit(object0);
                return;
            }
            try {
                __monitor_exit(object0);
                return;
            }
            catch(Throwable throwable1) {
                throwable2 = throwable1;
            }
            while(true) {
            label_13:
                __monitor_exit(object0);
                break;
            }
        }
        catch(Throwable throwable0) {
            throwable2 = throwable0;
            goto label_13;
        }
        throw throwable2;
    }

    @Override  // org.chromium.net.CronetEngine
    public void stopNetLog() {
        synchronized(this.mLock) {
            this.checkHaveAdapter();
            if(this.mIsLogging && !this.mIsStoppingNetLog) {
                CronetUrlRequestContextJni.get().stopNetLog(this.mUrlRequestContextAdapter, this);
                this.mIsStoppingNetLog = true;
                this.mStopNetLogCompleted.block();
                this.mStopNetLogCompleted.close();
                synchronized(this.mLock) {
                    this.mIsStoppingNetLog = false;
                    this.mIsLogging = false;
                }
            }
        }
    }

    @CalledByNative
    public void stopNetLogCompleted() {
        this.mStopNetLogCompleted.open();
    }
}

