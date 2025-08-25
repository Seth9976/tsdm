package org.chromium.net.impl;

import j..util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicLong;
import org.chromium.net.UrlResponseInfo.HeaderBlock;
import org.chromium.net.UrlResponseInfo;

public final class UrlResponseInfoImpl extends UrlResponseInfo {
    public static final class HeaderBlockImpl extends HeaderBlock {
        private final List mAllHeadersList;
        private Map mHeadersMap;

        public HeaderBlockImpl(List list0) {
            this.mAllHeadersList = list0;
        }

        @Override  // org.chromium.net.UrlResponseInfo$HeaderBlock
        public List getAsList() {
            return this.mAllHeadersList;
        }

        @Override  // org.chromium.net.UrlResponseInfo$HeaderBlock
        public Map getAsMap() {
            Map map0 = this.mHeadersMap;
            if(map0 != null) {
                return map0;
            }
            TreeMap treeMap0 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            for(Object object0: this.mAllHeadersList) {
                Map.Entry map$Entry0 = (Map.Entry)object0;
                ArrayList arrayList0 = new ArrayList();
                if(treeMap0.containsKey(map$Entry0.getKey())) {
                    arrayList0.addAll(((Collection)treeMap0.get(map$Entry0.getKey())));
                }
                arrayList0.add(((String)map$Entry0.getValue()));
                treeMap0.put(((String)map$Entry0.getKey()), DesugarCollections.unmodifiableList(arrayList0));
            }
            Map map1 = DesugarCollections.unmodifiableMap(treeMap0);
            this.mHeadersMap = map1;
            return map1;
        }
    }

    private final HeaderBlockImpl mHeaders;
    private final int mHttpStatusCode;
    private final String mHttpStatusText;
    private final String mNegotiatedProtocol;
    private final String mProxyServer;
    private final AtomicLong mReceivedByteCount;
    private final List mResponseInfoUrlChain;
    private final boolean mWasCached;

    @Deprecated
    public UrlResponseInfoImpl(List list0, int v, String s, List list1, boolean z, String s1, String s2) {
        this(list0, v, s, list1, z, s1, s2, 0L);
    }

    public UrlResponseInfoImpl(List list0, int v, String s, List list1, boolean z, String s1, String s2, long v1) {
        this.mResponseInfoUrlChain = DesugarCollections.unmodifiableList(list0);
        this.mHttpStatusCode = v;
        this.mHttpStatusText = s;
        this.mHeaders = new HeaderBlockImpl(DesugarCollections.unmodifiableList(list1));
        this.mWasCached = z;
        this.mNegotiatedProtocol = s1;
        this.mProxyServer = s2;
        this.mReceivedByteCount = new AtomicLong(v1);
    }

    @Override  // org.chromium.net.UrlResponseInfo
    public Map getAllHeaders() {
        return this.mHeaders.getAsMap();
    }

    @Override  // org.chromium.net.UrlResponseInfo
    public List getAllHeadersAsList() {
        return this.mHeaders.getAsList();
    }

    @Override  // org.chromium.net.UrlResponseInfo
    public int getHttpStatusCode() {
        return this.mHttpStatusCode;
    }

    @Override  // org.chromium.net.UrlResponseInfo
    public String getHttpStatusText() {
        return this.mHttpStatusText;
    }

    @Override  // org.chromium.net.UrlResponseInfo
    public String getNegotiatedProtocol() {
        return this.mNegotiatedProtocol;
    }

    @Override  // org.chromium.net.UrlResponseInfo
    public String getProxyServer() {
        return this.mProxyServer;
    }

    @Override  // org.chromium.net.UrlResponseInfo
    public long getReceivedByteCount() {
        return this.mReceivedByteCount.get();
    }

    @Override  // org.chromium.net.UrlResponseInfo
    public String getUrl() {
        return (String)this.mResponseInfoUrlChain.get(this.mResponseInfoUrlChain.size() - 1);
    }

    @Override  // org.chromium.net.UrlResponseInfo
    public List getUrlChain() {
        return this.mResponseInfoUrlChain;
    }

    public void setReceivedByteCount(long v) {
        this.mReceivedByteCount.set(v);
    }

    @Override
    public String toString() {
        return "UrlResponseInfo@[" + Integer.toHexString(System.identityHashCode(this)) + "][" + this.getUrl() + "]: urlChain = " + this.getUrlChain().toString() + ", httpStatus = " + this.getHttpStatusCode() + " " + this.getHttpStatusText() + ", headers = " + this.getAllHeadersAsList().toString() + ", wasCached = " + this.wasCached() + ", negotiatedProtocol = " + this.getNegotiatedProtocol() + ", proxyServer= " + this.getProxyServer() + ", receivedByteCount = " + this.getReceivedByteCount();
    }

    @Override  // org.chromium.net.UrlResponseInfo
    public boolean wasCached() {
        return this.mWasCached;
    }
}

