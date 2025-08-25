package org.chromium.net.urlconnection;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

class CronetInputStream extends InputStream {
    private static final int READ_BUFFER_SIZE = 0x8000;
    private ByteBuffer mBuffer;
    private IOException mException;
    private final CronetHttpURLConnection mHttpURLConnection;
    private boolean mResponseDataCompleted;

    public CronetInputStream(CronetHttpURLConnection cronetHttpURLConnection0) {
        this.mHttpURLConnection = cronetHttpURLConnection0;
    }

    @Override
    public int available() {
        if(this.mResponseDataCompleted) {
            IOException iOException0 = this.mException;
            if(iOException0 != null) {
                throw iOException0;
            }
            return 0;
        }
        return this.hasUnreadData() ? this.mBuffer.remaining() : 0;
    }

    private void getMoreDataIfNeeded() {
        if(this.mResponseDataCompleted) {
            IOException iOException0 = this.mException;
            if(iOException0 != null) {
                throw iOException0;
            }
        }
        else if(!this.hasUnreadData()) {
            if(this.mBuffer == null) {
                this.mBuffer = ByteBuffer.allocateDirect(0x8000);
            }
            ByteBuffer byteBuffer0 = (ByteBuffer)this.mBuffer.clear();
            this.mHttpURLConnection.getMoreData(this.mBuffer);
            IOException iOException1 = this.mException;
            if(iOException1 != null) {
                throw iOException1;
            }
            ByteBuffer byteBuffer1 = this.mBuffer;
            if(byteBuffer1 != null) {
                ByteBuffer byteBuffer2 = (ByteBuffer)byteBuffer1.flip();
            }
        }
    }

    private boolean hasUnreadData() {
        return this.mBuffer != null && this.mBuffer.hasRemaining();
    }

    @Override
    public int read() {
        this.getMoreDataIfNeeded();
        return this.hasUnreadData() ? this.mBuffer.get() & 0xFF : -1;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        if(v < 0 || v1 < 0 || v + v1 > arr_b.length) {
            throw new IndexOutOfBoundsException();
        }
        if(v1 == 0) {
            return 0;
        }
        this.getMoreDataIfNeeded();
        if(this.hasUnreadData()) {
            int v2 = Math.min(this.mBuffer.limit() - this.mBuffer.position(), v1);
            this.mBuffer.get(arr_b, v, v2);
            return v2;
        }
        return -1;
    }

    public void setResponseDataCompleted(IOException iOException0) {
        this.mException = iOException0;
        this.mResponseDataCompleted = true;
        this.mBuffer = null;
    }
}

