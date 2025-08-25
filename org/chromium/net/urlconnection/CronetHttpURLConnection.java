package org.chromium.net.urlconnection;

import android.net.TrafficStats;
import android.os.Build.VERSION;
import android.util.Log;
import android.util.Pair;
import j..util.DesugarCollections;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.TreeMap;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetException;
import org.chromium.net.ExperimentalUrlRequest.Builder;
import org.chromium.net.ExperimentalUrlRequest;
import org.chromium.net.UrlRequest.Callback;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

public class CronetHttpURLConnection extends HttpURLConnection {
    class CronetUrlRequestCallback extends Callback {
        @Override  // org.chromium.net.UrlRequest$Callback
        public void onCanceled(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0) {
            CronetHttpURLConnection.this.mResponseInfo = urlResponseInfo0;
            this.setResponseDataCompleted(new IOException("disconnect() called"));
        }

        @Override  // org.chromium.net.UrlRequest$Callback
        public void onFailed(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0, CronetException cronetException0) {
            if(cronetException0 == null) {
                throw new IllegalStateException("Exception cannot be null in onFailed.");
            }
            CronetHttpURLConnection.this.mResponseInfo = urlResponseInfo0;
            this.setResponseDataCompleted(cronetException0);
        }

        @Override  // org.chromium.net.UrlRequest$Callback
        public void onReadCompleted(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0, ByteBuffer byteBuffer0) {
            CronetHttpURLConnection.this.mResponseInfo = urlResponseInfo0;
            CronetHttpURLConnection.this.mMessageLoop.quit();
        }

        @Override  // org.chromium.net.UrlRequest$Callback
        public void onRedirectReceived(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0, String s) {
            CronetHttpURLConnection.g(CronetHttpURLConnection.this);
            try {
                URL uRL0 = new URL(s);
                boolean z = uRL0.getProtocol().equals(CronetHttpURLConnection.this.url.getProtocol());
                if(CronetHttpURLConnection.this.instanceFollowRedirects) {
                    CronetHttpURLConnection.this.url = uRL0;
                }
                if(CronetHttpURLConnection.this.instanceFollowRedirects && z) {
                    CronetHttpURLConnection.this.mRequest.followRedirect();
                    return;
                }
            }
            catch(MalformedURLException unused_ex) {
            }
            CronetHttpURLConnection.this.mResponseInfo = urlResponseInfo0;
            CronetHttpURLConnection.this.mRequest.cancel();
            this.setResponseDataCompleted(null);
        }

        @Override  // org.chromium.net.UrlRequest$Callback
        public void onResponseStarted(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0) {
            CronetHttpURLConnection.this.mResponseInfo = urlResponseInfo0;
            CronetHttpURLConnection.f(CronetHttpURLConnection.this);
            CronetHttpURLConnection.this.mMessageLoop.quit();
        }

        @Override  // org.chromium.net.UrlRequest$Callback
        public void onSucceeded(UrlRequest urlRequest0, UrlResponseInfo urlResponseInfo0) {
            CronetHttpURLConnection.this.mResponseInfo = urlResponseInfo0;
            this.setResponseDataCompleted(null);
        }

        private void setResponseDataCompleted(IOException iOException0) {
            CronetHttpURLConnection.this.mException = iOException0;
            if(CronetHttpURLConnection.this.mInputStream != null) {
                CronetHttpURLConnection.this.mInputStream.setResponseDataCompleted(iOException0);
            }
            if(CronetHttpURLConnection.this.mOutputStream != null) {
                CronetHttpURLConnection.this.mOutputStream.setRequestCompleted(iOException0);
            }
            CronetHttpURLConnection.f(CronetHttpURLConnection.this);
            CronetHttpURLConnection.this.mMessageLoop.quit();
        }
    }

    private static final String CONTENT_LENGTH = "Content-Length";
    private static final String TAG = "CronetHttpURLConnection";
    private final CronetEngine mCronetEngine;
    private IOException mException;
    private boolean mHasResponseHeadersOrCompleted;
    private CronetInputStream mInputStream;
    private final MessageLoop mMessageLoop;
    private boolean mOnRedirectCalled;
    private CronetOutputStream mOutputStream;
    private UrlRequest mRequest;
    private final List mRequestHeaders;
    private List mResponseHeadersList;
    private Map mResponseHeadersMap;
    private UrlResponseInfo mResponseInfo;
    private int mTrafficStatsTag;
    private boolean mTrafficStatsTagSet;
    private int mTrafficStatsUid;
    private boolean mTrafficStatsUidSet;

