package org.chromium.net.apihelpers;

import java.nio.ByteBuffer;
import org.chromium.net.CronetException;
import org.chromium.net.UrlRequest.Callback;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

public abstract class ImplicitFlowControlCallback extends Callback {
    private static final int BYTE_BUFFER_CAPACITY = 0x8000;

    public abstract void onBodyChunkRead(UrlResponseInfo arg1, ByteBuffer arg2);

    @Override  // org.chromium.net.UrlRequest$Callback
    public final void onCanceled(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0) {
        this.onCanceled(urlResponseInfo0);
    }

    public abstract void onCanceled(UrlResponseInfo arg1);

    @Override  // org.chromium.net.UrlRequest$Callback
    public final void onFailed(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0, CronetException cronetException0) {
        this.onFailed(urlResponseInfo0, cronetException0);
    }

    public abstract void onFailed(UrlResponseInfo arg1, CronetException arg2);

    @Override  // org.chromium.net.UrlRequest$Callback
    public final void onReadCompleted(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0, ByteBuffer byteBuffer0) {
        ByteBuffer byteBuffer1 = (ByteBuffer)byteBuffer0.flip();
        this.onBodyChunkRead(urlResponseInfo0, byteBuffer0);
        ByteBuffer byteBuffer2 = (ByteBuffer)byteBuffer0.clear();
        urlRequest0.read(byteBuffer0);
    }

    @Override  // org.chromium.net.UrlRequest$Callback
    public final void onRedirectReceived(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0, String s) {
        if(this.shouldFollowRedirect(urlResponseInfo0, s)) {
            urlRequest0.followRedirect();
            return;
        }
        urlRequest0.cancel();
    }

    @Override  // org.chromium.net.UrlRequest$Callback
    public final void onResponseStarted(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0) {
        this.onResponseStarted(urlResponseInfo0);
        urlRequest0.read(ByteBuffer.allocateDirect(0x8000));
    }

    public abstract void onResponseStarted(UrlResponseInfo arg1);

    @Override  // org.chromium.net.UrlRequest$Callback
    public final void onSucceeded(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0) {
        this.onSucceeded(urlResponseInfo0);
    }

    public abstract void onSucceeded(UrlResponseInfo arg1);

    public abstract boolean shouldFollowRedirect(UrlResponseInfo arg1, String arg2);
}

