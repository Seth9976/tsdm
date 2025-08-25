package org.chromium.net.impl;

import j..time.Duration;

public abstract class CronetLogger {
    public static class CronetEngineBuilderInfo {
        private final boolean mBrotiEnabled;
        private final String mExperimentalOptions;
        private final boolean mHttp2Enabled;
        private final int mHttpCacheMode;
        private final boolean mNetworkQualityEstimatorEnabled;
        private final boolean mPublicKeyPinningBypassForLocalTrustAnchorsEnabled;
        private final boolean mQuicEnabled;
        private final String mStoragePath;
        private final int mThreadPriority;
        private final String mUserAgent;

        public CronetEngineBuilderInfo(CronetEngineBuilderImpl cronetEngineBuilderImpl0) {
            this.mPublicKeyPinningBypassForLocalTrustAnchorsEnabled = cronetEngineBuilderImpl0.publicKeyPinningBypassForLocalTrustAnchorsEnabled();
            this.mUserAgent = cronetEngineBuilderImpl0.getUserAgent();
            this.mStoragePath = cronetEngineBuilderImpl0.storagePath();
            this.mQuicEnabled = cronetEngineBuilderImpl0.quicEnabled();
            this.mHttp2Enabled = cronetEngineBuilderImpl0.http2Enabled();
            this.mBrotiEnabled = cronetEngineBuilderImpl0.brotliEnabled();
            this.mHttpCacheMode = cronetEngineBuilderImpl0.publicBuilderHttpCacheMode();
            this.mExperimentalOptions = cronetEngineBuilderImpl0.experimentalOptions();
            this.mNetworkQualityEstimatorEnabled = cronetEngineBuilderImpl0.networkQualityEstimatorEnabled();
            this.mThreadPriority = cronetEngineBuilderImpl0.threadPriority(10);
        }

        public String getExperimentalOptions() {
            return this.mExperimentalOptions;
        }

        public int getHttpCacheMode() {
            return this.mHttpCacheMode;
        }

        public String getStoragePath() {
            return this.mStoragePath;
        }

        public int getThreadPriority() {
            return this.mThreadPriority;
        }

        public String getUserAgent() {
            return this.mUserAgent;
        }

        public boolean isBrotliEnabled() {
            return this.mBrotiEnabled;
        }

        public boolean isHttp2Enabled() {
            return this.mHttp2Enabled;
        }

        public boolean isNetworkQualityEstimatorEnabled() {
            return this.mNetworkQualityEstimatorEnabled;
        }

        public boolean isPublicKeyPinningBypassForLocalTrustAnchorsEnabled() {
            return this.mPublicKeyPinningBypassForLocalTrustAnchorsEnabled;
        }

        public boolean isQuicEnabled() {
            return this.mQuicEnabled;
        }
    }

    public static enum CronetSource {
        CRONET_SOURCE_UNSPECIFIED,
        CRONET_SOURCE_STATICALLY_LINKED,
        CRONET_SOURCE_PLAY_SERVICES,
        CRONET_SOURCE_FALLBACK;

        private static CronetSource[] $values() [...] // Inlined contents
    }

    public static class CronetTrafficInfo {
        private final boolean mDidConnectionMigrationSucceed;
        private final Duration mHeadersLatency;
        private final String mNegotiatedProtocol;
        private final long mRequestBodySizeInBytes;
        private final long mRequestHeaderSizeInBytes;
        private final long mResponseBodySizeInBytes;
        private final long mResponseHeaderSizeInBytes;
        private final int mResponseStatusCode;
        private final Duration mTotalLatency;
        private final boolean mWasConnectionMigrationAttempted;

        public CronetTrafficInfo(long v, long v1, long v2, long v3, int v4, Duration duration0, Duration duration1, String s, boolean z, boolean z1) {
            this.mRequestHeaderSizeInBytes = v;
            this.mRequestBodySizeInBytes = v1;
            this.mResponseHeaderSizeInBytes = v2;
            this.mResponseBodySizeInBytes = v3;
            this.mResponseStatusCode = v4;
            this.mHeadersLatency = duration0;
            this.mTotalLatency = duration1;
            this.mNegotiatedProtocol = s;
            this.mWasConnectionMigrationAttempted = z;
            this.mDidConnectionMigrationSucceed = z1;
        }

        public boolean didConnectionMigrationSucceed() {
            return this.mDidConnectionMigrationSucceed;
        }

        public Duration getHeadersLatency() {
            return this.mHeadersLatency;
        }

        public String getNegotiatedProtocol() {
            return this.mNegotiatedProtocol;
        }

        public long getRequestBodySizeInBytes() {
            return this.mRequestBodySizeInBytes;
        }

        public long getRequestHeaderSizeInBytes() {
            return this.mRequestHeaderSizeInBytes;
        }

        public long getResponseBodySizeInBytes() {
            return this.mResponseBodySizeInBytes;
        }

        public long getResponseHeaderSizeInBytes() {
            return this.mResponseHeaderSizeInBytes;
        }

        public int getResponseStatusCode() {
            return this.mResponseStatusCode;
        }

        public Duration getTotalLatency() {
            return this.mTotalLatency;
        }

        public boolean wasConnectionMigrationAttempted() {
            return this.mWasConnectionMigrationAttempted;
        }
    }

    public static class CronetVersion {
        private final int mBuildVersion;
        private final int mMajorVersion;
        private final int mMinorVersion;
        private final int mPatchVersion;

        public CronetVersion(String s) {
            String[] arr_s = s.split("\\.");
            this.mMajorVersion = Integer.parseInt(arr_s[0]);
            this.mMinorVersion = Integer.parseInt(arr_s[1]);
            this.mBuildVersion = Integer.parseInt(arr_s[2]);
            this.mPatchVersion = Integer.parseInt(arr_s[3]);
        }

        public int getBuildVersion() {
            return this.mBuildVersion;
        }

        public int getMajorVersion() {
            return this.mMajorVersion;
        }

        public int getMinorVersion() {
            return this.mMinorVersion;
        }

        public int getPatchVersion() {
            return this.mPatchVersion;
        }

        @Override
        public String toString() {
            return this.mMajorVersion + "." + this.mMinorVersion + "." + this.mBuildVersion + "." + this.mPatchVersion;
        }
    }

    public abstract void logCronetEngineCreation(int arg1, CronetEngineBuilderInfo arg2, CronetVersion arg3, CronetSource arg4);

    public abstract void logCronetTrafficInfo(int arg1, CronetTrafficInfo arg2);
}

