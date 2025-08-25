package org.chromium.net.impl;

import android.annotation.SuppressLint;
import android.util.Log;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

public final class CronetUploadDataStream extends UploadDataSink {
    interface Natives {
        long attachUploadDataToRequest(CronetUploadDataStream arg1, long arg2, long arg3);

        long createAdapterForTesting(CronetUploadDataStream arg1);

        long createUploadDataStreamForTesting(CronetUploadDataStream arg1, long arg2, long arg3);

        void destroy(long arg1);

        void onReadSucceeded(long arg1, CronetUploadDataStream arg2, int arg3, boolean arg4);

        void onRewindSucceeded(long arg1, CronetUploadDataStream arg2);
    }

    @Retention(RetentionPolicy.SOURCE)
    @interface UserCallback {
        public static final int GET_LENGTH = 2;
        public static final int NOT_IN_CALLBACK = 3;
        public static final int READ = 0;
        public static final int REWIND = 1;

    }

    private static final String TAG = "CronetUploadDataStream";
    private ByteBuffer mByteBuffer;
    private long mByteBufferLimit;
    private final UploadDataProviderWrapper mDataProvider;
    private boolean mDestroyAdapterPostponed;
    private final Executor mExecutor;
    private int mInWhichUserCallback;
    private long mLength;
    private final Object mLock;
    private Runnable mOnDestroyedCallbackForTesting;
    private final Runnable mReadTask;
    private long mRemainingLength;
    private final CronetUrlRequest mRequest;
    private long mUploadDataStreamAdapter;

    public CronetUploadDataStream(UploadDataProvider uploadDataProvider0, Executor executor0, CronetUrlRequest cronetUrlRequest0) {
        this.mReadTask = new Runnable() {
            static final boolean $assertionsDisabled;

            @Override
            public void run() {
                synchronized(CronetUploadDataStream.this.mLock) {
                    if(CronetUploadDataStream.this.mUploadDataStreamAdapter == 0L) {
                        return;
                    }
                    CronetUploadDataStream.g(CronetUploadDataStream.this);
                    if(CronetUploadDataStream.this.mByteBuffer != null) {
                        CronetUploadDataStream.this.mInWhichUserCallback = 0;
                        try {
                            CronetUploadDataStream.this.checkCallingThread();
                            CronetUploadDataStream.this.mDataProvider.read(CronetUploadDataStream.this, CronetUploadDataStream.this.mByteBuffer);
                        }
                        catch(Exception exception0) {
                            CronetUploadDataStream.this.onError(exception0);
                        }
                        return;
                    }
                }
                throw new IllegalStateException("Unexpected readData call. Buffer is null");
            }
        };
        this.mLock = new Object();
        this.mInWhichUserCallback = 3;
        this.mExecutor = executor0;
        this.mDataProvider = new UploadDataProviderWrapper(uploadDataProvider0);
        this.mRequest = cronetUrlRequest0;
    }

    public void attachNativeAdapterToRequest(long v) {
        synchronized(this.mLock) {
            this.mUploadDataStreamAdapter = CronetUploadDataStreamJni.get().attachUploadDataToRequest(this, v, this.mLength);
        }
    }

    private void checkCallingThread() {
        this.mRequest.checkCallingThread();
    }

    private void checkState(int v) {
        if(this.mInWhichUserCallback != v) {
            throw new IllegalStateException("Expected " + v + ", but was " + this.mInWhichUserCallback);
        }
    }

    public long createUploadDataStreamForTesting() {
        synchronized(this.mLock) {
            this.mUploadDataStreamAdapter = CronetUploadDataStreamJni.get().createAdapterForTesting(this);
            long v1 = this.mDataProvider.getLength();
            this.mLength = v1;
            this.mRemainingLength = v1;
        }
        return CronetUploadDataStreamJni.get().createUploadDataStreamForTesting(this, this.mLength, this.mUploadDataStreamAdapter);
    }

    private void destroyAdapter() {
        synchronized(this.mLock) {
            if(this.mInWhichUserCallback == 0) {
                this.mDestroyAdapterPostponed = true;
                return;
            }
            if(this.mUploadDataStreamAdapter == 0L) {
                return;
            }
            CronetUploadDataStreamJni.get().destroy(this.mUploadDataStreamAdapter);
            this.mUploadDataStreamAdapter = 0L;
            Runnable runnable0 = this.mOnDestroyedCallbackForTesting;
            if(runnable0 != null) {
                runnable0.run();
            }
        }
        this.postTaskToExecutor(new Runnable() {
            @Override
            public void run() {
                try {
                    CronetUploadDataStream.this.checkCallingThread();
                    CronetUploadDataStream.this.mDataProvider.close();
                }
                catch(Exception exception0) {
                    Log.e("cr_CronetUploadDataStream", "Exception thrown when closing", exception0);
                }
            }
        });
    }

    private void destroyAdapterIfPostponed() {
        synchronized(this.mLock) {
            if(this.mInWhichUserCallback != 0) {
                if(this.mDestroyAdapterPostponed) {
                    this.destroyAdapter();
                }
                return;
            }
        }
        throw new IllegalStateException("Method should not be called when read has not completed.");
    }

