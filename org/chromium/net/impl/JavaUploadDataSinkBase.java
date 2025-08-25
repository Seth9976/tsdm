package org.chromium.net.impl;

import d2.b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

public abstract class JavaUploadDataSinkBase extends UploadDataSink {
    @Retention(RetentionPolicy.SOURCE)
    @interface SinkState {
        public static final int AWAITING_READ_RESULT = 0;
        public static final int AWAITING_REWIND_RESULT = 1;
        public static final int NOT_STARTED = 3;
        public static final int UPLOADING = 2;

    }

    public static final int DEFAULT_UPLOAD_BUFFER_SIZE = 0x2000;
    private ByteBuffer mBuffer;
    private final Executor mExecutor;
    private final AtomicInteger mSinkState;
    private long mTotalBytes;
    private final UploadDataProvider mUploadProvider;
    private final Executor mUserUploadExecutor;
    private long mWrittenBytes;

    public JavaUploadDataSinkBase(Executor executor0, Executor executor1, UploadDataProvider uploadDataProvider0) {
        this.mSinkState = new AtomicInteger(3);
        this.mUserUploadExecutor = new Executor() {
            @Override
            public void execute(Runnable runnable0) {
                try {
                    executor0.execute(runnable0);
                }
                catch(RejectedExecutionException rejectedExecutionException0) {
                    JavaUploadDataSinkBase.this.processUploadError(rejectedExecutionException0);
                }
            }
        };
        this.mExecutor = executor1;
        this.mUploadProvider = uploadDataProvider0;
    }

    private void executeOnUploadExecutor(CheckedRunnable javaUrlRequestUtils$CheckedRunnable0) {
        try {
            Runnable runnable0 = this.getUploadErrorSettingRunnable(javaUrlRequestUtils$CheckedRunnable0);
            this.mUserUploadExecutor.execute(runnable0);
        }
        catch(RejectedExecutionException rejectedExecutionException0) {
            this.processUploadError(rejectedExecutionException0);
        }
    }

    public abstract void finish();

    public abstract Runnable getErrorSettingRunnable(CheckedRunnable arg1);

    public abstract Runnable getUploadErrorSettingRunnable(CheckedRunnable arg1);

    public abstract void initializeRead();

    public abstract void initializeStart(long arg1);

    @Override  // org.chromium.net.UploadDataSink
    public void onReadError(Exception exception0) {
        this.processUploadError(exception0);
    }

    @Override  // org.chromium.net.UploadDataSink
    public void onReadSucceeded(boolean z) {
        if(!this.mSinkState.compareAndSet(0, 2)) {
            throw new IllegalStateException(b.c(this.mSinkState.get(), "onReadSucceeded() called when not awaiting a read result; in state: "));
        }
        Runnable runnable0 = this.getErrorSettingRunnable(new CheckedRunnable() {
            @Override  // org.chromium.net.impl.JavaUrlRequestUtils$CheckedRunnable
            public void run() {
                ByteBuffer byteBuffer0 = (ByteBuffer)JavaUploadDataSinkBase.this.mBuffer.flip();
                if(JavaUploadDataSinkBase.this.mTotalBytes != -1L && JavaUploadDataSinkBase.this.mTotalBytes - JavaUploadDataSinkBase.this.mWrittenBytes < ((long)JavaUploadDataSinkBase.this.mBuffer.remaining())) {
                    IllegalArgumentException illegalArgumentException0 = new IllegalArgumentException(String.format(Locale.getDefault(), "Read upload data length %d exceeds expected length %d", ((long)(JavaUploadDataSinkBase.this.mWrittenBytes + ((long)JavaUploadDataSinkBase.this.mBuffer.remaining()))), JavaUploadDataSinkBase.this.mTotalBytes));
                    JavaUploadDataSinkBase.this.processUploadError(illegalArgumentException0);
                    return;
                }
                long v = JavaUploadDataSinkBase.this.mWrittenBytes + ((long)JavaUploadDataSinkBase.this.processSuccessfulRead(JavaUploadDataSinkBase.this.mBuffer));
                JavaUploadDataSinkBase.this.mWrittenBytes = v;
                if(JavaUploadDataSinkBase.this.mWrittenBytes >= JavaUploadDataSinkBase.this.mTotalBytes && (JavaUploadDataSinkBase.this.mTotalBytes != -1L || z)) {
                    if(JavaUploadDataSinkBase.this.mTotalBytes == -1L) {
                        JavaUploadDataSinkBase.this.finish();
                        return;
                    }
                    if(JavaUploadDataSinkBase.this.mTotalBytes == JavaUploadDataSinkBase.this.mWrittenBytes) {
                        JavaUploadDataSinkBase.this.finish();
                        return;
                    }
                    IllegalArgumentException illegalArgumentException1 = new IllegalArgumentException(String.format(Locale.getDefault(), "Read upload data length %d exceeds expected length %d", JavaUploadDataSinkBase.this.mWrittenBytes, JavaUploadDataSinkBase.this.mTotalBytes));
                    JavaUploadDataSinkBase.this.processUploadError(illegalArgumentException1);
                    return;
                }
                ByteBuffer byteBuffer1 = (ByteBuffer)JavaUploadDataSinkBase.this.mBuffer.clear();
                JavaUploadDataSinkBase.this.mSinkState.set(0);
                org.chromium.net.impl.JavaUploadDataSinkBase.2.1 javaUploadDataSinkBase$2$10 = new CheckedRunnable() {
                    @Override  // org.chromium.net.impl.JavaUrlRequestUtils$CheckedRunnable
                    public void run() {
                        JavaUploadDataSinkBase.this.mUploadProvider.read(JavaUploadDataSinkBase.this, JavaUploadDataSinkBase.this.mBuffer);
                    }
                };
                JavaUploadDataSinkBase.this.executeOnUploadExecutor(javaUploadDataSinkBase$2$10);
            }
        });
        this.mExecutor.execute(runnable0);
    }

