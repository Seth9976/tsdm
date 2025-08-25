package io.flutter.plugins.cronet_http;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import org.chromium.net.CronetException;
import org.chromium.net.UrlRequest.Callback;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;
import z1.i;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u001DB\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001A\u00020\f2\b\u0010\u0007\u001A\u0004\u0018\u00010\u00062\b\u0010\t\u001A\u0004\u0018\u00010\b2\b\u0010\u000B\u001A\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000EJ#\u0010\u000F\u001A\u00020\f2\b\u0010\u0007\u001A\u0004\u0018\u00010\u00062\b\u0010\t\u001A\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000F\u0010\u0010J-\u0010\u0013\u001A\u00020\f2\b\u0010\u0007\u001A\u0004\u0018\u00010\u00062\b\u0010\t\u001A\u0004\u0018\u00010\b2\b\u0010\u0012\u001A\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001A\u00020\f2\b\u0010\u0007\u001A\u0004\u0018\u00010\u00062\b\u0010\t\u001A\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0010J-\u0010\u0018\u001A\u00020\f2\b\u0010\u0007\u001A\u0004\u0018\u00010\u00062\b\u0010\t\u001A\u0004\u0018\u00010\b2\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001A\u001A\u0004\b\u001B\u0010\u001C¨\u0006\u001E"}, d2 = {"Lio/flutter/plugins/cronet_http/UrlRequestCallbackProxy;", "Lorg/chromium/net/UrlRequest$Callback;", "Lio/flutter/plugins/cronet_http/UrlRequestCallbackProxy$UrlRequestCallbackInterface;", "callback", "<init>", "(Lio/flutter/plugins/cronet_http/UrlRequestCallbackProxy$UrlRequestCallbackInterface;)V", "Lorg/chromium/net/UrlRequest;", "request", "Lorg/chromium/net/UrlResponseInfo;", "info", "", "newLocationUrl", "Lm1/m;", "onRedirectReceived", "(Lorg/chromium/net/UrlRequest;Lorg/chromium/net/UrlResponseInfo;Ljava/lang/String;)V", "onResponseStarted", "(Lorg/chromium/net/UrlRequest;Lorg/chromium/net/UrlResponseInfo;)V", "Ljava/nio/ByteBuffer;", "byteBuffer", "onReadCompleted", "(Lorg/chromium/net/UrlRequest;Lorg/chromium/net/UrlResponseInfo;Ljava/nio/ByteBuffer;)V", "onSucceeded", "Lorg/chromium/net/CronetException;", "error", "onFailed", "(Lorg/chromium/net/UrlRequest;Lorg/chromium/net/UrlResponseInfo;Lorg/chromium/net/CronetException;)V", "Lio/flutter/plugins/cronet_http/UrlRequestCallbackProxy$UrlRequestCallbackInterface;", "getCallback", "()Lio/flutter/plugins/cronet_http/UrlRequestCallbackProxy$UrlRequestCallbackInterface;", "UrlRequestCallbackInterface", "cronet_http_release"}, k = 1, mv = {2, 1, 0}, xi = 0x30)
public final class UrlRequestCallbackProxy extends Callback {
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J-\u0010\t\u001A\u00020\b2\b\u0010\u0003\u001A\u0004\u0018\u00010\u00022\b\u0010\u0005\u001A\u0004\u0018\u00010\u00042\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000B\u001A\u00020\b2\b\u0010\u0003\u001A\u0004\u0018\u00010\u00022\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u000B\u0010\fJ-\u0010\u000F\u001A\u00020\b2\b\u0010\u0003\u001A\u0004\u0018\u00010\u00022\b\u0010\u0005\u001A\u0004\u0018\u00010\u00042\b\u0010\u000E\u001A\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u000F\u0010\u0010J#\u0010\u0011\u001A\u00020\b2\b\u0010\u0003\u001A\u0004\u0018\u00010\u00022\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0011\u0010\fJ-\u0010\u0014\u001A\u00020\b2\b\u0010\u0003\u001A\u0004\u0018\u00010\u00022\b\u0010\u0005\u001A\u0004\u0018\u00010\u00042\b\u0010\u0013\u001A\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lio/flutter/plugins/cronet_http/UrlRequestCallbackProxy$UrlRequestCallbackInterface;", "", "Lorg/chromium/net/UrlRequest;", "request", "Lorg/chromium/net/UrlResponseInfo;", "info", "", "newLocationUrl", "Lm1/m;", "onRedirectReceived", "(Lorg/chromium/net/UrlRequest;Lorg/chromium/net/UrlResponseInfo;Ljava/lang/String;)V", "onResponseStarted", "(Lorg/chromium/net/UrlRequest;Lorg/chromium/net/UrlResponseInfo;)V", "Ljava/nio/ByteBuffer;", "byteBuffer", "onReadCompleted", "(Lorg/chromium/net/UrlRequest;Lorg/chromium/net/UrlResponseInfo;Ljava/nio/ByteBuffer;)V", "onSucceeded", "Lorg/chromium/net/CronetException;", "error", "onFailed", "(Lorg/chromium/net/UrlRequest;Lorg/chromium/net/UrlResponseInfo;Lorg/chromium/net/CronetException;)V", "cronet_http_release"}, k = 1, mv = {2, 1, 0}, xi = 0x30)
    public interface UrlRequestCallbackInterface {
        void onFailed(UrlRequest arg1, UrlResponseInfo arg2, CronetException arg3);

        void onReadCompleted(UrlRequest arg1, UrlResponseInfo arg2, ByteBuffer arg3);

        void onRedirectReceived(UrlRequest arg1, UrlResponseInfo arg2, String arg3);

        void onResponseStarted(UrlRequest arg1, UrlResponseInfo arg2);

        void onSucceeded(UrlRequest arg1, UrlResponseInfo arg2);
    }

    private final UrlRequestCallbackInterface callback;

    public UrlRequestCallbackProxy(UrlRequestCallbackInterface urlRequestCallbackProxy$UrlRequestCallbackInterface0) {
        i.e(urlRequestCallbackProxy$UrlRequestCallbackInterface0, "callback");
        super();
        this.callback = urlRequestCallbackProxy$UrlRequestCallbackInterface0;
    }

    public final UrlRequestCallbackInterface getCallback() {
        return this.callback;
    }

    @Override  // org.chromium.net.UrlRequest$Callback
    public void onFailed(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0, CronetException cronetException0) {
        this.callback.onFailed(urlRequest0, urlResponseInfo0, cronetException0);
    }

    @Override  // org.chromium.net.UrlRequest$Callback
    public void onReadCompleted(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0, ByteBuffer byteBuffer0) {
        this.callback.onReadCompleted(urlRequest0, urlResponseInfo0, byteBuffer0);
    }

    @Override  // org.chromium.net.UrlRequest$Callback
    public void onRedirectReceived(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0, String s) {
        this.callback.onRedirectReceived(urlRequest0, urlResponseInfo0, s);
    }

    @Override  // org.chromium.net.UrlRequest$Callback
    public void onResponseStarted(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0) {
        this.callback.onResponseStarted(urlRequest0, urlResponseInfo0);
    }

    @Override  // org.chromium.net.UrlRequest$Callback
    public void onSucceeded(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0) {
        this.callback.onSucceeded(urlRequest0, urlResponseInfo0);
    }
}

