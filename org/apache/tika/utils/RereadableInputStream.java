package org.apache.tika.utils;

import d3.g;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.attribute.FileAttribute;
import org.apache.tika.pipes.pipesiterator.fs.a;

public class RereadableInputStream extends InputStream {
    private static final int DEFAULT_MAX_BYTES_IN_MEMORY = 0x20000000;
    private int bufferHighWaterMark;
    private int bufferPointer;
    private byte[] byteBuffer;
    private final boolean closeOriginalStreamOnClose;
    private boolean closed;
    private InputStream inputStream;
    private final int maxBytesInMemory;
    private final InputStream originalInputStream;
    private boolean readingFromBuffer;
    private File storeFile;
    private OutputStream storeOutputStream;

    public RereadableInputStream(InputStream inputStream0) {
        this(inputStream0, 0x20000000, true);
    }

    public RereadableInputStream(InputStream inputStream0, int v) {
        this(inputStream0, v, true);
    }

    public RereadableInputStream(InputStream inputStream0, int v, boolean z) {
        this.inputStream = inputStream0;
        this.originalInputStream = inputStream0;
        this.maxBytesInMemory = v;
        this.byteBuffer = new byte[v];
        this.closeOriginalStreamOnClose = z;
    }

    public RereadableInputStream(InputStream inputStream0, boolean z) {
        this(inputStream0, 0x20000000, z);
    }

    @Override
    public void close() {
        this.closeStream();
        OutputStream outputStream0 = this.storeOutputStream;
        if(outputStream0 != null) {
            outputStream0.close();
            this.storeOutputStream = null;
        }
        super.close();
        File file0 = this.storeFile;
        if(file0 != null) {
            file0.delete();
        }
        this.closed = true;
    }

    private void closeStream() {
        InputStream inputStream0 = this.inputStream;
        if(this.originalInputStream != inputStream0) {
            inputStream0.close();
        }
        if(this.closeOriginalStreamOnClose) {
            this.originalInputStream.close();
        }
    }

    @Override
    public int read() {
        if(this.closed) {
            throw new IOException("Stream is already closed");
        }
        int v = this.inputStream.read();
        if(v == -1) {
            InputStream inputStream0 = this.inputStream;
            if(inputStream0 != this.originalInputStream) {
                if(this.readingFromBuffer) {
                    this.readingFromBuffer = false;
                    inputStream0.close();
                }
                else {
                    inputStream0.close();
                    this.storeOutputStream = new BufferedOutputStream(new FileOutputStream(this.storeFile, true));
                }
                this.inputStream = this.originalInputStream;
                v = this.originalInputStream.read();
            }
        }
        if(v != -1 && this.inputStream == this.originalInputStream) {
            this.saveByte(v);
        }
        return v;
    }

    public void rewind() {
        if(this.closed) {
            throw new IOException("Stream is already closed");
        }
        OutputStream outputStream0 = this.storeOutputStream;
        if(outputStream0 != null) {
            outputStream0.close();
            this.storeOutputStream = null;
        }
        InputStream inputStream0 = this.inputStream;
        if(inputStream0 != this.originalInputStream) {
            inputStream0.close();
        }
        int v = Math.max(this.bufferPointer, this.bufferHighWaterMark);
        this.bufferHighWaterMark = v;
        this.bufferPointer = v;
        if(v > 0) {
            if(this.byteBuffer != null) {
                this.readingFromBuffer = true;
                g g0 = new g();  // 初始化器: La3/d;-><init>()V
                g0.X(this.byteBuffer);
                int v1 = this.bufferHighWaterMark;
                if(v1 < 0) {
                    throw new IllegalArgumentException("length cannot be negative");
                }
                g0.c = v1;
                this.inputStream = g0.W();
                return;
            }
            this.inputStream = new BufferedInputStream(new FileInputStream(this.storeFile));
            return;
        }
        this.inputStream = this.originalInputStream;
    }

    private void saveByte(int v) {
        byte[] arr_b = this.byteBuffer;
        if(arr_b != null) {
            int v1 = this.bufferPointer;
            if(v1 == this.maxBytesInMemory) {
                this.storeFile = a.d(new FileAttribute[0]).toFile();
                BufferedOutputStream bufferedOutputStream0 = new BufferedOutputStream(new FileOutputStream(this.storeFile));
                this.storeOutputStream = bufferedOutputStream0;
                bufferedOutputStream0.write(this.byteBuffer, 0, this.bufferPointer);
                this.storeOutputStream.write(v);
                this.byteBuffer = null;
                return;
            }
            this.bufferPointer = v1 + 1;
            arr_b[v1] = (byte)v;
            return;
        }
        this.storeOutputStream.write(v);
    }
}

