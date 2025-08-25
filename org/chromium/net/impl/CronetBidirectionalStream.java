package org.chromium.net.impl;

import android.util.Log;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.net.BidirectionalStream.Callback;
import org.chromium.net.CronetException;
import org.chromium.net.ExperimentalBidirectionalStream;
import org.chromium.net.RequestFinishedInfo.Metrics;

public class CronetBidirectionalStream extends ExperimentalBidirectionalStream {
    interface Natives {
        long createBidirectionalStream(CronetBidirectionalStream arg1, long arg2, boolean arg3, boolean arg4, int arg5, boolean arg6, int arg7, long arg8);

        void destroy(long arg1, CronetBidirectionalStream arg2, boolean arg3);

        boolean readData(long arg1, CronetBidirectionalStream arg2, ByteBuffer arg3, int arg4, int arg5);

        void sendRequestHeaders(long arg1, CronetBidirectionalStream arg2);

        int start(long arg1, CronetBidirectionalStream arg2, String arg3, int arg4, String arg5, String[] arg6, boolean arg7);

        boolean writevData(long arg1, CronetBidirectionalStream arg2, ByteBuffer[] arg3, int[] arg4, int[] arg5, boolean arg6);
    }

    final class OnReadCompletedRunnable implements Runnable {
        ByteBuffer mByteBuffer;
        boolean mEndOfStream;

        private OnReadCompletedRunnable() {
        }

        public OnReadCompletedRunnable(int v) {
        }

        @Override
        public void run() {
            try {
                boolean z = false;
                ByteBuffer byteBuffer0 = this.mByteBuffer;
                this.mByteBuffer = null;
                Object object0 = CronetBidirectionalStream.this.mNativeStreamLock;
                synchronized(object0) {
                    if(CronetBidirectionalStream.this.isDoneLocked()) {
                        return;
                    }
                    if(this.mEndOfStream) {
                        CronetBidirectionalStream.this.mReadState = 4;
                        if(CronetBidirectionalStream.this.mWriteState == 10) {
                            z = true;
                        }
                    }
                    else {
                        CronetBidirectionalStream.this.mReadState = 2;
                    }
                }
                CronetBidirectionalStream.this.mCallback.onReadCompleted(CronetBidirectionalStream.this, CronetBidirectionalStream.this.mResponseInfo, byteBuffer0, this.mEndOfStream);
                if(z) {
                    CronetBidirectionalStream.this.maybeOnSucceededOnExecutor();
                }
            }
            catch(Exception exception0) {
                CronetBidirectionalStream.this.onCallbackException(exception0);
            }
        }
    }

    final class OnWriteCompletedRunnable implements Runnable {
        private ByteBuffer mByteBuffer;
        private final boolean mEndOfStream;

        public OnWriteCompletedRunnable(ByteBuffer byteBuffer0, boolean z) {
            this.mByteBuffer = byteBuffer0;
            this.mEndOfStream = z;
        }

