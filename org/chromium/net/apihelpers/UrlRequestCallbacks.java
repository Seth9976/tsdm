package org.chromium.net.apihelpers;

import E.c;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import org.chromium.net.CronetException;
import org.chromium.net.UrlResponseInfo;

public class UrlRequestCallbacks {
    public static class CallbackAndResponseFuturePair {
        private final InMemoryTransformCronetCallback mCallback;
        private final Future mFuture;

        public CallbackAndResponseFuturePair(Future future0, InMemoryTransformCronetCallback inMemoryTransformCronetCallback0) {
            this.mFuture = future0;
            this.mCallback = inMemoryTransformCronetCallback0;
        }

        public InMemoryTransformCronetCallback getCallback() {
            return this.mCallback;
        }

        public Future getFuture() {
            return this.mFuture;
        }
    }

    private static Future addResponseFutureListener(InMemoryTransformCronetCallback inMemoryTransformCronetCallback0) {
        Future future0 = c.n();
        inMemoryTransformCronetCallback0.addCompletionListener(new CronetRequestCompletionListener() {
            @Override  // org.chromium.net.apihelpers.CronetRequestCompletionListener
            public void onCanceled(UrlResponseInfo urlResponseInfo0) {
                org.chromium.net.apihelpers.UrlRequestCallbacks.4.1 urlRequestCallbacks$4$10 = new CronetException("The request was canceled!", null) {
                };
                ((CompletableFuture)future0).completeExceptionally(urlRequestCallbacks$4$10);
            }

            @Override  // org.chromium.net.apihelpers.CronetRequestCompletionListener
            public void onFailed(UrlResponseInfo urlResponseInfo0, CronetException cronetException0) {
                ((CompletableFuture)future0).completeExceptionally(cronetException0);
            }

            @Override  // org.chromium.net.apihelpers.CronetRequestCompletionListener
            public void onSucceeded(UrlResponseInfo urlResponseInfo0, Object object0) {
                CronetResponse cronetResponse0 = new CronetResponse(urlResponseInfo0, object0);
                ((CompletableFuture)future0).complete(cronetResponse0);
            }
        });
        return future0;
    }

    public static ByteArrayCronetCallback forByteArrayBody(RedirectHandler redirectHandler0, CronetRequestCompletionListener cronetRequestCompletionListener0) {
        return UrlRequestCallbacks.newByteArrayCallback(redirectHandler0).addCompletionListener(cronetRequestCompletionListener0);
    }

    public static CallbackAndResponseFuturePair forByteArrayBody(RedirectHandler redirectHandler0) {
        ByteArrayCronetCallback byteArrayCronetCallback0 = UrlRequestCallbacks.newByteArrayCallback(redirectHandler0);
        return new CallbackAndResponseFuturePair(UrlRequestCallbacks.addResponseFutureListener(byteArrayCronetCallback0), byteArrayCronetCallback0);
    }

    public static JsonCronetCallback forJsonBody(RedirectHandler redirectHandler0, CronetRequestCompletionListener cronetRequestCompletionListener0) {
        return UrlRequestCallbacks.newJsonCallback(redirectHandler0).addCompletionListener(cronetRequestCompletionListener0);
    }

    public static CallbackAndResponseFuturePair forJsonBody(RedirectHandler redirectHandler0) {
        JsonCronetCallback jsonCronetCallback0 = UrlRequestCallbacks.newJsonCallback(redirectHandler0);
        return new CallbackAndResponseFuturePair(UrlRequestCallbacks.addResponseFutureListener(jsonCronetCallback0), jsonCronetCallback0);
    }

    public static StringCronetCallback forStringBody(RedirectHandler redirectHandler0, CronetRequestCompletionListener cronetRequestCompletionListener0) {
        return UrlRequestCallbacks.newStringCallback(redirectHandler0).addCompletionListener(cronetRequestCompletionListener0);
    }

    public static CallbackAndResponseFuturePair forStringBody(RedirectHandler redirectHandler0) {
        StringCronetCallback stringCronetCallback0 = UrlRequestCallbacks.newStringCallback(redirectHandler0);
        return new CallbackAndResponseFuturePair(UrlRequestCallbacks.addResponseFutureListener(stringCronetCallback0), stringCronetCallback0);
    }

    private static ByteArrayCronetCallback newByteArrayCallback(RedirectHandler redirectHandler0) {
        return new ByteArrayCronetCallback() {
            @Override  // org.chromium.net.apihelpers.ImplicitFlowControlCallback
            public boolean shouldFollowRedirect(UrlResponseInfo urlResponseInfo0, String s) {
                return redirectHandler0.shouldFollowRedirect(urlResponseInfo0, s);
            }
        };
    }

    private static JsonCronetCallback newJsonCallback(RedirectHandler redirectHandler0) {
        return new JsonCronetCallback() {
            @Override  // org.chromium.net.apihelpers.ImplicitFlowControlCallback
            public boolean shouldFollowRedirect(UrlResponseInfo urlResponseInfo0, String s) {
                return redirectHandler0.shouldFollowRedirect(urlResponseInfo0, s);
            }
        };
    }

    private static StringCronetCallback newStringCallback(RedirectHandler redirectHandler0) {
        return new StringCronetCallback() {
            @Override  // org.chromium.net.apihelpers.ImplicitFlowControlCallback
            public boolean shouldFollowRedirect(UrlResponseInfo urlResponseInfo0, String s) {
                return redirectHandler0.shouldFollowRedirect(urlResponseInfo0, s);
            }
        };
    }
}

