package org.chromium.net.impl;

import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import org.chromium.net.BidirectionalStream.Callback;
import org.chromium.net.BidirectionalStream;
import org.chromium.net.CronetException;
import org.chromium.net.NetworkQualityRttListener;
import org.chromium.net.NetworkQualityThroughputListener;
import org.chromium.net.RequestFinishedInfo.Listener;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;
import org.chromium.net.UrlRequest.StatusListener;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo.HeaderBlock;
import org.chromium.net.UrlResponseInfo;

public class VersionSafeCallbacks {
    public static final class BidirectionalStreamCallback extends Callback {
        private final Callback mWrappedCallback;

        public BidirectionalStreamCallback(Callback bidirectionalStream$Callback0) {
            this.mWrappedCallback = bidirectionalStream$Callback0;
        }

        @Override  // org.chromium.net.BidirectionalStream$Callback
        public void onCanceled(BidirectionalStream bidirectionalStream0, UrlResponseInfo urlResponseInfo0) {
            this.mWrappedCallback.onCanceled(bidirectionalStream0, urlResponseInfo0);
        }

        @Override  // org.chromium.net.BidirectionalStream$Callback
        public void onFailed(BidirectionalStream bidirectionalStream0, UrlResponseInfo urlResponseInfo0, CronetException cronetException0) {
            this.mWrappedCallback.onFailed(bidirectionalStream0, urlResponseInfo0, cronetException0);
        }

        @Override  // org.chromium.net.BidirectionalStream$Callback
        public void onReadCompleted(BidirectionalStream bidirectionalStream0, UrlResponseInfo urlResponseInfo0, ByteBuffer byteBuffer0, boolean z) {
            this.mWrappedCallback.onReadCompleted(bidirectionalStream0, urlResponseInfo0, byteBuffer0, z);
        }

        @Override  // org.chromium.net.BidirectionalStream$Callback
        public void onResponseHeadersReceived(BidirectionalStream bidirectionalStream0, UrlResponseInfo urlResponseInfo0) {
            this.mWrappedCallback.onResponseHeadersReceived(bidirectionalStream0, urlResponseInfo0);
        }

        @Override  // org.chromium.net.BidirectionalStream$Callback
        public void onResponseTrailersReceived(BidirectionalStream bidirectionalStream0, UrlResponseInfo urlResponseInfo0, HeaderBlock urlResponseInfo$HeaderBlock0) {
            this.mWrappedCallback.onResponseTrailersReceived(bidirectionalStream0, urlResponseInfo0, urlResponseInfo$HeaderBlock0);
        }

        @Override  // org.chromium.net.BidirectionalStream$Callback
        public void onStreamReady(BidirectionalStream bidirectionalStream0) {
            this.mWrappedCallback.onStreamReady(bidirectionalStream0);
        }

        @Override  // org.chromium.net.BidirectionalStream$Callback
        public void onSucceeded(BidirectionalStream bidirectionalStream0, UrlResponseInfo urlResponseInfo0) {
            this.mWrappedCallback.onSucceeded(bidirectionalStream0, urlResponseInfo0);
        }

        @Override  // org.chromium.net.BidirectionalStream$Callback
        public void onWriteCompleted(BidirectionalStream bidirectionalStream0, UrlResponseInfo urlResponseInfo0, ByteBuffer byteBuffer0, boolean z) {
            this.mWrappedCallback.onWriteCompleted(bidirectionalStream0, urlResponseInfo0, byteBuffer0, z);
        }
    }

    public static final class LibraryLoader extends org.chromium.net.CronetEngine.Builder.LibraryLoader {
        private final org.chromium.net.CronetEngine.Builder.LibraryLoader mWrappedLoader;

        public LibraryLoader(org.chromium.net.CronetEngine.Builder.LibraryLoader cronetEngine$Builder$LibraryLoader0) {
            this.mWrappedLoader = cronetEngine$Builder$LibraryLoader0;
        }

        @Override  // org.chromium.net.CronetEngine$Builder$LibraryLoader
        public void loadLibrary(String s) {
            this.mWrappedLoader.loadLibrary(s);
        }
    }

    public static final class NetworkQualityRttListenerWrapper extends NetworkQualityRttListener {
        private final NetworkQualityRttListener mWrappedListener;

        public NetworkQualityRttListenerWrapper(NetworkQualityRttListener networkQualityRttListener0) {
            super(networkQualityRttListener0.getExecutor());
            this.mWrappedListener = networkQualityRttListener0;
        }

        @Override
        public boolean equals(Object object0) {
            return object0 == null || !(object0 instanceof NetworkQualityRttListenerWrapper) ? false : this.mWrappedListener.equals(((NetworkQualityRttListenerWrapper)object0).mWrappedListener);
        }

        @Override  // org.chromium.net.NetworkQualityRttListener
        public Executor getExecutor() {
            return this.mWrappedListener.getExecutor();
        }

        @Override
        public int hashCode() {
            return this.mWrappedListener.hashCode();
        }