    public CronetHttpURLConnection(URL uRL0, CronetEngine cronetEngine0) {
        super(uRL0);
        this.mCronetEngine = cronetEngine0;
        this.mMessageLoop = new MessageLoop();
        this.mInputStream = new CronetInputStream(this);
        this.mRequestHeaders = new ArrayList();
    }

    @Override
    public final void addRequestProperty(String s, String s1) {
        this.setRequestPropertyInternal(s, s1, false);
    }

    private void checkHasResponseHeaders() {
        if(!this.mHasResponseHeadersOrCompleted) {
            throw new IllegalStateException("No response.");
        }
        IOException iOException0 = this.mException;
        if(iOException0 != null) {
            throw iOException0;
        }
        if(this.mResponseInfo == null) {
            throw new NullPointerException("Response info is null when there is no exception.");
        }
    }

    private boolean checkTrafficStatsTag() {
        if(this.mTrafficStatsTagSet) {
            return true;
        }
        int v = TrafficStats.getThreadStatsTag();
        if(v != -1) {
            this.mTrafficStatsTag = v;
            this.mTrafficStatsTagSet = true;
        }
        return this.mTrafficStatsTagSet;
    }

    private boolean checkTrafficStatsUid() {
        if(this.mTrafficStatsUidSet) {
            return true;
        }
        if(Build.VERSION.SDK_INT < 28) {
            return false;
        }
        int v = TrafficStats.getThreadStatsUid();
        if(v != -1) {
            this.mTrafficStatsUid = v;
            this.mTrafficStatsUidSet = true;
        }
        return this.mTrafficStatsUidSet;
    }

    @Override
    public void connect() {
        this.getOutputStream();
        this.startRequest();
    }

    @Override
    public void disconnect() {
        if(this.connected) {
            this.mRequest.cancel();
        }
    }

    public static void f(CronetHttpURLConnection cronetHttpURLConnection0) {
        cronetHttpURLConnection0.mHasResponseHeadersOrCompleted = true;
    }

    private int findRequestProperty(String s) {
        for(int v = 0; v < this.mRequestHeaders.size(); ++v) {
            if(((String)((Pair)this.mRequestHeaders.get(v)).first).equalsIgnoreCase(s)) {
                return v;
            }
        }
        return -1;
    }

    public static void g(CronetHttpURLConnection cronetHttpURLConnection0) {
        cronetHttpURLConnection0.mOnRedirectCalled = true;
    }

    private Map getAllHeaders() {
        Map map0 = this.mResponseHeadersMap;
        if(map0 != null) {
            return map0;
        }
        TreeMap treeMap0 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for(Object object0: this.getAllHeadersAsList()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            ArrayList arrayList0 = new ArrayList();
            if(treeMap0.containsKey(map$Entry0.getKey())) {
                arrayList0.addAll(((Collection)treeMap0.get(map$Entry0.getKey())));
            }
            arrayList0.add(((String)map$Entry0.getValue()));
            treeMap0.put(((String)map$Entry0.getKey()), DesugarCollections.unmodifiableList(arrayList0));
        }
        Map map1 = DesugarCollections.unmodifiableMap(treeMap0);
        this.mResponseHeadersMap = map1;
        return map1;
    }

    private List getAllHeadersAsList() {
        List list0 = this.mResponseHeadersList;
        if(list0 != null) {
            return list0;
        }
        this.mResponseHeadersList = new ArrayList();
        for(Object object0: this.mResponseInfo.getAllHeadersAsList()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            if(!((String)map$Entry0.getKey()).equalsIgnoreCase("Content-Encoding")) {
                this.mResponseHeadersList.add(new AbstractMap.SimpleImmutableEntry(map$Entry0));
            }
        }
        List list1 = DesugarCollections.unmodifiableList(this.mResponseHeadersList);
        this.mResponseHeadersList = list1;
        return list1;
    }

    @Override
    public InputStream getErrorStream() {
        try {
            this.getResponse();
        }
        catch(IOException unused_ex) {
            return null;
        }
        return this.mResponseInfo.getHttpStatusCode() >= 400 ? this.mInputStream : null;
    }

