package org.chromium.net.apihelpers;

import org.chromium.net.UrlResponseInfo;

public abstract class ByteArrayCronetCallback extends InMemoryTransformCronetCallback {
    public ByteArrayCronetCallback addCompletionListener(CronetRequestCompletionListener cronetRequestCompletionListener0) {
        super.addCompletionListener(cronetRequestCompletionListener0);
        return this;
    }

    @Override  // org.chromium.net.apihelpers.InMemoryTransformCronetCallback
    public ImplicitFlowControlCallback addCompletionListener(CronetRequestCompletionListener cronetRequestCompletionListener0) {
        return this.addCompletionListener(cronetRequestCompletionListener0);
    }

    @Override  // org.chromium.net.apihelpers.InMemoryTransformCronetCallback
    public Object transformBodyBytes(UrlResponseInfo urlResponseInfo0, byte[] arr_b) {
        return arr_b;
    }

    public final byte[] transformBodyBytes(UrlResponseInfo urlResponseInfo0, byte[] arr_b) [...] // Inlined contents
}