        @Override  // org.chromium.net.NetworkQualityRttListener
        public void onRttObservation(int v, long v1, int v2) {
            this.mWrappedListener.onRttObservation(v, v1, v2);
        }
    }

    public static final class NetworkQualityThroughputListenerWrapper extends NetworkQualityThroughputListener {
        private final NetworkQualityThroughputListener mWrappedListener;

        public NetworkQualityThroughputListenerWrapper(NetworkQualityThroughputListener networkQualityThroughputListener0) {
            super(networkQualityThroughputListener0.getExecutor());
            this.mWrappedListener = networkQualityThroughputListener0;
        }

        @Override
        public boolean equals(Object object0) {
            return object0 == null || !(object0 instanceof NetworkQualityThroughputListenerWrapper) ? false : this.mWrappedListener.equals(((NetworkQualityThroughputListenerWrapper)object0).mWrappedListener);
        }

        @Override  // org.chromium.net.NetworkQualityThroughputListener
        public Executor getExecutor() {
            return this.mWrappedListener.getExecutor();
        }

        @Override
        public int hashCode() {
            return this.mWrappedListener.hashCode();
        }

        @Override  // org.chromium.net.NetworkQualityThroughputListener
        public void onThroughputObservation(int v, long v1, int v2) {
            this.mWrappedListener.onThroughputObservation(v, v1, v2);
        }
    }

    public static final class RequestFinishedInfoListener extends Listener {
        private final Listener mWrappedListener;

        public RequestFinishedInfoListener(Listener requestFinishedInfo$Listener0) {
            super(requestFinishedInfo$Listener0.getExecutor());
            this.mWrappedListener = requestFinishedInfo$Listener0;
        }

        @Override  // org.chromium.net.RequestFinishedInfo$Listener
        public Executor getExecutor() {
            return this.mWrappedListener.getExecutor();
        }

        @Override  // org.chromium.net.RequestFinishedInfo$Listener
        public void onRequestFinished(RequestFinishedInfo requestFinishedInfo0) {
            this.mWrappedListener.onRequestFinished(requestFinishedInfo0);
        }
    }

    public static final class UploadDataProviderWrapper extends UploadDataProvider {
        private final UploadDataProvider mWrappedProvider;

        public UploadDataProviderWrapper(UploadDataProvider uploadDataProvider0) {
            this.mWrappedProvider = uploadDataProvider0;
        }

        @Override  // org.chromium.net.UploadDataProvider
        public void close() {
            this.mWrappedProvider.close();
        }

        @Override  // org.chromium.net.UploadDataProvider
        public long getLength() {
            return this.mWrappedProvider.getLength();
        }

        @Override  // org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink0, ByteBuffer byteBuffer0) {
            this.mWrappedProvider.read(uploadDataSink0, byteBuffer0);
        }

        @Override  // org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink0) {
            this.mWrappedProvider.rewind(uploadDataSink0);
        }
    }

    public static final class UrlRequestCallback extends org.chromium.net.UrlRequest.Callback {
        private final org.chromium.net.UrlRequest.Callback mWrappedCallback;

        public UrlRequestCallback(org.chromium.net.UrlRequest.Callback urlRequest$Callback0) {
            this.mWrappedCallback = urlRequest$Callback0;
        }

        @Override  // org.chromium.net.UrlRequest$Callback
        public void onCanceled(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0) {
            this.mWrappedCallback.onCanceled(urlRequest0, urlResponseInfo0);
        }

        @Override  // org.chromium.net.UrlRequest$Callback
        public void onFailed(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0, CronetException cronetException0) {
            this.mWrappedCallback.onFailed(urlRequest0, urlResponseInfo0, cronetException0);
        }

        @Override  // org.chromium.net.UrlRequest$Callback
        public void onReadCompleted(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0, ByteBuffer byteBuffer0) {
            this.mWrappedCallback.onReadCompleted(urlRequest0, urlResponseInfo0, byteBuffer0);
        }

        @Override  // org.chromium.net.UrlRequest$Callback
        public void onRedirectReceived(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0, String s) {
            this.mWrappedCallback.onRedirectReceived(urlRequest0, urlResponseInfo0, s);
        }

        @Override  // org.chromium.net.UrlRequest$Callback
        public void onResponseStarted(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0) {
            this.mWrappedCallback.onResponseStarted(urlRequest0, urlResponseInfo0);
        }

        @Override  // org.chromium.net.UrlRequest$Callback
        public void onSucceeded(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0) {
            this.mWrappedCallback.onSucceeded(urlRequest0, urlResponseInfo0);
        }
    }

    public static final class UrlRequestStatusListener extends StatusListener {
        private final StatusListener mWrappedListener;

        public UrlRequestStatusListener(StatusListener urlRequest$StatusListener0) {
            this.mWrappedListener = urlRequest$StatusListener0;
        }

        @Override  // org.chromium.net.UrlRequest$StatusListener
        public void onStatus(int v) {
            this.mWrappedListener.onStatus(v);
        }
    }

}