    @Override
    public final String getHeaderField(int v) {
        Map.Entry map$Entry0 = this.getHeaderFieldEntry(v);
        return map$Entry0 == null ? null : ((String)map$Entry0.getValue());
    }

    @Override
    public final String getHeaderField(String s) {
        try {
            this.getResponse();
        }
        catch(IOException unused_ex) {
            return null;
        }
        Map map0 = this.getAllHeaders();
        if(!map0.containsKey(s)) {
            return null;
        }
        List list0 = (List)map0.get(s);
        return (String)list0.get(list0.size() - 1);
    }

    private Map.Entry getHeaderFieldEntry(int v) {
        try {
            this.getResponse();
        }
        catch(IOException unused_ex) {
            return null;
        }
        List list0 = this.getAllHeadersAsList();
        return v < list0.size() ? ((Map.Entry)list0.get(v)) : null;
    }

    @Override
    public final String getHeaderFieldKey(int v) {
        Map.Entry map$Entry0 = this.getHeaderFieldEntry(v);
        return map$Entry0 == null ? null : ((String)map$Entry0.getKey());
    }

    @Override
    public Map getHeaderFields() {
        try {
            this.getResponse();
            return this.getAllHeaders();
        }
        catch(IOException unused_ex) {
            return Collections.EMPTY_MAP;
        }
    }

    @Override
    public InputStream getInputStream() {
        this.getResponse();
        if(!this.instanceFollowRedirects && this.mOnRedirectCalled) {
            throw new IOException("Cannot read response body of a redirect.");
        }
        if(this.mResponseInfo.getHttpStatusCode() >= 400) {
            throw new FileNotFoundException(this.url.toString());
        }
        return this.mInputStream;
    }

    public void getMoreData(ByteBuffer byteBuffer0) {
        this.mRequest.read(byteBuffer0);
        int v = this.getReadTimeout();
        this.mMessageLoop.loop(v);
    }

    @Override
    public OutputStream getOutputStream() {
        if(this.mOutputStream == null && this.doOutput) {
            if(this.connected) {
                throw new ProtocolException("Cannot write to OutputStream after receiving response.");
            }
            if(this.isChunkedUpload()) {
                this.mOutputStream = new CronetChunkedOutputStream(this, this.chunkLength, this.mMessageLoop);
                this.startRequest();
                return this.mOutputStream;
            }
            long v = this.getStreamingModeContentLength();
            if(v != -1L) {
                this.mOutputStream = new CronetFixedModeOutputStream(this, v, this.mMessageLoop);
                this.startRequest();
                return this.mOutputStream;
            }
            Log.d("CronetHttpURLConnection", "Outputstream is being buffered in memory.");
            String s = this.getRequestProperty("Content-Length");
            if(s == null) {
                this.mOutputStream = new CronetBufferedOutputStream(this);
                return this.mOutputStream;
            }
            this.mOutputStream = new CronetBufferedOutputStream(this, Long.parseLong(s));
            return this.mOutputStream;
        }
        return this.mOutputStream;
    }

    @Override
    public Map getRequestProperties() {
        if(this.connected) {
            throw new IllegalStateException("Cannot access request headers after connection is set.");
        }
        TreeMap treeMap0 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for(Object object0: this.mRequestHeaders) {
            if(treeMap0.containsKey(((Pair)object0).first)) {
                throw new IllegalStateException("Should not have multiple values.");
            }
            ArrayList arrayList0 = new ArrayList();
            arrayList0.add(((String)((Pair)object0).second));
            treeMap0.put(((String)((Pair)object0).first), DesugarCollections.unmodifiableList(arrayList0));
        }
        return DesugarCollections.unmodifiableMap(treeMap0);
    }

    @Override
    public String getRequestProperty(String s) {
        int v = this.findRequestProperty(s);
        return v < 0 ? null : ((String)((Pair)this.mRequestHeaders.get(v)).second);
    }

    private void getResponse() {
        CronetOutputStream cronetOutputStream0 = this.mOutputStream;
        if(cronetOutputStream0 != null) {
            cronetOutputStream0.checkReceivedEnoughContent();
            if(this.isChunkedUpload()) {
                this.mOutputStream.close();
            }
        }
        if(!this.mHasResponseHeadersOrCompleted) {
            this.startRequest();
            this.mMessageLoop.loop();
        }
        this.checkHasResponseHeaders();
    }

