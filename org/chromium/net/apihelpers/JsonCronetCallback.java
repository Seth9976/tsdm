package org.chromium.net.apihelpers;

import org.chromium.net.UrlResponseInfo;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class JsonCronetCallback extends InMemoryTransformCronetCallback {
    private static final StringCronetCallback STRING_CALLBACK;

    static {
        JsonCronetCallback.STRING_CALLBACK = new StringCronetCallback() {
            @Override  // org.chromium.net.apihelpers.ImplicitFlowControlCallback
            public boolean shouldFollowRedirect(UrlResponseInfo urlResponseInfo0, String s) {
                throw new UnsupportedOperationException();
            }
        };
    }

    @Override  // org.chromium.net.apihelpers.InMemoryTransformCronetCallback
    public ImplicitFlowControlCallback addCompletionListener(CronetRequestCompletionListener cronetRequestCompletionListener0) {
        return this.addCompletionListener(cronetRequestCompletionListener0);
    }

    public JsonCronetCallback addCompletionListener(CronetRequestCompletionListener cronetRequestCompletionListener0) {
        super.addCompletionListener(cronetRequestCompletionListener0);
        return this;
    }

    @Override  // org.chromium.net.apihelpers.InMemoryTransformCronetCallback
    public Object transformBodyBytes(UrlResponseInfo urlResponseInfo0, byte[] arr_b) {
        return this.transformBodyBytes(urlResponseInfo0, arr_b);
    }

    public JSONObject transformBodyBytes(UrlResponseInfo urlResponseInfo0, byte[] arr_b) {
        String s = JsonCronetCallback.STRING_CALLBACK.transformBodyBytes(urlResponseInfo0, arr_b);
        try {
            return new JSONObject(s);
        }
        catch(JSONException jSONException0) {
            throw new IllegalArgumentException("Cannot parse the string as JSON!", jSONException0);
        }
    }
}

