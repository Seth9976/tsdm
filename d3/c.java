package d3;

import b;
import c3.a;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public abstract class c extends FilterInputStream {
    private final c3.c afterRead;
    private boolean closed;
    private final a exceptionHandler;

    public c(InputStream inputStream0) {
        super(inputStream0);
        this.exceptionHandler = new b(5);
        this.afterRead = c3.c.f;
    }

    public void afterRead(int v) {
        this.afterRead.getClass();
    }

    @Override
    public int available() {
        if(this.in != null && !this.isClosed()) {
            try {
                return this.in.available();
            }
            catch(IOException iOException0) {
                this.handleIOException(iOException0);
            }
        }
        return 0;
    }

    public void beforeRead(int v) {
    }

    public void checkOpen() {
        if(this.isClosed()) {
            throw new IOException("Closed");
        }
    }

    public void handleIOException(IOException iOException0) {
        this.exceptionHandler.accept(iOException0);
    }

    public boolean isClosed() {
        return this.closed;
    }

    @Override
    public void mark(int v) {
        synchronized(this) {
            if(this.in != null) {
                this.in.mark(v);
            }
        }
    }

    @Override
    public boolean markSupported() {
        return this.in != null && this.in.markSupported();
    }

    @Override
    public int read() {
        try {
            int v = 1;
            int v1 = this.in.read();
            if(v1 == -1) {
                v = -1;
            }
            this.afterRead(v);
            return v1;
        }
        catch(IOException iOException0) {
            this.handleIOException(iOException0);
            return -1;
        }
    }

    @Override
    public int read(byte[] arr_b) {
        try {
            int v = this.in.read(arr_b);
            this.afterRead(v);
            return v;
        }
        catch(IOException iOException0) {
            this.handleIOException(iOException0);
            return -1;
        }
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        try {
            int v2 = this.in.read(arr_b, v, v1);
            this.afterRead(v2);
            return v2;
        }
        catch(IOException iOException0) {
            this.handleIOException(iOException0);
            return -1;
        }
    }

    @Override
    public void reset() {
        synchronized(this) {
            try {
                this.in.reset();
            }
            catch(IOException iOException0) {
                this.handleIOException(iOException0);
            }
        }
    }

    public c setReference(InputStream inputStream0) {
        this.in = inputStream0;
        return this;
    }

    @Override
    public long skip(long v) {
        try {
            return this.in.skip(v);
        }
        catch(IOException iOException0) {
            this.handleIOException(iOException0);
            return 0L;
        }
    }

    public InputStream unwrap() {
        return this.in;
    }
}