        @Override
        public void run() {
            try {
                boolean z = false;
                ByteBuffer byteBuffer0 = this.mByteBuffer;
                this.mByteBuffer = null;
                Object object0 = CronetBidirectionalStream.this.mNativeStreamLock;
                synchronized(object0) {
                    if(CronetBidirectionalStream.this.isDoneLocked()) {
                        return;
                    }
                    if(this.mEndOfStream) {
                        CronetBidirectionalStream.this.mWriteState = 10;
                        if(CronetBidirectionalStream.this.mReadState == 4) {
                            z = true;
                        }
                    }
                }
                CronetBidirectionalStream.this.mCallback.onWriteCompleted(CronetBidirectionalStream.this, CronetBidirectionalStream.this.mResponseInfo, byteBuffer0, this.mEndOfStream);
                if(z) {
                    CronetBidirectionalStream.this.maybeOnSucceededOnExecutor();
                }
            }
            catch(Exception exception0) {
                CronetBidirectionalStream.this.onCallbackException(exception0);
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @interface State {
        public static final int CANCELED = 5;
        public static final int ERROR = 6;
        public static final int NOT_STARTED = 0;
        public static final int READING = 3;
        public static final int READING_DONE = 4;
        public static final int STARTED = 1;
        public static final int SUCCESS = 7;
        public static final int WAITING_FOR_FLUSH = 8;
        public static final int WAITING_FOR_READ = 2;
        public static final int WRITING = 9;
        public static final int WRITING_DONE = 10;

    }

    static final boolean $assertionsDisabled;
    private final BidirectionalStreamCallback mCallback;
    private final boolean mDelayRequestHeadersUntilFirstFlush;
    private boolean mEndOfStreamWritten;
    private CronetException mException;
    private final Executor mExecutor;
    private LinkedList mFlushData;
    private final String mInitialMethod;
    private final int mInitialPriority;
    private final String mInitialUrl;
    private Metrics mMetrics;
    private long mNativeStream;
    private final Object mNativeStreamLock;
    private final long mNetworkHandle;
    private Runnable mOnDestroyedCallbackForTesting;
    private OnReadCompletedRunnable mOnReadCompletedTask;
    private LinkedList mPendingData;
    private int mReadState;
    private final Collection mRequestAnnotations;
    private final CronetUrlRequestContext mRequestContext;
    private final String[] mRequestHeaders;
    private boolean mRequestHeadersSent;
    private UrlResponseInfoImpl mResponseInfo;
    private final int mTrafficStatsTag;
    private final boolean mTrafficStatsTagSet;
    private final int mTrafficStatsUid;
    private final boolean mTrafficStatsUidSet;
    private int mWriteState;

    public CronetBidirectionalStream(CronetUrlRequestContext cronetUrlRequestContext0, String s, int v, Callback bidirectionalStream$Callback0, Executor executor0, String s1, List list0, boolean z, Collection collection0, boolean z1, int v1, boolean z2, int v2, long v3) {
        this.mNativeStreamLock = new Object();
        this.mReadState = 0;
        this.mWriteState = 0;
        this.mRequestContext = cronetUrlRequestContext0;
        this.mInitialUrl = s;
        this.mInitialPriority = CronetBidirectionalStream.convertStreamPriority(v);
        this.mCallback = new BidirectionalStreamCallback(bidirectionalStream$Callback0);
        this.mExecutor = executor0;
        this.mInitialMethod = s1;
        this.mRequestHeaders = CronetBidirectionalStream.stringsFromHeaderList(list0);
        this.mDelayRequestHeadersUntilFirstFlush = z;
        this.mPendingData = new LinkedList();
        this.mFlushData = new LinkedList();
        this.mRequestAnnotations = collection0;
        this.mTrafficStatsTagSet = z1;
        this.mTrafficStatsTag = v1;
        this.mTrafficStatsUidSet = z2;
        this.mTrafficStatsUid = v2;
        this.mNetworkHandle = v3;
    }

    @Override  // org.chromium.net.BidirectionalStream
    public void cancel() {
        synchronized(this.mNativeStreamLock) {
            if(!this.isDoneLocked() && this.mReadState != 0) {
                this.mWriteState = 5;
                this.mReadState = 5;
                this.destroyNativeStreamLocked(true);
            }
        }
    }

    private static int convertStreamPriority(int v) {
        switch(v) {
            case 0: {
                return 1;
            }
            case 1: {
                return 2;
            }
            case 2: {
                return 3;
            }
            case 3: {
                return 4;
            }
            case 4: {
                return 5;
            }
            default: {
                throw new IllegalArgumentException("Invalid stream priority.");
            }
        }
    }

    private void destroyNativeStreamLocked(boolean z) {
        Log.i(("cr_" + CronetUrlRequestContext.LOG_TAG), "destroyNativeStreamLocked " + this.toString());
        if(this.mNativeStream != 0L) {
            CronetBidirectionalStreamJni.get().destroy(this.mNativeStream, this, z);
            this.mRequestContext.onRequestDestroyed();
            this.mNativeStream = 0L;
            Runnable runnable0 = this.mOnDestroyedCallbackForTesting;
            if(runnable0 != null) {
                runnable0.run();
            }
        }
    }

    // 去混淆评级： 低(20)
    private static boolean doesMethodAllowWriteData(String s) {
        return !s.equals("GET") && !s.equals("HEAD");
    }

    private void failWithException(CronetException cronetException0) {
        this.postTaskToExecutor(() -> {
            CronetBidirectionalStream.this.mException = this.val$exception;
            synchronized(CronetBidirectionalStream.this.mNativeStreamLock) {
                if(CronetBidirectionalStream.this.isDoneLocked()) {
                    return;
                }
                CronetBidirectionalStream.this.mWriteState = 6;
                CronetBidirectionalStream.this.mReadState = 6;
                CronetBidirectionalStream.this.destroyNativeStreamLocked(false);
            }
            try {
                CronetBidirectionalStream.this.mCallback.onFailed(CronetBidirectionalStream.this, CronetBidirectionalStream.this.mResponseInfo, this.val$exception);
            }
            catch(Exception exception0) {
                Log.e("cr_CronetUrlRequestContext", "Exception notifying of failed request", exception0);
            }
        });

        class org.chromium.net.impl.CronetBidirectionalStream.5 implements Runnable {
            public org.chromium.net.impl.CronetBidirectionalStream.5(CronetException cronetException0) {
            }

            @Override
            public void run() {
                CronetBidirectionalStream.this.failWithExceptionOnExecutor(this.val$exception);
            }
        }

    }

    // 检测为 Lambda 实现
    private void failWithExceptionOnExecutor(CronetException cronetException0) [...]

    @Override  // org.chromium.net.BidirectionalStream
    public void flush() {
        synchronized(this.mNativeStreamLock) {
            if(!this.isDoneLocked() && (this.mWriteState == 8 || this.mWriteState == 9)) {
                if(this.mPendingData.isEmpty() && this.mFlushData.isEmpty()) {
                    if(!this.mRequestHeadersSent) {
                        this.mRequestHeadersSent = true;
                        CronetBidirectionalStreamJni.get().sendRequestHeaders(this.mNativeStream, this);
                        if(!CronetBidirectionalStream.doesMethodAllowWriteData(this.mInitialMethod)) {
                            this.mWriteState = 10;
                        }
                    }
                    return;
                }
                if(!this.mPendingData.isEmpty()) {
                    this.mFlushData.addAll(this.mPendingData);
                    this.mPendingData.clear();
                }
                if(this.mWriteState == 9) {
                    return;
                }
                this.sendFlushDataLocked();
            }
        }
    }

    public List getFlushDataForTesting() {
        synchronized(this.mNativeStreamLock) {
            List list0 = new LinkedList();
            for(Object object1: this.mFlushData) {
                ((LinkedList)list0).add(((ByteBuffer)object1).asReadOnlyBuffer());
            }
            return list0;
        }
    }

    public List getPendingDataForTesting() {
        synchronized(this.mNativeStreamLock) {
            List list0 = new LinkedList();
            for(Object object1: this.mPendingData) {
                ((LinkedList)list0).add(((ByteBuffer)object1).asReadOnlyBuffer());
            }
            return list0;
        }
    }

    private static ArrayList headersListFromStrings(String[] arr_s) {
        ArrayList arrayList0 = new ArrayList(arr_s.length / 2);
        for(int v = 0; v < arr_s.length; v += 2) {
            arrayList0.add(new AbstractMap.SimpleImmutableEntry(arr_s[v], arr_s[v + 1]));
        }
        return arrayList0;
    }

    @Override  // org.chromium.net.BidirectionalStream
    public boolean isDone() {
        synchronized(this.mNativeStreamLock) {
        }
        return this.isDoneLocked();
    }

    private boolean isDoneLocked() {
        return this.mReadState != 0 && this.mNativeStream == 0L;
    }

    private void maybeOnSucceededOnExecutor() {
        synchronized(this.mNativeStreamLock) {
            if(this.isDoneLocked()) {
                return;
            }
            if(this.mWriteState == 10 && this.mReadState == 4) {
                this.mWriteState = 7;
                this.mReadState = 7;
                this.destroyNativeStreamLocked(false);
                try {
                    this.mCallback.onSucceeded(this, this.mResponseInfo);
                }
                catch(Exception exception0) {
                    Log.e("cr_CronetUrlRequestContext", "Exception in onSucceeded method", exception0);
                }
            }
        }
    }

    private void onCallbackException(Exception exception0) {
        CallbackExceptionImpl callbackExceptionImpl0 = new CallbackExceptionImpl("CalledByNative method has thrown an exception", exception0);
        Log.e("cr_CronetUrlRequestContext", "Exception in CalledByNative method", exception0);
        this.failWithExceptionOnExecutor(callbackExceptionImpl0);
    }

    @CalledByNative
    private void onCanceled() {
        this.postTaskToExecutor(new Runnable() {
            @Override
            public void run() {
                try {
                    CronetBidirectionalStream.this.mCallback.onCanceled(CronetBidirectionalStream.this, CronetBidirectionalStream.this.mResponseInfo);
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
            this.failWithException(new BidirectionalStreamNetworkException("Exception in BidirectionalStream: " + s, v, v1));
            return;
        }
        this.failWithException(new QuicExceptionImpl("Exception in BidirectionalStream: " + s, v, v1, v2));
    }

    @CalledByNative
    private void onMetricsCollected(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, boolean z, long v13, long v14) {
        int v17;
        synchronized(this.mNativeStreamLock) {
            if(this.mMetrics == null) {
                CronetMetrics cronetMetrics0 = new CronetMetrics(v, v1, v2, v3, v4, v5, v6, v7, v8, v9, v10, v11, v12, z, v13, v14);
                this.mMetrics = cronetMetrics0;
                int v16 = this.mReadState;
                if(v16 == 7) {
                    v17 = 0;
                }
                else {
                    v17 = v16 == 5 ? 2 : 1;
                }
                RequestFinishedInfoImpl requestFinishedInfoImpl0 = new RequestFinishedInfoImpl(this.mInitialUrl, this.mRequestAnnotations, cronetMetrics0, v17, this.mResponseInfo, this.mException);
                this.mRequestContext.reportRequestFinished(requestFinishedInfoImpl0);
                return;
            }
        }
        throw new IllegalStateException("Metrics collection should only happen once.");
    }

    @CalledByNative
    private void onReadCompleted(ByteBuffer byteBuffer0, int v, int v1, int v2, long v3) {
        this.mResponseInfo.setReceivedByteCount(v3);
        if(byteBuffer0.position() == v1 && byteBuffer0.limit() == v2) {
            if(v >= 0) {
                int v4 = v1 + v;
                if(v4 <= v2) {
                    ByteBuffer byteBuffer1 = (ByteBuffer)byteBuffer0.position(v4);
                    this.mOnReadCompletedTask.mByteBuffer = byteBuffer0;
                    this.mOnReadCompletedTask.mEndOfStream = v == 0;
                    this.postTaskToExecutor(this.mOnReadCompletedTask);
                    return;
                }
            }
            this.failWithException(new CronetExceptionImpl("Invalid number of bytes read", null));
            return;
        }
        this.failWithException(new CronetExceptionImpl("ByteBuffer modified externally during read", null));
    }

    @CalledByNative
    private void onResponseHeadersReceived(int v, String s, String[] arr_s, long v1) {
        UrlResponseInfoImpl urlResponseInfoImpl0;
        try {
            urlResponseInfoImpl0 = this.prepareResponseInfoOnNetworkThread(v, s, arr_s, v1);
        }
        catch(Exception unused_ex) {
            this.failWithException(new CronetExceptionImpl("Cannot prepare ResponseInfo", null));
            return;
        }
        this.mResponseInfo = urlResponseInfoImpl0;
        this.postTaskToExecutor(new Runnable() {
            @Override
            public void run() {
                synchronized(CronetBidirectionalStream.this.mNativeStreamLock) {
                    if(CronetBidirectionalStream.this.isDoneLocked()) {
                        return;
                    }
                    CronetBidirectionalStream.this.mReadState = 2;
                }
                try {
                    CronetBidirectionalStream.this.mCallback.onResponseHeadersReceived(CronetBidirectionalStream.this, CronetBidirectionalStream.this.mResponseInfo);
                }
                catch(Exception exception0) {
                    CronetBidirectionalStream.this.onCallbackException(exception0);
                }
            }
        });
    }

    @CalledByNative
    private void onResponseTrailersReceived(String[] arr_s) {
        this.postTaskToExecutor(new Runnable() {
            @Override
            public void run() {
                synchronized(CronetBidirectionalStream.this.mNativeStreamLock) {
                    if(CronetBidirectionalStream.this.isDoneLocked()) {
                        return;
                    }
                }
                try {
                    CronetBidirectionalStream.this.mCallback.onResponseTrailersReceived(CronetBidirectionalStream.this, CronetBidirectionalStream.this.mResponseInfo, new HeaderBlockImpl(CronetBidirectionalStream.headersListFromStrings(arr_s)));
                }
                catch(Exception exception0) {
                    CronetBidirectionalStream.this.onCallbackException(exception0);
                }
            }
        });
    }

    @CalledByNative
    private void onStreamReady(boolean z) {
        this.postTaskToExecutor(new Runnable() {
            @Override
            public void run() {
                synchronized(CronetBidirectionalStream.this.mNativeStreamLock) {
                    if(CronetBidirectionalStream.this.isDoneLocked()) {
                        return;
                    }
                    CronetBidirectionalStream.this.mRequestHeadersSent = z;
                    CronetBidirectionalStream.this.mReadState = 2;
                    CronetBidirectionalStream.this.mWriteState = CronetBidirectionalStream.doesMethodAllowWriteData(CronetBidirectionalStream.this.mInitialMethod) || !CronetBidirectionalStream.this.mRequestHeadersSent ? 8 : 10;
                }
                try {
                    CronetBidirectionalStream.this.mCallback.onStreamReady(CronetBidirectionalStream.this);
                }
                catch(Exception exception0) {
                    CronetBidirectionalStream.this.onCallbackException(exception0);
                }
            }
        });
    }

    @CalledByNative
    private void onWritevCompleted(ByteBuffer[] arr_byteBuffer, int[] arr_v, int[] arr_v1, boolean z) {
        synchronized(this.mNativeStreamLock) {
            if(this.isDoneLocked()) {
                return;
            }
            this.mWriteState = 8;
            if(!this.mFlushData.isEmpty()) {
                this.sendFlushDataLocked();
            }
        }
        int v1 = 0;
        while(v1 < arr_byteBuffer.length) {
            ByteBuffer byteBuffer0 = arr_byteBuffer[v1];
            if(byteBuffer0.position() == arr_v[v1] && byteBuffer0.limit() == arr_v1[v1]) {
                boolean z1 = true;
                ByteBuffer byteBuffer1 = (ByteBuffer)byteBuffer0.position(byteBuffer0.limit());
                if(!z || v1 != arr_byteBuffer.length - 1) {
                    z1 = false;
                }
                this.postTaskToExecutor(new OnWriteCompletedRunnable(this, byteBuffer0, z1));
                ++v1;
            }
            else {
                this.failWithException(new CronetExceptionImpl("ByteBuffer modified externally during write", null));
                if(true) {
                    break;
                }
            }
        }
    }

    private void postTaskToExecutor(Runnable runnable0) {
        try {
            this.mExecutor.execute(runnable0);
        }
        catch(RejectedExecutionException rejectedExecutionException0) {
            Log.e("cr_CronetUrlRequestContext", "Exception posting task to executor", rejectedExecutionException0);
            synchronized(this.mNativeStreamLock) {
                this.mWriteState = 6;
                this.mReadState = 6;
                this.destroyNativeStreamLocked(false);
            }
        }
    }

    private UrlResponseInfoImpl prepareResponseInfoOnNetworkThread(int v, String s, String[] arr_s, long v1) {
        return new UrlResponseInfoImpl(Arrays.asList(new String[]{this.mInitialUrl}), v, "", CronetBidirectionalStream.headersListFromStrings(arr_s), false, s, null, v1);
    }

    @Override  // org.chromium.net.BidirectionalStream
    public void read(ByteBuffer byteBuffer0) {
        Throwable throwable2;
        Object object0 = this.mNativeStreamLock;
        __monitor_enter(object0);
        try {
            Preconditions.checkHasRemaining(byteBuffer0);
            Preconditions.checkDirect(byteBuffer0);
            if(this.mReadState != 2) {
                throw new IllegalStateException("Unexpected read attempt.");
            }
            if(this.isDoneLocked()) {
                goto label_7;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            goto label_22;
        }
        try {
        label_7:
            __monitor_exit(object0);
            return;
        label_9:
            if(this.mOnReadCompletedTask == null) {
                this.mOnReadCompletedTask = new OnReadCompletedRunnable(this, 0);
            }
        }
        catch(Throwable throwable1) {
            throwable2 = throwable1;
            goto label_23;
        }
        try {
            this.mReadState = 3;
            if(CronetBidirectionalStreamJni.get().readData(this.mNativeStream, this, byteBuffer0, byteBuffer0.position(), byteBuffer0.limit())) {
                __monitor_exit(object0);
                return;
            }
            this.mReadState = 2;
            throw new IllegalArgumentException("Unable to call native read");
        label_22:
            throwable2 = throwable0;
        label_23:
            __monitor_exit(object0);
        }
        catch(Throwable throwable0) {
            goto label_22;
        }
        throw throwable2;
    }

    private void sendFlushDataLocked() {
        int v = this.mFlushData.size();
        ByteBuffer[] arr_byteBuffer = new ByteBuffer[v];
        int[] arr_v = new int[v];
        int[] arr_v1 = new int[v];
        for(int v1 = 0; v1 < v; ++v1) {
            ByteBuffer byteBuffer0 = (ByteBuffer)this.mFlushData.poll();
            arr_byteBuffer[v1] = byteBuffer0;
            arr_v[v1] = byteBuffer0.position();
            arr_v1[v1] = byteBuffer0.limit();
        }
        this.mWriteState = 9;
        this.mRequestHeadersSent = true;
        if(CronetBidirectionalStreamJni.get().writevData(this.mNativeStream, this, arr_byteBuffer, arr_v, arr_v1, this.mEndOfStreamWritten && this.mPendingData.isEmpty())) {
            return;
        }
        this.mWriteState = 8;
        throw new IllegalArgumentException("Unable to call native writev.");
    }

    public void setOnDestroyedCallbackForTesting(Runnable runnable0) {
        this.mOnDestroyedCallbackForTesting = runnable0;
    }

    @Override  // org.chromium.net.BidirectionalStream
    public void start() {
        synchronized(this.mNativeStreamLock) {
            if(this.mReadState == 0) {
                try {
                    this.mNativeStream = CronetBidirectionalStreamJni.get().createBidirectionalStream(this, this.mRequestContext.getUrlRequestContextAdapter(), !this.mDelayRequestHeadersUntilFirstFlush, this.mTrafficStatsTagSet, this.mTrafficStatsTag, this.mTrafficStatsUidSet, this.mTrafficStatsUid, this.mNetworkHandle);
                    this.mRequestContext.onRequestStarted();
                    int v1 = CronetBidirectionalStreamJni.get().start(this.mNativeStream, this, this.mInitialUrl, this.mInitialPriority, this.mInitialMethod, this.mRequestHeaders, !CronetBidirectionalStream.doesMethodAllowWriteData(this.mInitialMethod));
                    if(v1 == -1) {
                        throw new IllegalArgumentException("Invalid http method " + this.mInitialMethod);
                    }
                    if(v1 > 0) {
                        throw new IllegalArgumentException("Invalid header " + this.mRequestHeaders[v1 - 1] + "=" + this.mRequestHeaders[v1]);
                    }
                    this.mWriteState = 1;
                    this.mReadState = 1;
                }
                catch(RuntimeException runtimeException0) {
                    this.destroyNativeStreamLocked(false);
                    throw runtimeException0;
                }
                return;
            }
        }
        throw new IllegalStateException("Stream is already started.");
    }

    private static String[] stringsFromHeaderList(List list0) {
        String[] arr_s = new String[list0.size() * 2];
        int v = 0;
        for(Object object0: list0) {
            int v1 = v + 1;
            arr_s[v] = (String)((Map.Entry)object0).getKey();
            v += 2;
            arr_s[v1] = (String)((Map.Entry)object0).getValue();
        }
        return arr_s;
    }

    @Override  // org.chromium.net.BidirectionalStream
    public void write(ByteBuffer byteBuffer0, boolean z) {
        synchronized(this.mNativeStreamLock) {
            Preconditions.checkDirect(byteBuffer0);
            if(!byteBuffer0.hasRemaining() && !z) {
                throw new IllegalArgumentException("Empty buffer before end of stream.");
            }
            if(!this.mEndOfStreamWritten) {
                if(this.isDoneLocked()) {
                    return;
                }
                this.mPendingData.add(byteBuffer0);
                if(z) {
                    this.mEndOfStreamWritten = true;
                }
                return;
            }
        }
        throw new IllegalArgumentException("Write after writing end of stream.");
    }
}

