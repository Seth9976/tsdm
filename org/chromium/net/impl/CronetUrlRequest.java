package org.chromium.net.impl;

import android.os.Build.VERSION;
import android.util.Log;
import j..time.Duration;
import java.nio.ByteBuffer;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.net.CronetException;
import org.chromium.net.InlineExecutionProhibitedException;
import org.chromium.net.RequestFinishedInfo.Listener;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UrlRequest.Callback;
import org.chromium.net.UrlRequest.StatusListener;

public final class CronetUrlRequest extends UrlRequestBase {
    static final class HeadersList extends ArrayList {
    }

    interface Natives {
        boolean addRequestHeader(long arg1, CronetUrlRequest arg2, String arg3, String arg4);

        long createRequestAdapter(CronetUrlRequest arg1, long arg2, String arg3, int arg4, boolean arg5, boolean arg6, boolean arg7, int arg8, boolean arg9, int arg10, int arg11, long arg12);

        void destroy(long arg1, CronetUrlRequest arg2, boolean arg3);

        void followDeferredRedirect(long arg1, CronetUrlRequest arg2);

        void getStatus(long arg1, CronetUrlRequest arg2, UrlRequestStatusListener arg3);

        boolean readData(long arg1, CronetUrlRequest arg2, ByteBuffer arg3, int arg4, int arg5);

        boolean setHttpMethod(long arg1, CronetUrlRequest arg2, String arg3);

        void start(long arg1, CronetUrlRequest arg2);
    }

    final class OnReadCompletedRunnable implements Runnable {
        ByteBuffer mByteBuffer;

        private OnReadCompletedRunnable() {
        }

        public OnReadCompletedRunnable(int v) {
        }

        @Override
        public void run() {
            CronetUrlRequest.this.checkCallingThread();
            ByteBuffer byteBuffer0 = this.mByteBuffer;
            this.mByteBuffer = null;
            try {
                synchronized(CronetUrlRequest.this.mUrlRequestAdapterLock) {
                    if(CronetUrlRequest.this.isDoneLocked()) {
                        return;
                    }
                    CronetUrlRequest.h(CronetUrlRequest.this);
                }
                CronetUrlRequest.this.mCallback.onReadCompleted(CronetUrlRequest.this, CronetUrlRequest.this.mResponseInfo, byteBuffer0);
            }
            catch(Exception exception0) {
                CronetUrlRequest.this.onCallbackException(exception0);
            }
        }
    }

    static final boolean $assertionsDisabled;
    private final boolean mAllowDirectExecutor;
    private final UrlRequestCallback mCallback;
    private final int mCronetEngineId;
    private final boolean mDisableCache;
    private final boolean mDisableConnectionMigration;
    private CronetException mException;
    private final Executor mExecutor;
    private int mFinishedReason;
    private final int mIdempotency;
    private String mInitialMethod;
    private final String mInitialUrl;
    private final CronetLogger mLogger;
    private CronetMetrics mMetrics;
    private final long mNetworkHandle;
    private Runnable mOnDestroyedCallbackForTesting;
    private OnReadCompletedRunnable mOnReadCompletedTask;
    private final int mPriority;
    private boolean mQuicConnectionMigrationAttempted;
    private boolean mQuicConnectionMigrationSuccessful;
    private final Collection mRequestAnnotations;
    private final CronetUrlRequestContext mRequestContext;
    private final RequestFinishedInfoListener mRequestFinishedListener;
    private final HeadersList mRequestHeaders;
    private UrlResponseInfoImpl mResponseInfo;
    private boolean mStarted;
    private final int mTrafficStatsTag;
    private final boolean mTrafficStatsTagSet;
    private final int mTrafficStatsUid;
    private final boolean mTrafficStatsUidSet;
    private CronetUploadDataStream mUploadDataStream;
    private final List mUrlChain;
    private long mUrlRequestAdapter;
    private final Object mUrlRequestAdapterLock;
    private boolean mWaitingOnRead;
    private boolean mWaitingOnRedirect;

