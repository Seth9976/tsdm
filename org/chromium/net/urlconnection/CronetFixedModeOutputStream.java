package org.chromium.net.urlconnection;

import java.net.HttpRetryException;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

final class CronetFixedModeOutputStream extends CronetOutputStream {
    class UploadDataProviderImpl extends UploadDataProvider {
        private UploadDataProviderImpl() {
        }

        public UploadDataProviderImpl(int v) {
        }

        @Override  // org.chromium.net.UploadDataProvider
        public long getLength() {
            return CronetFixedModeOutputStream.this.mContentLength;
        }

        @Override  // org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink0, ByteBuffer byteBuffer0) {
            if(byteBuffer0.remaining() >= CronetFixedModeOutputStream.this.mBuffer.remaining()) {
                byteBuffer0.put(CronetFixedModeOutputStream.this.mBuffer);
                ByteBuffer byteBuffer1 = (ByteBuffer)CronetFixedModeOutputStream.this.mBuffer.clear();
                uploadDataSink0.onReadSucceeded(false);
                CronetFixedModeOutputStream.this.mMessageLoop.quit();
                return;
            }
            ByteBuffer byteBuffer2 = (ByteBuffer)CronetFixedModeOutputStream.this.mBuffer.limit(byteBuffer0.remaining() + CronetFixedModeOutputStream.this.mBuffer.position());
            byteBuffer0.put(CronetFixedModeOutputStream.this.mBuffer);
            ByteBuffer byteBuffer3 = (ByteBuffer)CronetFixedModeOutputStream.this.mBuffer.limit(CronetFixedModeOutputStream.this.mBuffer.limit());
            uploadDataSink0.onReadSucceeded(false);
        }

        @Override  // org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink0) {
            uploadDataSink0.onRewindError(new HttpRetryException("Cannot retry streamed Http body", -1));
        }
    }

    private final ByteBuffer mBuffer;
    private long mBytesWritten;
    private final CronetHttpURLConnection mConnection;
    private final long mContentLength;
    private final MessageLoop mMessageLoop;
    private final UploadDataProvider mUploadDataProvider;
    private static int sDefaultBufferLength = 0x4000;

    public CronetFixedModeOutputStream(CronetHttpURLConnection cronetHttpURLConnection0, long v, MessageLoop messageLoop0) {
        this.mUploadDataProvider = new UploadDataProviderImpl(this, 0);
        cronetHttpURLConnection0.getClass();
        if(v < 0L) {
            throw new IllegalArgumentException("Content length must be larger than 0 for non-chunked upload.");
        }
        this.mContentLength = v;
        this.mBuffer = ByteBuffer.allocate(((int)Math.min(v, CronetFixedModeOutputStream.sDefaultBufferLength)));
        this.mConnection = cronetHttpURLConnection0;
        this.mMessageLoop = messageLoop0;
        this.mBytesWritten = 0L;
    }

    private void checkNotExceedContentLength(int v) {
        if(this.mBytesWritten + ((long)v) > this.mContentLength) {
            throw new ProtocolException("expected " + (this.mContentLength - this.mBytesWritten) + " bytes but received " + v);
        }
    }

    @Override  // org.chromium.net.urlconnection.CronetOutputStream
    public void checkReceivedEnoughContent() {
        if(this.mBytesWritten < this.mContentLength) {
            throw new ProtocolException("Content received is less than Content-Length.");
        }
    }

    private void ensureBufferHasRemaining() {
        if(!this.mBuffer.hasRemaining()) {
            this.uploadBufferInternal();
        }
    }

    @Override  // org.chromium.net.urlconnection.CronetOutputStream
    public UploadDataProvider getUploadDataProvider() {
        return this.mUploadDataProvider;
    }

    @Override  // org.chromium.net.urlconnection.CronetOutputStream
    public void setConnected() {
    }

    public static void setDefaultBufferLengthForTesting(int v) {
        CronetFixedModeOutputStream.sDefaultBufferLength = v;
    }

    private void uploadBufferInternal() {
        this.checkNotClosed();
        ByteBuffer byteBuffer0 = (ByteBuffer)this.mBuffer.flip();
        this.mMessageLoop.loop();
        this.checkNoException();
    }

    private void uploadIfComplete() {
        if(this.mBytesWritten == this.mContentLength) {
            this.uploadBufferInternal();
        }
    }

    @Override
    public void write(int v) {
        this.checkNotClosed();
        this.checkNotExceedContentLength(1);
        this.ensureBufferHasRemaining();
        this.mBuffer.put(((byte)v));
        ++this.mBytesWritten;
        this.uploadIfComplete();
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) {
        this.checkNotClosed();
        if(arr_b.length - v < v1 || v < 0 || v1 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.checkNotExceedContentLength(v1);
        for(int v2 = v1; v2 > 0; v2 -= v3) {
            this.ensureBufferHasRemaining();
            int v3 = Math.min(v2, this.mBuffer.remaining());
            this.mBuffer.put(arr_b, v + v1 - v2, v3);
        }
        this.mBytesWritten += (long)v1;
        this.uploadIfComplete();
    }
}

