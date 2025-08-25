package org.chromium.net.apihelpers;

import java.nio.charset.Charset;
import java.util.List;
import java.util.Map.Entry;
import org.chromium.net.UrlResponseInfo;

public abstract class StringCronetCallback extends InMemoryTransformCronetCallback {
    private static final String CONTENT_TYPE_HEADER_NAME = "Content-Type";

    @Override  // org.chromium.net.apihelpers.InMemoryTransformCronetCallback
    public ImplicitFlowControlCallback addCompletionListener(CronetRequestCompletionListener cronetRequestCompletionListener0) {
        return this.addCompletionListener(cronetRequestCompletionListener0);
    }

    public StringCronetCallback addCompletionListener(CronetRequestCompletionListener cronetRequestCompletionListener0) {
        super.addCompletionListener(cronetRequestCompletionListener0);
        return this;
    }

    private Charset getCharsetFromHeaders(UrlResponseInfo urlResponseInfo0) {
        Map.Entry map$Entry0;
        String s = null;
        for(Object object0: ((List)urlResponseInfo0.getAllHeaders().get("Content-Type"))) {
            ContentTypeParametersParser contentTypeParametersParser0 = new ContentTypeParametersParser(((String)object0));
        label_5:
            if(!contentTypeParametersParser0.hasMore()) {
                continue;
            }
            try {
                map$Entry0 = contentTypeParametersParser0.getNextParameter();
            }
            catch(ContentTypeParametersParserException unused_ex) {
                continue;
            }
            String s1 = (String)map$Entry0.getKey();
            String s2 = (String)map$Entry0.getValue();
            if(s != null && !s2.equalsIgnoreCase(s)) {
                throw new IllegalArgumentException("Multiple charsets provided: " + s2 + " and " + s);
            }
            s = s2;
            goto label_5;
        }
        return s == null ? Charset.defaultCharset() : Charset.forName(s);
    }

    @Override  // org.chromium.net.apihelpers.InMemoryTransformCronetCallback
    public Object transformBodyBytes(UrlResponseInfo urlResponseInfo0, byte[] arr_b) {
        return this.transformBodyBytes(urlResponseInfo0, arr_b);
    }

    public String transformBodyBytes(UrlResponseInfo urlResponseInfo0, byte[] arr_b) {
        return new String(arr_b, this.getCharsetFromHeaders(urlResponseInfo0));
    }
}