    @Override
    public int getResponseCode() {
        this.getResponse();
        return this.mResponseInfo.getHttpStatusCode();
    }

    @Override
    public String getResponseMessage() {
        this.getResponse();
        return this.mResponseInfo.getHttpStatusText();
    }

    private long getStreamingModeContentLength() {
        return this.fixedContentLengthLong == -1L ? ((long)this.fixedContentLength) : this.fixedContentLengthLong;
    }

    private boolean isChunkedUpload() {
        return this.chunkLength > 0;
    }

    @Override
    public void setConnectTimeout(int v) {
        Log.d(CronetHttpURLConnection.TAG, "setConnectTimeout is not supported by CronetHttpURLConnection");
    }

    @Override
    public final void setRequestProperty(String s, String s1) {
        this.setRequestPropertyInternal(s, s1, true);
    }

    private final void setRequestPropertyInternal(String s, String s1, boolean z) {
        if(this.connected) {
            throw new IllegalStateException("Cannot modify request property after connection is made.");
        }
        int v = this.findRequestProperty(s);
        if(v >= 0) {
            if(!z) {
                throw new UnsupportedOperationException("Cannot add multiple headers of the same key, " + s + ". crbug.com/432719.");
            }
            this.mRequestHeaders.remove(v);
        }
        Pair pair0 = Pair.create(s, s1);
        this.mRequestHeaders.add(pair0);
    }

    public void setTrafficStatsTag(int v) {
        if(this.connected) {
            throw new IllegalStateException("Cannot modify traffic stats tag after connection is made.");
        }
        this.mTrafficStatsTagSet = true;
        this.mTrafficStatsTag = v;
    }

    public void setTrafficStatsUid(int v) {
        if(this.connected) {
            throw new IllegalStateException("Cannot modify traffic stats UID after connection is made.");
        }
        this.mTrafficStatsUidSet = true;
        this.mTrafficStatsUid = v;
    }

    private void startRequest() {
        if(this.connected) {
            return;
        }
        String s = this.getURL().toString();
        CronetUrlRequestCallback cronetHttpURLConnection$CronetUrlRequestCallback0 = new CronetUrlRequestCallback(this);
        Builder experimentalUrlRequest$Builder0 = (Builder)this.mCronetEngine.newUrlRequestBuilder(s, cronetHttpURLConnection$CronetUrlRequestCallback0, this.mMessageLoop);
        if(this.doOutput) {
            if(this.method.equals("GET")) {
                this.method = "POST";
            }
            CronetOutputStream cronetOutputStream0 = this.mOutputStream;
            if(cronetOutputStream0 != null) {
                experimentalUrlRequest$Builder0.setUploadDataProvider(cronetOutputStream0.getUploadDataProvider(), this.mMessageLoop);
                if(this.getRequestProperty("Content-Length") == null && !this.isChunkedUpload()) {
                    this.addRequestProperty("Content-Length", Long.toString(this.mOutputStream.getUploadDataProvider().getLength()));
                }
                this.mOutputStream.setConnected();
            }
            else if(this.getRequestProperty("Content-Length") == null) {
                this.addRequestProperty("Content-Length", "0");
            }
            if(this.getRequestProperty("Content-Type") == null) {
                this.addRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            }
        }
        for(Object object0: this.mRequestHeaders) {
            experimentalUrlRequest$Builder0.addHeader(((String)((Pair)object0).first), ((String)((Pair)object0).second));
        }
        if(!this.getUseCaches()) {
            experimentalUrlRequest$Builder0.disableCache();
        }
        experimentalUrlRequest$Builder0.setHttpMethod(this.method);
        if(this.checkTrafficStatsTag()) {
            experimentalUrlRequest$Builder0.setTrafficStatsTag(this.mTrafficStatsTag);
        }
        if(this.checkTrafficStatsUid()) {
            experimentalUrlRequest$Builder0.setTrafficStatsUid(this.mTrafficStatsUid);
        }
        ExperimentalUrlRequest experimentalUrlRequest0 = experimentalUrlRequest$Builder0.build();
        this.mRequest = experimentalUrlRequest0;
        experimentalUrlRequest0.start();
        this.connected = true;
    }

    @Override
    public boolean usingProxy() {
        return false;
    }
}

