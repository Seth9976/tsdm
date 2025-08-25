package org.chromium.net.urlconnection;

import java.net.HttpRetryException;
import java.nio.ByteBuffer;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

final class CronetChunkedOutputStream extends CronetOutputStream {
    class UploadDataProviderImpl extends UploadDataProvider {
        private UploadDataProviderImpl() {
        }

        public UploadDataProviderImpl(int v) {
        }

        @Override  // org.chromium.net.UploadDataProvider
        public long getLength() {
            return -1L;
        }

        @Override  // org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink0, ByteBuffer byteBuffer0) {
            if(byteBuffer0.remaining() >= CronetChunkedOutputStream.this.mBuffer.remaining()) {
                byteBuffer0.put(CronetChunkedOutputStream.this.mBuffer);
                ByteBuffer byteBuffer1 = (ByteBuffer)CronetChunkedOutputStream.this.mBuffer.clear();
                uploadDataSink0.onReadSucceeded(CronetChunkedOutputStream.this.mLastChunk);
                if(!CronetChunkedOutputStream.this.mLastChunk) {
                    CronetChunkedOutputStream.this.mMessageLoop.quit();
                }
                return;
            }
            ByteBuffer byteBuffer2 = (ByteBuffer)CronetChunkedOutputStream.this.mBuffer.limit(byteBuffer0.remaining() + CronetChunkedOutputStream.this.mBuffer.position());
            byteBuffer0.put(CronetChunkedOutputStream.this.mBuffer);
            ByteBuffer byteBuffer3 = (ByteBuffer)CronetChunkedOutputStream.this.mBuffer.limit(CronetChunkedOutputStream.this.mBuffer.limit());
            uploadDataSink0.onReadSucceeded(false);
        }

        @Override  // org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink0) {
            uploadDataSink0.onRewindError(new HttpRetryException("Cannot retry streamed Http body", -1));
        }
    }

    private final ByteBuffer mBuffer;
    private final CronetHttpURLConnection mConnection;
    private boolean mLastChunk;
    private final MessageLoop mMessageLoop;
    private final UploadDataProvider mUploadDataProvider;

    public CronetChunkedOutputStream(CronetHttpURLConnection cronetHttpURLConnection0, int v, MessageLoop messageLoop0) {
        this.mUploadDataProvider = new UploadDataProviderImpl(this, 0);
        cronetHttpURLConnection0.getClass();
        if(v <= 0) {
            throw new IllegalArgumentException("chunkLength should be greater than 0");
        }
        this.mBuffer = ByteBuffer.allocate(v);
        this.mConnection = cronetHttpURLConnection0;
        this.mMessageLoop = messageLoop0;
    }

    @Override  // org.chromium.net.urlconnection.CronetOutputStream
    public void checkReceivedEnoughContent() {
    }

    @Override  // org.chromium.net.urlconnection.CronetOutputStream
    public void close() {
        super.close();
        if(!this.mLastChunk) {
            this.mLastChunk = true;
            ByteBuffer byteBuffer0 = (ByteBuffer)this.mBuffer.flip();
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

    private void uploadBufferInternal() {
        this.checkNotClosed();
        ByteBuffer byteBuffer0 = (ByteBuffer)this.mBuffer.flip();
        this.mMessageLoop.loop();
        this.checkNoException();
    }

    @Override
    public void write(int v) {
        this.ensureBufferHasRemaining();
        this.mBuffer.put(((byte)v));
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) {
        this.checkNotClosed();
        if(arr_b.length - v < v1 || v < 0 || v1 < 0) {
            throw new IndexOutOfBoundsException();
        }
        int v2 = v1;
        while(v2 > 0) {
            int v3 = Math.min(v2, this.mBuffer.remaining());
            this.mBuffer.put(arr_b, v + v1 - v2, v3);
            v2 -= v3;
            this.ensureBufferHasRemaining();
        }
    }
}

