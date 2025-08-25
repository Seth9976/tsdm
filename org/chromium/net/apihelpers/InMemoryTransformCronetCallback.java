package org.chromium.net.apihelpers;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.chromium.net.CronetException;
import org.chromium.net.UrlResponseInfo;

public abstract class InMemoryTransformCronetCallback extends ImplicitFlowControlCallback {
    private static final String CONTENT_LENGTH_HEADER_NAME = "Content-Length";
    private static final int MAX_ARRAY_SIZE = 0x7FFFFFF7;
    private final Set mListeners;
    private WritableByteChannel mResponseBodyChannel;
    private ByteArrayOutputStream mResponseBodyStream;

    public InMemoryTransformCronetCallback() {
        this.mListeners = new LinkedHashSet();
    }

    public ImplicitFlowControlCallback addCompletionListener(CronetRequestCompletionListener cronetRequestCompletionListener0) {
        this.mListeners.add(cronetRequestCompletionListener0);
        return this;
    }

    private static long getBodyLength(UrlResponseInfo urlResponseInfo0) {
        List list0 = (List)urlResponseInfo0.getAllHeaders().get("Content-Length");
        if(list0 != null && list0.size() == 1) {
            try {
                return Long.parseLong(((String)list0.get(0)));
            }
            catch(NumberFormatException unused_ex) {
            }
        }
        return -1L;
    }

    @Override  // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    public final void onBodyChunkRead(UrlResponseInfo urlResponseInfo0, ByteBuffer byteBuffer0) {
        this.mResponseBodyChannel.write(byteBuffer0);
    }

    @Override  // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    public final void onCanceled(UrlResponseInfo urlResponseInfo0) {
        for(Object object0: this.mListeners) {
            ((CronetRequestCompletionListener)object0).onCanceled(urlResponseInfo0);
        }
    }

    @Override  // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    public final void onFailed(UrlResponseInfo urlResponseInfo0, CronetException cronetException0) {
        for(Object object0: this.mListeners) {
            ((CronetRequestCompletionListener)object0).onFailed(urlResponseInfo0, cronetException0);
        }
    }

    @Override  // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    public final void onResponseStarted(UrlResponseInfo urlResponseInfo0) {
        long v = InMemoryTransformCronetCallback.getBodyLength(urlResponseInfo0);
        if(v > 0x7FFFFFF7L) {
            throw new IllegalArgumentException("The body is too large and wouldn\'t fit in a byte array!");
        }
        this.mResponseBodyStream = v >= 0L ? new ByteArrayOutputStream(((int)v)) : new ByteArrayOutputStream();
        this.mResponseBodyChannel = Channels.newChannel(this.mResponseBodyStream);
    }

    @Override  // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    public final void onSucceeded(UrlResponseInfo urlResponseInfo0) {
        Object object0 = this.transformBodyBytes(urlResponseInfo0, this.mResponseBodyStream.toByteArray());
        for(Object object1: this.mListeners) {
            ((CronetRequestCompletionListener)object1).onSucceeded(urlResponseInfo0, object0);
        }
    }

    public abstract Object transformBodyBytes(UrlResponseInfo arg1, byte[] arg2);
}

