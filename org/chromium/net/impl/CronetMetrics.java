package org.chromium.net.impl;

import java.util.Date;
import org.chromium.net.RequestFinishedInfo.Metrics;

public final class CronetMetrics extends Metrics {
    static final boolean $assertionsDisabled;
    private final long mConnectEndMs;
    private final long mConnectStartMs;
    private final long mDnsEndMs;
    private final long mDnsStartMs;
    private final long mPushEndMs;
    private final long mPushStartMs;
    private final Long mReceivedByteCount;
    private final long mRequestEndMs;
    private final long mRequestStartMs;
    private final long mResponseStartMs;
    private final long mSendingEndMs;
    private final long mSendingStartMs;
    private final Long mSentByteCount;
    private final boolean mSocketReused;
    private final long mSslEndMs;
    private final long mSslStartMs;
    private final Long mTotalTimeMs;
    private final Long mTtfbMs;

    public CronetMetrics(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, boolean z, long v13, long v14) {
        this.mRequestStartMs = v;
        this.mDnsStartMs = v1;
        this.mDnsEndMs = v2;
        this.mConnectStartMs = v3;
        this.mConnectEndMs = v4;
        this.mSslStartMs = v5;
        this.mSslEndMs = v6;
        this.mSendingStartMs = v7;
        this.mSendingEndMs = v8;
        this.mPushStartMs = v9;
        this.mPushEndMs = v10;
        this.mResponseStartMs = v11;
        this.mRequestEndMs = v12;
        this.mSocketReused = z;
        this.mSentByteCount = v13;
        this.mReceivedByteCount = v14;
        int v15 = Long.compare(v, -1L);
        this.mTtfbMs = v15 == 0 || v11 == -1L ? null : ((long)(v11 - v));
        if(v15 != 0 && v12 != -1L) {
            this.mTotalTimeMs = (long)(v12 - v);
            return;
        }
        this.mTotalTimeMs = null;
    }

    public CronetMetrics(Long long0, Long long1, Long long2, Long long3) {
        this.mTtfbMs = long0;
        this.mTotalTimeMs = long1;
        this.mSentByteCount = long2;
        this.mReceivedByteCount = long3;
        this.mRequestStartMs = -1L;
        this.mDnsStartMs = -1L;
        this.mDnsEndMs = -1L;
        this.mConnectStartMs = -1L;
        this.mConnectEndMs = -1L;
        this.mSslStartMs = -1L;
        this.mSslEndMs = -1L;
        this.mSendingStartMs = -1L;
        this.mSendingEndMs = -1L;
        this.mPushStartMs = -1L;
        this.mPushEndMs = -1L;
        this.mResponseStartMs = -1L;
        this.mRequestEndMs = -1L;
        this.mSocketReused = false;
    }

    // 去混淆评级： 低(20)
    private static boolean checkOrder(long v, long v1) {
        return v1 >= v && v != -1L || v1 == -1L;
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public Date getConnectEnd() {
        return CronetMetrics.toDate(this.mConnectEndMs);
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public Date getConnectStart() {
        return CronetMetrics.toDate(this.mConnectStartMs);
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public Date getDnsEnd() {
        return CronetMetrics.toDate(this.mDnsEndMs);
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public Date getDnsStart() {
        return CronetMetrics.toDate(this.mDnsStartMs);
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public Date getPushEnd() {
        return CronetMetrics.toDate(this.mPushEndMs);
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public Date getPushStart() {
        return CronetMetrics.toDate(this.mPushStartMs);
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public Long getReceivedByteCount() {
        return this.mReceivedByteCount;
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public Date getRequestEnd() {
        return CronetMetrics.toDate(this.mRequestEndMs);
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public Date getRequestStart() {
        return CronetMetrics.toDate(this.mRequestStartMs);
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public Date getResponseStart() {
        return CronetMetrics.toDate(this.mResponseStartMs);
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public Date getSendingEnd() {
        return CronetMetrics.toDate(this.mSendingEndMs);
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public Date getSendingStart() {
        return CronetMetrics.toDate(this.mSendingStartMs);
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public Long getSentByteCount() {
        return this.mSentByteCount;
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public boolean getSocketReused() {
        return this.mSocketReused;
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public Date getSslEnd() {
        return CronetMetrics.toDate(this.mSslEndMs);
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public Date getSslStart() {
        return CronetMetrics.toDate(this.mSslStartMs);
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public Long getTotalTimeMs() {
        return this.mTotalTimeMs;
    }

    @Override  // org.chromium.net.RequestFinishedInfo$Metrics
    public Long getTtfbMs() {
        return this.mTtfbMs;
    }

    private static Date toDate(long v) {
        return v == -1L ? null : new Date(v);
    }
}