    public CronetUrlRequest(CronetUrlRequestContext cronetUrlRequestContext0, String s, int v, Callback urlRequest$Callback0, Executor executor0, Collection collection0, boolean z, boolean z1, boolean z2, boolean z3, int v1, boolean z4, int v2, Listener requestFinishedInfo$Listener0, int v3, long v4) {
        this.mUrlRequestAdapterLock = new Object();
        ArrayList arrayList0 = new ArrayList();
        this.mUrlChain = arrayList0;
        this.mRequestHeaders = new HeadersList();
        if(s == null) {
            throw new NullPointerException("URL is required");
        }
        if(urlRequest$Callback0 == null) {
            throw new NullPointerException("Listener is required");
        }
        if(executor0 == null) {
            throw new NullPointerException("Executor is required");
        }
        this.mAllowDirectExecutor = z2;
        this.mRequestContext = cronetUrlRequestContext0;
        this.mCronetEngineId = cronetUrlRequestContext0.getCronetEngineId();
        this.mLogger = cronetUrlRequestContext0.getCronetLogger();
        this.mInitialUrl = s;
        arrayList0.add(s);
        this.mPriority = CronetUrlRequest.convertRequestPriority(v);
        this.mCallback = new UrlRequestCallback(urlRequest$Callback0);
        this.mExecutor = executor0;
        this.mRequestAnnotations = collection0;
        this.mDisableCache = z;
        this.mDisableConnectionMigration = z1;
        this.mTrafficStatsTagSet = z3;
        this.mTrafficStatsTag = v1;
        this.mTrafficStatsUidSet = z4;
        this.mTrafficStatsUid = v2;
        this.mRequestFinishedListener = requestFinishedInfo$Listener0 == null ? null : new RequestFinishedInfoListener(requestFinishedInfo$Listener0);
        this.mIdempotency = CronetUrlRequest.convertIdempotency(v3);
        this.mNetworkHandle = v4;
    }

    @Override  // org.chromium.net.impl.UrlRequestBase
    public void addHeader(String s, String s1) {
        this.checkNotStarted();
        if(s == null) {
            throw new NullPointerException("Invalid header name.");
        }
        if(s1 == null) {
            throw new NullPointerException("Invalid header value.");
        }
        AbstractMap.SimpleImmutableEntry abstractMap$SimpleImmutableEntry0 = new AbstractMap.SimpleImmutableEntry(s, s1);
        this.mRequestHeaders.add(abstractMap$SimpleImmutableEntry0);
    }

    private CronetTrafficInfo buildCronetTrafficInfo() {
        long v7;
        long v6;
        long v4;
        long v3;
        int v1;
        boolean z;
        String s;
        Map map0;
        UrlResponseInfoImpl urlResponseInfoImpl0 = this.mResponseInfo;
        if(urlResponseInfoImpl0 == null) {
            map0 = Collections.EMPTY_MAP;
            s = "";
            z = false;
            v1 = 0;
        }
        else {
            map0 = urlResponseInfoImpl0.getAllHeaders();
            s = this.mResponseInfo.getNegotiatedProtocol();
            int v = this.mResponseInfo.getHttpStatusCode();
            z = this.mResponseInfo.wasCached();
            v1 = v;
        }
        long v2 = (long)this.mMetrics.getSentByteCount();
        if(!z || v2 != 0L) {
            v4 = CronetUrlRequest.estimateHeadersSizeInBytes(this.mRequestHeaders);
            v3 = Math.max(0L, v2 - v4);
        }
        else {
            v3 = 0L;
            v4 = 0L;
        }
        long v5 = (long)this.mMetrics.getReceivedByteCount();
        if(!z || v5 != 0L) {
            v7 = CronetUrlRequest.estimateHeadersSizeInBytes(map0);
            v6 = Math.max(0L, v5 - v7);
        }
        else {
            v6 = 0L;
            v7 = 0L;
        }
        Duration duration0 = this.mMetrics.getRequestStart() == null || this.mMetrics.getResponseStart() == null ? Duration.ofSeconds(0L) : Duration.ofMillis(this.mMetrics.getResponseStart().getTime() - this.mMetrics.getRequestStart().getTime());
        return this.mMetrics.getRequestStart() == null || this.mMetrics.getRequestEnd() == null ? new CronetTrafficInfo(v4, v3, v7, v6, v1, duration0, Duration.ofSeconds(0L), s, this.mQuicConnectionMigrationAttempted, this.mQuicConnectionMigrationSuccessful) : new CronetTrafficInfo(v4, v3, v7, v6, v1, duration0, Duration.ofMillis(this.mMetrics.getRequestEnd().getTime() - this.mMetrics.getRequestStart().getTime()), s, this.mQuicConnectionMigrationAttempted, this.mQuicConnectionMigrationSuccessful);
    }

