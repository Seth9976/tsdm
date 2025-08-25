package org.chromium.net.apihelpers;

import j..util.Objects;
import org.chromium.net.UrlResponseInfo;

public class CronetResponse {
    private final Object mResponseBody;
    private final UrlResponseInfo mUrlResponseInfo;

    public CronetResponse(UrlResponseInfo urlResponseInfo0, Object object0) {
        this.mUrlResponseInfo = urlResponseInfo0;
        this.mResponseBody = object0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof CronetResponse ? Objects.equals(this.mUrlResponseInfo, ((CronetResponse)object0).mUrlResponseInfo) && Objects.equals(this.mResponseBody, ((CronetResponse)object0).mResponseBody) : false;
    }

    public Object getResponseBody() {
        return this.mResponseBody;
    }

    public UrlResponseInfo getUrlResponseInfo() {
        return this.mUrlResponseInfo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(new Object[]{this.mUrlResponseInfo, this.mResponseBody});
    }
}

