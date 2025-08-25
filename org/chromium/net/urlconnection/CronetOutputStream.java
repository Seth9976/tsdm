package org.chromium.net.urlconnection;

import java.io.IOException;
import java.io.OutputStream;
import org.chromium.net.UploadDataProvider;

abstract class CronetOutputStream extends OutputStream {
    private boolean mClosed;
    private IOException mException;
    private boolean mRequestCompleted;

    public void checkNoException() {
        IOException iOException0 = this.mException;
        if(iOException0 != null) {
            throw iOException0;
        }
    }

    public void checkNotClosed() {
        if(!this.mRequestCompleted) {
            if(this.mClosed) {
                throw new IOException("Stream has been closed.");
            }
            return;
        }
        this.checkNoException();
        throw new IOException("Writing after request completed.");
    }

    public abstract void checkReceivedEnoughContent();

    @Override
    public void close() {
        this.mClosed = true;
    }

    public abstract UploadDataProvider getUploadDataProvider();

    public abstract void setConnected();

    public void setRequestCompleted(IOException iOException0) {
        this.mException = iOException0;
        this.mRequestCompleted = true;
    }
}

