package org.chromium.net.apihelpers;

import android.os.ParcelFileDescriptor.AutoCloseInputStream;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

public final class UploadDataProviders {
    static final class ByteBufferUploadProvider extends UploadDataProvider {
        private final ByteBuffer mUploadBuffer;

        private ByteBufferUploadProvider(ByteBuffer byteBuffer0) {
            this.mUploadBuffer = byteBuffer0;
        }

        public ByteBufferUploadProvider(ByteBuffer byteBuffer0, int v) {
            this(byteBuffer0);
        }

        @Override  // org.chromium.net.UploadDataProvider
        public long getLength() {
            return (long)this.mUploadBuffer.limit();
        }

        @Override  // org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink0, ByteBuffer byteBuffer0) {
            if(!byteBuffer0.hasRemaining()) {
                throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
            }
            if(byteBuffer0.remaining() >= this.mUploadBuffer.remaining()) {
                byteBuffer0.put(this.mUploadBuffer);
            }
            else {
                ByteBuffer byteBuffer1 = (ByteBuffer)this.mUploadBuffer.limit(byteBuffer0.remaining() + this.mUploadBuffer.position());
                byteBuffer0.put(this.mUploadBuffer);
                ByteBuffer byteBuffer2 = (ByteBuffer)this.mUploadBuffer.limit(this.mUploadBuffer.limit());
            }
            uploadDataSink0.onReadSucceeded(false);
        }

        @Override  // org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink0) {
            ByteBuffer byteBuffer0 = (ByteBuffer)this.mUploadBuffer.position(0);
            uploadDataSink0.onRewindSucceeded();
        }
    }

    interface FileChannelProvider {
        FileChannel getChannel();
    }

    static final class FileUploadProvider extends UploadDataProvider {
        private volatile FileChannel mChannel;
        private final Object mLock;
        private final FileChannelProvider mProvider;

        private FileUploadProvider(FileChannelProvider uploadDataProviders$FileChannelProvider0) {
            this.mLock = new Object();
            this.mProvider = uploadDataProviders$FileChannelProvider0;
        }

        public FileUploadProvider(FileChannelProvider uploadDataProviders$FileChannelProvider0, int v) {
            this(uploadDataProviders$FileChannelProvider0);
        }

        @Override  // org.chromium.net.UploadDataProvider
        public void close() {
            FileChannel fileChannel0 = this.mChannel;
            if(fileChannel0 != null) {
                fileChannel0.close();
            }
        }

        private FileChannel getChannel() {
            if(this.mChannel == null) {
                Object object0 = this.mLock;
                synchronized(object0) {
                    if(this.mChannel == null) {
                        this.mChannel = this.mProvider.getChannel();
                    }
                }
            }
            return this.mChannel;
        }

        @Override  // org.chromium.net.UploadDataProvider
        public long getLength() {
            return this.getChannel().size();
        }

        @Override  // org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink0, ByteBuffer byteBuffer0) {
            if(!byteBuffer0.hasRemaining()) {
                throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
            }
            FileChannel fileChannel0 = this.getChannel();
            for(int v = 0; v == 0; v = v1) {
                int v1 = fileChannel0.read(byteBuffer0);
                if(v1 == -1) {
                    break;
                }
            }
            uploadDataSink0.onReadSucceeded(false);
        }

        @Override  // org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink0) {
            this.getChannel().position(0L);
            uploadDataSink0.onRewindSucceeded();
        }
    }

    public static UploadDataProvider create(ParcelFileDescriptor parcelFileDescriptor0) {
        return new FileUploadProvider(new FileChannelProvider() {
            @Override  // org.chromium.net.apihelpers.UploadDataProviders$FileChannelProvider
            public FileChannel getChannel() {
                if(parcelFileDescriptor0.getStatSize() != -1L) {
                    return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor0).getChannel();
                }
                parcelFileDescriptor0.close();
                throw new IllegalArgumentException("Not a file: " + parcelFileDescriptor0);
            }
        }, 0);
    }

    public static UploadDataProvider create(File file0) {
        return new FileUploadProvider(new FileChannelProvider() {
            @Override  // org.chromium.net.apihelpers.UploadDataProviders$FileChannelProvider
            public FileChannel getChannel() {
                return new FileInputStream(file0).getChannel();
            }
        }, 0);
    }

    public static UploadDataProvider create(ByteBuffer byteBuffer0) {
        return new ByteBufferUploadProvider(byteBuffer0.slice(), 0);
    }

    public static UploadDataProvider create(byte[] arr_b) {
        return UploadDataProviders.create(arr_b, 0, arr_b.length);
    }

    public static UploadDataProvider create(byte[] arr_b, int v, int v1) {
        return new ByteBufferUploadProvider(ByteBuffer.wrap(arr_b, v, v1).slice(), 0);
    }
}