    @Override  // org.chromium.net.UploadDataSink
    public void onRewindError(Exception exception0) {
        this.processUploadError(exception0);
    }

    @Override  // org.chromium.net.UploadDataSink
    public void onRewindSucceeded() {
        if(!this.mSinkState.compareAndSet(1, 2)) {
            throw new IllegalStateException(b.c(this.mSinkState.get(), "onRewindSucceeded() called when not awaiting a rewind; in state: "));
        }
        this.startRead();
    }

    public abstract int processSuccessfulRead(ByteBuffer arg1);

    public abstract void processUploadError(Throwable arg1);

    public void start(boolean z) {
        this.executeOnUploadExecutor(new CheckedRunnable() {
            @Override  // org.chromium.net.impl.JavaUrlRequestUtils$CheckedRunnable
            public void run() {
                long v = JavaUploadDataSinkBase.this.mUploadProvider.getLength();
                JavaUploadDataSinkBase.this.mTotalBytes = v;
                if(JavaUploadDataSinkBase.this.mTotalBytes == 0L) {
                    JavaUploadDataSinkBase.this.finish();
                    return;
                }
                if(JavaUploadDataSinkBase.this.mTotalBytes <= 0L || JavaUploadDataSinkBase.this.mTotalBytes >= 0x2000L) {
                    ByteBuffer byteBuffer1 = ByteBuffer.allocateDirect(0x2000);
                    JavaUploadDataSinkBase.this.mBuffer = byteBuffer1;
                }
                else {
                    ByteBuffer byteBuffer0 = ByteBuffer.allocateDirect(((int)JavaUploadDataSinkBase.this.mTotalBytes) + 1);
                    JavaUploadDataSinkBase.this.mBuffer = byteBuffer0;
                }
                JavaUploadDataSinkBase.this.initializeStart(JavaUploadDataSinkBase.this.mTotalBytes);
                if(z) {
                    JavaUploadDataSinkBase.this.startRead();
                    return;
                }
                JavaUploadDataSinkBase.this.mSinkState.set(1);
                JavaUploadDataSinkBase.this.mUploadProvider.rewind(JavaUploadDataSinkBase.this);
            }
        });
    }

    private void startRead() {
        Runnable runnable0 = this.getErrorSettingRunnable(new CheckedRunnable() {
            @Override  // org.chromium.net.impl.JavaUrlRequestUtils$CheckedRunnable
            public void run() {
                JavaUploadDataSinkBase.this.initializeRead();
                JavaUploadDataSinkBase.this.mSinkState.set(0);
                org.chromium.net.impl.JavaUploadDataSinkBase.3.1 javaUploadDataSinkBase$3$10 = new CheckedRunnable() {
                    @Override  // org.chromium.net.impl.JavaUrlRequestUtils$CheckedRunnable
                    public void run() {
                        UploadDataProvider uploadDataProvider0 = JavaUploadDataSinkBase.this.mUploadProvider;
                        ByteBuffer byteBuffer0 = JavaUploadDataSinkBase.this.mBuffer;
                        uploadDataProvider0.read(JavaUploadDataSinkBase.this, byteBuffer0);
                    }
                };
                JavaUploadDataSinkBase.this.executeOnUploadExecutor(javaUploadDataSinkBase$3$10);
            }
        });
        this.mExecutor.execute(runnable0);
    }
}