    @Override  // org.chromium.net.UrlRequest
    public void cancel() {
        synchronized(this.mUrlRequestAdapterLock) {
            if(!this.isDoneLocked() && this.mStarted) {
                this.destroyRequestAdapterLocked(2);
            }
        }
    }

    public void checkCallingThread() {
        if(!this.mAllowDirectExecutor && this.mRequestContext.isNetworkThread(Thread.currentThread())) {
            throw new InlineExecutionProhibitedException();
        }
    }

    private void checkNotStarted() {
        synchronized(this.mUrlRequestAdapterLock) {
            if(!this.mStarted && !this.isDoneLocked()) {
                return;
            }
        }
        throw new IllegalStateException("Request is already started.");
    }

    private static int convertIdempotency(int v) {
        return v == 1 || v == 2 ? 1 : 0;
    }

    private static int convertRequestPriority(int v) {
        if(v != 0) {
            switch(v) {
                case 1: {
                    return 2;
                }
                case 2: {
                    return 3;
                }
                default: {
                    return v == 4 ? 5 : 4;
                }
            }
        }
        return 1;
    }

    private void destroyRequestAdapterLocked(int v) {
        this.mFinishedReason = v;
        if(this.mUrlRequestAdapter == 0L) {
            return;
        }
        this.mRequestContext.onRequestDestroyed();
        CronetUrlRequestJni.get().destroy(this.mUrlRequestAdapter, this, v == 2);
        this.mUrlRequestAdapter = 0L;
    }

    public static long estimateHeadersSizeInBytes(Map map0) {
        long v = 0L;
        if(map0 == null) {
            return 0L;
        }
        for(Object object0: map0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            String s = (String)map$Entry0.getKey();
            if(s != null) {
                v += (long)s.length();
            }
            if(map$Entry0.getValue() != null) {
                for(Object object1: ((List)map$Entry0.getValue())) {
                    v += (long)((String)object1).length();
                }
            }
        }
        return v;
    }