    public static void g(CronetUploadDataStream cronetUploadDataStream0) {
        cronetUploadDataStream0.checkState(3);
    }

    public static String i() [...] // 潜在的解密器

    public void initializeWithRequest() {
        synchronized(this.mLock) {
            this.mInWhichUserCallback = 2;
        }
        try {
            this.mRequest.checkCallingThread();
            long v = this.mDataProvider.getLength();
            this.mLength = v;
            this.mRemainingLength = v;
        }
        catch(Throwable throwable0) {
            this.onError(throwable0);
        }
        synchronized(this.mLock) {
            this.mInWhichUserCallback = 3;
        }
    }

    private void onError(Throwable throwable0) {
        boolean z;
        synchronized(this.mLock) {
            switch(this.mInWhichUserCallback) {
                case 2: {
                    z = true;
                    break;
                }
                case 3: {
                    throw new IllegalStateException("There is no read or rewind or length check in progress.", throwable0);
                }
                default: {
                    z = false;
                    break;
                }
            }
            this.mInWhichUserCallback = 3;
            this.mByteBuffer = null;
            this.destroyAdapterIfPostponed();
        }
        if(z) {
            try {
                this.mDataProvider.close();
            }
            catch(Exception exception0) {
                Log.e("cr_CronetUploadDataStream", "Failure closing data provider", exception0);
            }
        }
        this.mRequest.onUploadException(throwable0);
    }

    @Override  // org.chromium.net.UploadDataSink
    public void onReadError(Exception exception0) {
        synchronized(this.mLock) {
            this.checkState(0);
            this.onError(exception0);
        }
    }

    @Override  // org.chromium.net.UploadDataSink
    @SuppressLint({"DefaultLocale"})
    public void onReadSucceeded(boolean z) {
        synchronized(this.mLock) {
            this.checkState(0);
            if(this.mByteBufferLimit != ((long)this.mByteBuffer.limit())) {
                throw new IllegalStateException("ByteBuffer limit changed");
            }
            if(z && this.mLength >= 0L) {
                throw new IllegalArgumentException("Non-chunked upload can\'t have last chunk");
            }
            int v = this.mByteBuffer.position();
            long v1 = this.mRemainingLength - ((long)v);
            this.mRemainingLength = v1;
            if(v1 < 0L && this.mLength >= 0L) {
                throw new IllegalArgumentException(String.format("Read upload data length %d exceeds expected length %d", ((long)(this.mLength - this.mRemainingLength)), this.mLength));
            }
            ByteBuffer byteBuffer0 = (ByteBuffer)this.mByteBuffer.position(0);
            this.mByteBuffer = null;
            this.mInWhichUserCallback = 3;
            this.destroyAdapterIfPostponed();
            if(this.mUploadDataStreamAdapter != 0L) {
                CronetUploadDataStreamJni.get().onReadSucceeded(this.mUploadDataStreamAdapter, this, v, z);
            }
        }
    }

    @Override  // org.chromium.net.UploadDataSink
    public void onRewindError(Exception exception0) {
        synchronized(this.mLock) {
            this.checkState(1);
            this.onError(exception0);
        }
    }

    @Override  // org.chromium.net.UploadDataSink
    public void onRewindSucceeded() {
        synchronized(this.mLock) {
            this.checkState(1);
            this.mInWhichUserCallback = 3;
            this.mRemainingLength = this.mLength;
            if(this.mUploadDataStreamAdapter == 0L) {
                return;
            }
            CronetUploadDataStreamJni.get().onRewindSucceeded(this.mUploadDataStreamAdapter, this);
        }
    }

    @CalledByNative
    public void onUploadDataStreamDestroyed() {
        this.destroyAdapter();
    }

    public void postTaskToExecutor(Runnable runnable0) {
        try {
            this.mExecutor.execute(runnable0);
        }
        catch(Throwable throwable0) {
            this.mRequest.onUploadException(throwable0);
        }
    }

    @CalledByNative
    public void readData(ByteBuffer byteBuffer0) {
        this.mByteBuffer = byteBuffer0;
        this.mByteBufferLimit = (long)byteBuffer0.limit();
        this.postTaskToExecutor(this.mReadTask);
    }

    @CalledByNative
    public void rewind() {
        this.postTaskToExecutor(new Runnable() {
            @Override
            public void run() {
                synchronized(CronetUploadDataStream.this.mLock) {
                    if(CronetUploadDataStream.this.mUploadDataStreamAdapter == 0L) {
                        return;
                    }
                    CronetUploadDataStream.g(CronetUploadDataStream.this);
                    CronetUploadDataStream.this.mInWhichUserCallback = 1;
                }
                try {
                    CronetUploadDataStream.this.checkCallingThread();
                    CronetUploadDataStream.this.mDataProvider.rewind(CronetUploadDataStream.this);
                }
                catch(Exception exception0) {
                    CronetUploadDataStream.this.onError(exception0);
                }
            }
        });
    }

    public void setOnDestroyedCallbackForTesting(Runnable runnable0) {
        this.mOnDestroyedCallbackForTesting = runnable0;
    }
}

