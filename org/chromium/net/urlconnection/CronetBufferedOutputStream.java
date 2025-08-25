package org.chromium.net.urlconnection;

import java.net.ProtocolException;
import java.nio.ByteBuffer;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

final class CronetBufferedOutputStream extends CronetOutputStream {
    class UploadDataProviderImpl extends UploadDataProvider {
        private UploadDataProviderImpl() {
        }

        public UploadDataProviderImpl(int v) {
        }

        @Override  // org.chromium.net.UploadDataProvider
        public long getLength() {
            if(CronetBufferedOutputStream.this.mInitialContentLength == -1) {
                return CronetBufferedOutputStream.this.mConnected ? ((long)CronetBufferedOutputStream.this.mBuffer.limit()) : ((long)CronetBufferedOutputStream.this.mBuffer.position());
            }
            return (long)CronetBufferedOutputStream.this.mInitialContentLength;
        }

        @Override  // org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink0, ByteBuffer byteBuffer0) {
            int v = byteBuffer0.remaining();
            if(v < CronetBufferedOutputStream.this.mBuffer.remaining()) {
                byteBuffer0.put(CronetBufferedOutputStream.this.mBuffer.array(), CronetBufferedOutputStream.this.mBuffer.position(), v);
                ByteBuffer byteBuffer1 = (ByteBuffer)CronetBufferedOutputStream.this.mBuffer.position(CronetBufferedOutputStream.this.mBuffer.position() + v);
            }
            else {
                byteBuffer0.put(CronetBufferedOutputStream.this.mBuffer);
            }
            uploadDataSink0.onReadSucceeded(false);
        }

        @Override  // org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink0) {
            ByteBuffer byteBuffer0 = (ByteBuffer)CronetBufferedOutputStream.this.mBuffer.position(0);
            uploadDataSink0.onRewindSucceeded();
        }
    }

    private static final int INITIAL_BUFFER_SIZE = 0x4000;
    private ByteBuffer mBuffer;
    private boolean mConnected;
    private final CronetHttpURLConnection mConnection;
    private final int mInitialContentLength;
    private final UploadDataProvider mUploadDataProvider;

    public CronetBufferedOutputStream(CronetHttpURLConnection cronetHttpURLConnection0) {
        this.mUploadDataProvider = new UploadDataProviderImpl(this, 0);
        cronetHttpURLConnection0.getClass();
        this.mConnection = cronetHttpURLConnection0;
        this.mInitialContentLength = -1;
        this.mBuffer = ByteBuffer.allocate(0x4000);
    }

    public CronetBufferedOutputStream(CronetHttpURLConnection cronetHttpURLConnection0, long v) {
        this.mUploadDataProvider = new UploadDataProviderImpl(this, 0);
        if(cronetHttpURLConnection0 == null) {
            throw new NullPointerException("Argument connection cannot be null.");
        }
        if(v > 0x7FFFFFFFL) {
            throw new IllegalArgumentException("Use setFixedLengthStreamingMode() or setChunkedStreamingMode() for requests larger than 2GB.");
        }
        if(v < 0L) {
            throw new IllegalArgumentException("Content length < 0.");
        }
        this.mConnection = cronetHttpURLConnection0;
        this.mInitialContentLength = (int)v;
        this.mBuffer = ByteBuffer.allocate(((int)v));
    }

    @Override  // org.chromium.net.urlconnection.CronetOutputStream
    public void checkReceivedEnoughContent() {
    }

    private void ensureCanWrite(int v) {
        if(this.mInitialContentLength != -1 && this.mBuffer.position() + v > this.mInitialContentLength) {
            throw new ProtocolException("exceeded content-length limit of " + this.mInitialContentLength + " bytes");
        }
        if(this.mConnected) {
            throw new IllegalStateException("Use setFixedLengthStreamingMode() or setChunkedStreamingMode() for writing after connect");
        }
        if(this.mInitialContentLength != -1 || this.mBuffer.limit() - this.mBuffer.position() > v) {
            return;
        }
        ByteBuffer byteBuffer0 = ByteBuffer.allocate(Math.max(this.mBuffer.capacity() * 2, this.mBuffer.capacity() + v));
        ByteBuffer byteBuffer1 = (ByteBuffer)this.mBuffer.flip();
        byteBuffer0.put(this.mBuffer);
        this.mBuffer = byteBuffer0;
    }

    @Override  // org.chromium.net.urlconnection.CronetOutputStream
    public UploadDataProvider getUploadDataProvider() {
        return this.mUploadDataProvider;
    }

    @Override  // org.chromium.net.urlconnection.CronetOutputStream
    public void setConnected() {
        this.mConnected = true;
        if(this.mBuffer.position() < this.mInitialContentLength) {
            throw new ProtocolException("Content received is less than Content-Length");
        }
        ByteBuffer byteBuffer0 = (ByteBuffer)this.mBuffer.flip();
    }

    @Override
    public void write(int v) {
        this.checkNotClosed();
        this.ensureCanWrite(1);
        this.mBuffer.put(((byte)v));
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) {
        this.checkNotClosed();
        this.ensureCanWrite(v1);
        this.mBuffer.put(arr_b, v, v1);
    }
}