    public static long estimateHeadersSizeInBytes(HeadersList cronetUrlRequest$HeadersList0) {
        long v = 0L;
        if(cronetUrlRequest$HeadersList0 == null) {
            return 0L;
        }
        for(Object object0: cronetUrlRequest$HeadersList0) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            String s = (String)map$Entry0.getKey();
            if(s != null) {
                v += (long)s.length();
            }
            if(((String)map$Entry0.getValue()) != null) {
                v += (long)((String)map$Entry0.getValue()).length();
            }
        }
        return v;
    }

    private void failWithException(CronetException cronetException0) {
        synchronized(this.mUrlRequestAdapterLock) {
            if(this.isDoneLocked()) {
                return;
            }
            this.mException = cronetException0;
            this.destroyRequestAdapterLocked(1);
        }
    }

    @Override  // org.chromium.net.UrlRequest
    public void followRedirect() {
        synchronized(this.mUrlRequestAdapterLock) {
            if(this.mWaitingOnRedirect) {
                this.mWaitingOnRedirect = false;
                if(this.isDoneLocked()) {
                    return;
                }
                CronetUrlRequestJni.get().followDeferredRedirect(this.mUrlRequestAdapter, this);
                return;
            }
        }
        throw new IllegalStateException("No redirect to follow.");
    }

    @Override  // org.chromium.net.UrlRequest
    public void getStatus(StatusListener urlRequest$StatusListener0) {
        UrlRequestStatusListener versionSafeCallbacks$UrlRequestStatusListener0 = new UrlRequestStatusListener(urlRequest$StatusListener0);
        synchronized(this.mUrlRequestAdapterLock) {
            if(this.mUrlRequestAdapter != 0L) {
                CronetUrlRequestJni.get().getStatus(this.mUrlRequestAdapter, this, versionSafeCallbacks$UrlRequestStatusListener0);
                return;
            }
        }
        this.postTaskToExecutor(new Runnable() {
            @Override
            public void run() {
                versionSafeCallbacks$UrlRequestStatusListener0.onStatus(-1);
            }
        });
    }

    public long getUrlRequestAdapterForTesting() {
        synchronized(this.mUrlRequestAdapterLock) {
        }
        return this.mUrlRequestAdapter;
    }

    public static void h(CronetUrlRequest cronetUrlRequest0) {
        cronetUrlRequest0.mWaitingOnRead = true;
    }

    public static void i(CronetUrlRequest cronetUrlRequest0) {
        cronetUrlRequest0.mWaitingOnRedirect = true;
    }

    @Override  // org.chromium.net.UrlRequest
    public boolean isDone() {
        synchronized(this.mUrlRequestAdapterLock) {
        }
        return this.isDoneLocked();
    }

    private boolean isDoneLocked() {
        return this.mStarted && this.mUrlRequestAdapter == 0L;
    }

    public static void j(CronetUrlRequest cronetUrlRequest0) {
        cronetUrlRequest0.destroyRequestAdapterLocked(0);
    }

    private int mapUrlRequestErrorToApiErrorCode(int v) {
        switch(v) {
            case 1: {
                return 1;
            }
            case 2: {
                return 2;
            }
            case 3: {
                return 3;
            }
            case 4: {
                return 4;
            }
            case 5: {
                return 5;
            }
            case 6: {
                return 6;
            }
            case 7: {
                return 7;
            }
            case 8: {
                return 8;
            }
            case 9: {
                return 9;
            }
            case 10: {
                return 10;
            }
            case 11: {
                return 11;
            }
            default: {
                Log.e(("cr_" + CronetUrlRequestContext.LOG_TAG), "Unknown error code: " + v);
                return v;
            }
        }
    }

    private void maybeReportMetrics() {
        if(this.mMetrics != null) {
            if(Build.VERSION.SDK_INT >= 26) {
                try {
                    CronetTrafficInfo cronetLogger$CronetTrafficInfo0 = this.buildCronetTrafficInfo();
                    this.mLogger.logCronetTrafficInfo(this.mCronetEngineId, cronetLogger$CronetTrafficInfo0);
                }
                catch(RuntimeException runtimeException0) {
                    Log.e("cr_CronetUrlRequestContext", "Error while trying to log CronetTrafficInfo: ", runtimeException0);
                }
            }
            RequestFinishedInfoImpl requestFinishedInfoImpl0 = new RequestFinishedInfoImpl(this.mInitialUrl, this.mRequestAnnotations, this.mMetrics, this.mFinishedReason, this.mResponseInfo, this.mException);
            this.mRequestContext.reportRequestFinished(requestFinishedInfoImpl0);
            RequestFinishedInfoListener versionSafeCallbacks$RequestFinishedInfoListener0 = this.mRequestFinishedListener;
            if(versionSafeCallbacks$RequestFinishedInfoListener0 != null) {
                try {
                    versionSafeCallbacks$RequestFinishedInfoListener0.getExecutor().execute(new Runnable() {
                        @Override
                        public void run() {
                            CronetUrlRequest.this.mRequestFinishedListener.onRequestFinished(requestFinishedInfoImpl0);
                        }
                    });
                }
                catch(RejectedExecutionException rejectedExecutionException0) {
                    Log.e("cr_CronetUrlRequestContext", "Exception posting task to executor", rejectedExecutionException0);
                }
            }
        }
    }

    private void onCallbackException(Exception exception0) {
        CallbackExceptionImpl callbackExceptionImpl0 = new CallbackExceptionImpl("Exception received from UrlRequest.Callback", exception0);
        Log.e("cr_CronetUrlRequestContext", "Exception in CalledByNative method", exception0);
        this.failWithException(callbackExceptionImpl0);
    }

    @CalledByNative
    private void onCanceled() {
        this.postTaskToExecutor(new Runnable() {
            @Override
            public void run() {
                try {
                    CronetUrlRequest.this.mCallback.onCanceled(CronetUrlRequest.this, CronetUrlRequest.this.mResponseInfo);
                    CronetUrlRequest.this.maybeReportMetrics();
                }
                catch(Exception exception0) {
                    Log.e("cr_CronetUrlRequestContext", "Exception in onCanceled method", exception0);
                }
            }
        });
    }

    @CalledByNative
    private void onError(int v, int v1, int v2, String s, long v3) {
        UrlResponseInfoImpl urlResponseInfoImpl0 = this.mResponseInfo;
        if(urlResponseInfoImpl0 != null) {
            urlResponseInfoImpl0.setReceivedByteCount(v3);
        }
        if(v != 3 && v != 10) {
            this.failWithException(new NetworkExceptionImpl("Exception in CronetUrlRequest: " + s, this.mapUrlRequestErrorToApiErrorCode(v), v1));
            return;
        }
        this.failWithException(new QuicExceptionImpl("Exception in CronetUrlRequest: " + s, v, v1, v2));
    }

    @CalledByNative
    private void onMetricsCollected(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, boolean z, long v13, long v14, boolean z1, boolean z2) {
        synchronized(this.mUrlRequestAdapterLock) {
            if(this.mMetrics == null) {
                this.mMetrics = new CronetMetrics(v, v1, v2, v3, v4, v5, v6, v7, v8, v9, v10, v11, v12, z, v13, v14);
                this.mQuicConnectionMigrationAttempted = z1;
                this.mQuicConnectionMigrationSuccessful = z2;
                return;
            }
        }
        throw new IllegalStateException("Metrics collection should only happen once.");
    }

    @CalledByNative
    private void onNativeAdapterDestroyed() {
        synchronized(this.mUrlRequestAdapterLock) {
            Runnable runnable0 = this.mOnDestroyedCallbackForTesting;
            if(runnable0 != null) {
                runnable0.run();
            }
            if(this.mException == null) {
                return;
            }
        }
        org.chromium.net.impl.CronetUrlRequest.8 cronetUrlRequest$80 = new Runnable() {
            @Override
            public void run() {
                try {
                    CronetUrlRequest.this.mCallback.onFailed(CronetUrlRequest.this, CronetUrlRequest.this.mResponseInfo, CronetUrlRequest.this.mException);
                    CronetUrlRequest.this.maybeReportMetrics();
                }
                catch(Exception exception0) {
                    Log.e("cr_CronetUrlRequestContext", "Exception in onFailed method", exception0);
                }
            }
        };
        try {
            this.mExecutor.execute(cronetUrlRequest$80);
        }
        catch(RejectedExecutionException rejectedExecutionException0) {
            Log.e("cr_CronetUrlRequestContext", "Exception posting task to executor", rejectedExecutionException0);
        }
    }

    @CalledByNative
    private void onReadCompleted(ByteBuffer byteBuffer0, int v, int v1, int v2, long v3) {
        this.mResponseInfo.setReceivedByteCount(v3);
        if(byteBuffer0.position() == v1 && byteBuffer0.limit() == v2) {
            if(this.mOnReadCompletedTask == null) {
                this.mOnReadCompletedTask = new OnReadCompletedRunnable(this, 0);
            }
            ByteBuffer byteBuffer1 = (ByteBuffer)byteBuffer0.position(v1 + v);
            this.mOnReadCompletedTask.mByteBuffer = byteBuffer0;
            this.postTaskToExecutor(this.mOnReadCompletedTask);
            return;
        }
        this.failWithException(new CronetExceptionImpl("ByteBuffer modified externally during read", null));
    }

    @CalledByNative
    private void onRedirectReceived(String s, int v, String s1, String[] arr_s, boolean z, String s2, String s3, long v1) {
        UrlResponseInfoImpl urlResponseInfoImpl0 = this.prepareResponseInfoOnNetworkThread(v, s1, arr_s, z, s2, s3, v1);
        this.mUrlChain.add(s);
        this.postTaskToExecutor(new Runnable() {
            @Override
            public void run() {
                CronetUrlRequest.this.checkCallingThread();
                synchronized(CronetUrlRequest.this.mUrlRequestAdapterLock) {
                    if(CronetUrlRequest.this.isDoneLocked()) {
                        return;
                    }
                    CronetUrlRequest.i(CronetUrlRequest.this);
                }
                try {
                    CronetUrlRequest.this.mCallback.onRedirectReceived(CronetUrlRequest.this, urlResponseInfoImpl0, s);
                }
                catch(Exception exception0) {
                    CronetUrlRequest.this.onCallbackException(exception0);
                }
            }
        });
    }

    @CalledByNative
    private void onResponseStarted(int v, String s, String[] arr_s, boolean z, String s1, String s2, long v1) {
        this.mResponseInfo = this.prepareResponseInfoOnNetworkThread(v, s, arr_s, z, s1, s2, v1);
        this.postTaskToExecutor(new Runnable() {
            @Override
            public void run() {
                CronetUrlRequest.this.checkCallingThread();
                synchronized(CronetUrlRequest.this.mUrlRequestAdapterLock) {
                    if(CronetUrlRequest.this.isDoneLocked()) {
                        return;
                    }
                    CronetUrlRequest.h(CronetUrlRequest.this);
                }
                try {
                    CronetUrlRequest.this.mCallback.onResponseStarted(CronetUrlRequest.this, CronetUrlRequest.this.mResponseInfo);
                }
                catch(Exception exception0) {
                    CronetUrlRequest.this.onCallbackException(exception0);
                }
            }
        });
    }

    @CalledByNative
    private void onStatus(UrlRequestStatusListener versionSafeCallbacks$UrlRequestStatusListener0, int v) {
        this.postTaskToExecutor(new Runnable() {
            @Override
            public void run() {
                int v = UrlRequestBase.convertLoadState(v);
                versionSafeCallbacks$UrlRequestStatusListener0.onStatus(v);
            }
        });
    }

    @CalledByNative
    private void onSucceeded(long v) {
        this.mResponseInfo.setReceivedByteCount(v);
        this.postTaskToExecutor(new Runnable() {
            @Override
            public void run() {
                synchronized(CronetUrlRequest.this.mUrlRequestAdapterLock) {
                    if(CronetUrlRequest.this.isDoneLocked()) {
                        return;
                    }
                    CronetUrlRequest.j(CronetUrlRequest.this);
                }
                try {
                    CronetUrlRequest.this.mCallback.onSucceeded(CronetUrlRequest.this, CronetUrlRequest.this.mResponseInfo);
                    CronetUrlRequest.this.maybeReportMetrics();
                }
                catch(Exception exception0) {
                    Log.e("cr_CronetUrlRequestContext", "Exception in onSucceeded method", exception0);
                }
            }
        });
    }

    public void onUploadException(Throwable throwable0) {
        CallbackExceptionImpl callbackExceptionImpl0 = new CallbackExceptionImpl("Exception received from UploadDataProvider", throwable0);
        Log.e("cr_CronetUrlRequestContext", "Exception in upload method", throwable0);
        this.failWithException(callbackExceptionImpl0);
    }

    private void postTaskToExecutor(Runnable runnable0) {
        try {
            this.mExecutor.execute(runnable0);
        }
        catch(RejectedExecutionException rejectedExecutionException0) {
            Log.e("cr_CronetUrlRequestContext", "Exception posting task to executor", rejectedExecutionException0);
            this.failWithException(new CronetExceptionImpl("Exception posting task to executor", rejectedExecutionException0));
        }
    }

    private UrlResponseInfoImpl prepareResponseInfoOnNetworkThread(int v, String s, String[] arr_s, boolean z, String s1, String s2, long v1) {
        HeadersList cronetUrlRequest$HeadersList0 = new HeadersList();
        for(int v2 = 0; v2 < arr_s.length; v2 += 2) {
            cronetUrlRequest$HeadersList0.add(new AbstractMap.SimpleImmutableEntry(arr_s[v2], arr_s[v2 + 1]));
        }
        return new UrlResponseInfoImpl(new ArrayList(this.mUrlChain), v, s, cronetUrlRequest$HeadersList0, z, s1, s2, v1);
    }

    @Override  // org.chromium.net.UrlRequest
    public void read(ByteBuffer byteBuffer0) {
        Throwable throwable2;
        Preconditions.checkHasRemaining(byteBuffer0);
        Preconditions.checkDirect(byteBuffer0);
        Object object0 = this.mUrlRequestAdapterLock;
        __monitor_enter(object0);
        try {
            if(!this.mWaitingOnRead) {
                throw new IllegalStateException("Unexpected read attempt.");
            }
            this.mWaitingOnRead = false;
            if(!this.isDoneLocked()) {
                if(CronetUrlRequestJni.get().readData(this.mUrlRequestAdapter, this, byteBuffer0, byteBuffer0.position(), byteBuffer0.limit())) {
                    __monitor_exit(object0);
                    return;
                }
                this.mWaitingOnRead = true;
                throw new IllegalArgumentException("Unable to call native read");
            }
            try {
                __monitor_exit(object0);
                return;
            }
            catch(Throwable throwable1) {
                throwable2 = throwable1;
            }
            while(true) {
            label_17:
                __monitor_exit(object0);
                break;
            }
        }
        catch(Throwable throwable0) {
            throwable2 = throwable0;
            goto label_17;
        }
        throw throwable2;
    }

    @Override  // org.chromium.net.impl.UrlRequestBase
    public void setHttpMethod(String s) {
        this.checkNotStarted();
        if(s == null) {
            throw new NullPointerException("Method is required.");
        }
        this.mInitialMethod = s;
    }

    public void setOnDestroyedCallbackForTesting(Runnable runnable0) {
        synchronized(this.mUrlRequestAdapterLock) {
            this.mOnDestroyedCallbackForTesting = runnable0;
        }
    }

    public void setOnDestroyedUploadCallbackForTesting(Runnable runnable0) {
        this.mUploadDataStream.setOnDestroyedCallbackForTesting(runnable0);
    }

    @Override  // org.chromium.net.impl.UrlRequestBase
    public void setUploadDataProvider(UploadDataProvider uploadDataProvider0, Executor executor0) {
        if(uploadDataProvider0 == null) {
            throw new NullPointerException("Invalid UploadDataProvider.");
        }
        if(this.mInitialMethod == null) {
            this.mInitialMethod = "POST";
        }
        this.mUploadDataStream = new CronetUploadDataStream(uploadDataProvider0, executor0, this);
    }

    @Override  // org.chromium.net.UrlRequest
    public void start() {
        Object object0 = this.mUrlRequestAdapterLock;
        __monitor_enter(this.mUrlRequestAdapterLock);
        try {
            this.checkNotStarted();
            try {
                this.mUrlRequestAdapter = CronetUrlRequestJni.get().createRequestAdapter(this, this.mRequestContext.getUrlRequestContextAdapter(), this.mInitialUrl, this.mPriority, this.mDisableCache, this.mDisableConnectionMigration, this.mTrafficStatsTagSet, this.mTrafficStatsTag, this.mTrafficStatsUidSet, this.mTrafficStatsUid, this.mIdempotency, this.mNetworkHandle);
                this.mRequestContext.onRequestStarted();
                if(this.mInitialMethod != null && !CronetUrlRequestJni.get().setHttpMethod(this.mUrlRequestAdapter, this, this.mInitialMethod)) {
                    throw new IllegalArgumentException("Invalid http method " + this.mInitialMethod);
                }
                int v1 = 0;
                for(Object object1: this.mRequestHeaders) {
                    Map.Entry map$Entry0 = (Map.Entry)object1;
                    int v2 = !((String)map$Entry0.getKey()).equalsIgnoreCase("Content-Type") || ((String)map$Entry0.getValue()).isEmpty() ? v1 : 1;
                    if(!CronetUrlRequestJni.get().addRequestHeader(this.mUrlRequestAdapter, this, ((String)map$Entry0.getKey()), ((String)map$Entry0.getValue()))) {
                        throw new IllegalArgumentException("Invalid header " + ((String)map$Entry0.getKey()) + "=" + ((String)map$Entry0.getValue()));
                    }
                    v1 = v2;
                }
                CronetUploadDataStream cronetUploadDataStream0 = this.mUploadDataStream;
                if(cronetUploadDataStream0 != null) {
                    if(v1 == 0) {
                        throw new IllegalArgumentException("Requests with upload data must have a Content-Type.");
                    }
                    this.mStarted = true;
                    cronetUploadDataStream0.postTaskToExecutor(new Runnable() {
                        @Override
                        public void run() {
                            CronetUrlRequest.this.mUploadDataStream.initializeWithRequest();
                            synchronized(CronetUrlRequest.this.mUrlRequestAdapterLock) {
                                if(CronetUrlRequest.this.isDoneLocked()) {
                                    return;
                                }
                                CronetUrlRequest.this.mUploadDataStream.attachNativeAdapterToRequest(CronetUrlRequest.this.mUrlRequestAdapter);
                                CronetUrlRequest.this.startInternalLocked();
                            }
                        }
                    });
                    return;
                }
            }
            catch(RuntimeException runtimeException0) {
                this.destroyRequestAdapterLocked(1);
                throw runtimeException0;
            }
            this.mStarted = true;
            this.startInternalLocked();
        }
        finally {
            __monitor_exit(object0);
        }
    }

    private void startInternalLocked() {
        CronetUrlRequestJni.get().start(this.mUrlRequestAdapter, this);
    }
}

